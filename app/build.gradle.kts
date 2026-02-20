plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.rafael.trashbintracker"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rafael.trashbintracker"
        minSdk = 24
        targetSdk = 35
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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // ==============================
    // CORE ANDROID (Sesuai List Lae)
    // ==============================
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.cardview:cardview:1.0.0")

    // ==============================
    // SQLITE (Native SQLite)
    // ==============================
    implementation("androidx.sqlite:sqlite:2.3.1")

    // ==============================
    // QR SCANNER (ZXing)
    // ==============================
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")
    implementation("com.google.zxing:core:3.5.2")

    // ==============================
    // GOOGLE MAPS (Lokasi Bin)
    // ==============================
    implementation("com.google.android.gms:play-services-maps:18.2.0")
    implementation("com.google.android.gms:play-services-location:21.0.1")

    // ==============================
    // MPAndroidChart (Dashboard Statistik)
    // ==============================
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // ==============================
    // IMAGE LOADER
    // ==============================
    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    // ==============================
    // LIFECYCLE
    // ==============================
    implementation("androidx.lifecycle:lifecycle-viewmodel:2.6.2")
    implementation("androidx.lifecycle:lifecycle-livedata:2.6.2")

    // ==============================
    // TETAP DIPERTAHANKAN (Agar App Tidak Error)
    // ==============================
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")
    implementation("androidx.navigation:navigation-fragment:2.7.7")
    implementation("androidx.navigation:navigation-ui:2.7.7")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
