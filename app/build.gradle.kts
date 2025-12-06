plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.gobeng"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.gobeng"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {  // Untuk Java
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    // Dependensi default
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Tambahan untuk fitur lokasi (Google Play Service)
    implementation("com.google.android.gms:play-services-location:21.0.1")

    // Glide (optional untuk load logo daerah otomatis)
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // Multidex (opsional)
    implementation("androidx.multidex:multidex:2.0.1")

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
