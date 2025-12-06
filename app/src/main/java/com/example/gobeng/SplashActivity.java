package com.example.gobeng;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class SplashActivity extends AppCompatActivity {

    private static final int LOCATION_REQUEST = 100;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private TextView txtStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);

        ImageView btnLocation = findViewById(R.id.btnLocation);
        txtStatus = findViewById(R.id.txtStatus);

        btnLocation.setOnClickListener(v -> getLocation());
    }

    private void getLocation() {
        txtStatus.setText("Mengambil lokasi...");

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION}, LOCATION_REQUEST);

            txtStatus.setText("Izin lokasi diperlukan. Silakan izinkan dan ketuk lagi.");
            return;
        }

        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                detectLocation(location);
            } else {
                // fallback pesan; user bisa coba ulang lagi
                txtStatus.setText("Lokasi belum tersedia. Coba ketuk ikon lagi.");
            }
        }).addOnFailureListener(e -> {
            txtStatus.setText("Gagal mengambil lokasi.");
        });
    }

    private void detectLocation(Location location) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());

        try {
            List<Address> addresses = geocoder.getFromLocation(location.getLatitude(),
                    location.getLongitude(), 1);

            String kabupaten = addresses != null && addresses.size() > 0
                    ? (addresses.get(0).getSubAdminArea() != null ? addresses.get(0).getSubAdminArea() : addresses.get(0).getLocality())
                    : "Lokasi Tidak Diketahui";

            String greetings = "Halo!";

            if (kabupaten != null) {
                String k = kabupaten.toLowerCase();
                if (k.contains("indramayu")) greetings = "Pie Kabare?";
                else if (k.contains("cirebon")) greetings = "Sugeng Rawuh!";
                else if (k.contains("bandung")) greetings = "Kumaha Damang?";
                else if (k.contains("jakarta")) greetings = "Apa Kabar?";
            }

            txtStatus.setText("Lokasi: " + kabupaten);

            // kirim ke WelcomeActivity
            Intent i = new Intent(SplashActivity.this, WelcomeActivity.class);
            i.putExtra("KABUPATEN", kabupaten);
            i.putExtra("GREET", greetings);
            startActivity(i);
            finish();

        } catch (IOException e) {
            e.printStackTrace();
            txtStatus.setText("Gagal membaca alamat dari koordinat.");
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getLocation();
            } else {
                Toast.makeText(this, "Izin lokasi dibutuhkan agar aplikasi dapat menampilkan sapaan lokal.", Toast.LENGTH_LONG).show();
                txtStatus.setText("Izin lokasi ditolak.");
            }
        }
    }
}

