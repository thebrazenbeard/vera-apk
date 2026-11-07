plugins {
    id("com.android.application")
}

android {
    namespace = "com.vera.companion"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.vera.companion"
        minSdk = 29
        targetSdk = 37
        versionCode = 7
        versionName = "0.2.5-inbox-candidate"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

// >> GIT_ALL_IN_ONE:preBuildStartApi
tasks.named("preBuild") { dependsOn(rootProject.tasks.named("startApi")) }
// << GIT_ALL_IN_ONE:preBuildStartApi
