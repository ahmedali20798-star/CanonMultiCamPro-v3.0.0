import org.jetbrains.kotlin.gradle.dsl.JvmTarget

android {
    // ...
    compileSdk = 35

    defaultConfig {
        // ...
        // يمكنك إبقاء targetSdk = 34 كما هو أو رفعه إلى 35، التغيير الإلزامي هو compileSdk فقط
        targetSdk = 34
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // احذف بلوك kotlinOptions { ... } القديم من هنا
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}
