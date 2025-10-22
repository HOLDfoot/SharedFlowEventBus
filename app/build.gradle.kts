plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.shortplayappdemo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.shortplayappdemo"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        dataBinding = true // 启用 DataBinding
        // 或
        viewBinding = true // 启用 ViewBinding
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    implementation("com.google.code.gson:gson:2.8.8")
    // ViewModel 核心库
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    // 用于在 Activity/Fragment 中获取 ViewModel 的辅助库
    implementation("androidx.activity:activity-ktx:1.8.0")
    // 含 Activity 扩展函数
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    // 含 Fragment 扩展函数
}