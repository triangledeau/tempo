import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Numéro de version : numéro de build GitHub Actions (permet d'installer par-dessus l'ancienne version).
val buildNumber = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()

android {
    namespace = "fr.triangledeau.tempo"
    compileSdk = 35

    defaultConfig {
        applicationId = "fr.triangledeau.tempo"
        minSdk = 26
        targetSdk = 35
        versionCode = buildNumber
        versionName = "1.0.$buildNumber"
    }

    // Clé de signature fixe (dépôt privé, appli perso) : chaque nouvel APK s'installe
    // par-dessus le précédent sans perdre réglages ni partie en cours.
    // Les secrets GitHub (variables TEMPO_*) restent prioritaires s'ils sont fournis.
    val signingProps = Properties().apply {
        val f = rootProject.file("signing/keystore.properties")
        if (f.exists()) f.inputStream().use { load(it) }
    }
    val keystore = (System.getenv("TEMPO_KEYSTORE")?.let { file(it) } ?: rootProject.file("signing/tempo-release.jks"))
        .takeIf { it.exists() }
    val fromEnv = System.getenv("TEMPO_KEYSTORE") != null
    signingConfigs {
        if (keystore != null) {
            create("release") {
                storeFile = keystore
                storePassword = if (fromEnv) System.getenv("TEMPO_KEYSTORE_PASSWORD") else signingProps.getProperty("storePassword")
                keyAlias = if (fromEnv) System.getenv("TEMPO_KEY_ALIAS") else signingProps.getProperty("keyAlias")
                keyPassword = if (fromEnv) System.getenv("TEMPO_KEY_PASSWORD") else signingProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName(if (keystore != null) "release" else "debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.webkit:webkit:1.12.1")
}
