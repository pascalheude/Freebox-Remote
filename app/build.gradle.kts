plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.assistanceinformatiquetoulouse.freeboxremote"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.assistanceinformatiquetoulouse.freeboxremote"
        minSdk = 24
        targetSdk = 36
        versionCode = 2
        versionName = "0.6.1"

        // chmaps pour le menu About
        resValue("string", "about_copyright", "© AIT 2026")
        resValue("string", "about_email", "assistanceinformatiquetoulouse@gmail.com")
        resValue("string", "about_giturl", "https://github.com/pascalheude/Freebox-Remote")
    }

    buildFeatures {
        resValues = true      // ← active la génération des resValue
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core)
}