plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "unc.edu.pe.appguiaturismo"
    compileSdk = 36

    defaultConfig {
        applicationId = "unc.edu.pe.appguiaturismo"
        minSdk = 28
        targetSdk = 36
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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    //dependencia de navegation bar
    implementation(libs.navigation.fragment)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    //DEPENDENCIAS NECESARIAS
    //COMPONENTE MATERIALDESING
    implementation("com.google.android.material:material:1.12.0")

    // Glide: Para cargar imágenes de forma fluida y sin que la app se ponga lenta
    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel:2.8.7")
    // Necesario para manejar fragmentos modernos
    implementation("androidx.fragment:fragment:1.8.5")
}