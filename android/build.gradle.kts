plugins {
    id("com.android.library")
    
}

android {
    namespace 'com.codexlogs.media_scanner'

    compileSdkVersion 36

    defaultConfig {
        minSdk = 16
    }

  compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

}



rootProject.allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(
            org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
        )
    }
}

dependencies {

}