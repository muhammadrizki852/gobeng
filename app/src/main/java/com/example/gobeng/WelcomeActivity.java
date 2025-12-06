package com.example.gobeng;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class WelcomeActivity extends AppCompatActivity {

    ImageView logoRegion;
    TextView textGreeting;
    Button btnSignIn, btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);


        logoRegion = findViewById(R.id.logoRegion);
        textGreeting = findViewById(R.id.textGreeting);
        btnSignIn = findViewById(R.id.btnSignIn);
        btnSignUp = findViewById(R.id.btnSignUp);

        String kabupaten = getIntent().getStringExtra("KABUPATEN");
        String greet = getIntent().getStringExtra("GREET");

        if (greet == null) greet = "Halo!";
        if (kabupaten == null) kabupaten = "";

        textGreeting.setText(greet + (kabupaten.isEmpty() ? "" : "\n" + kabupaten));

        // Optional: ganti logoRegion jika ada logo per kabupaten di drawable
        if (kabupaten != null) {
            String key = kabupaten.toLowerCase().replaceAll("\\s+","_"); // ex "Kab. Indramayu" -> "kab._indramayu"
            // contoh: jika kamu punya drawable bernama indramayu_logo.png
            int resId = getResources().getIdentifier(key + "_logo", "drawable", getPackageName());
            if (resId != 0) {
                logoRegion.setImageResource(resId);
            } // else tetap logo_gobeng (di XML sudah default)
        }

        btnSignIn.setOnClickListener(v -> startActivity(new Intent(WelcomeActivity.this, LoginActivity.class)));
        btnSignUp.setOnClickListener(v -> {
            // Jika belum membuat RegisterActivity, sementara buka Login
            startActivity(new Intent(WelcomeActivity.this, LoginActivity.class));
        });
    }
}

