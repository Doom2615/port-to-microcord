import com.android.build.api.dsl.ApplicationExtension

plugins {
    id("com.android.application") apply false
}

subprojects {
    val module = name
    plugins.withId("com.android.application") {
        extensions.configure<ApplicationExtension> {
            namespace = "dev.doom2615.equicord.$module"
            compileSdk {
                version = release(36) { minorApiLevel = 1 }
            }
            defaultConfig {
                applicationId = "dev.doom2615.equicord.$module"
                minSdk = 23
                targetSdk = 36
                versionCode = 1
                versionName = "1.0"
                manifestPlaceholders["pluginLabel"] = module
            }
            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_11
                targetCompatibility = JavaVersion.VERSION_11
            }
            buildTypes.getByName("release") {
                signingConfig = signingConfigs.getByName("debug")
            }
            sourceSets.getByName("main") {
                manifest.srcFile(rootProject.file("common/AndroidManifest.xml"))
                kotlin.directories.add(rootProject.file("common/main").path)
            }
            sourceSets.getByName("test") {
                kotlin.directories.add(rootProject.file("common/test").path)
            }
            testOptions.unitTests.isReturnDefaultValues = true
        }
        dependencies {
            val sdk = "dev.mantikafasi.manticord:plugin-api:1.0.6"
            add("compileOnly", sdk)
            add("testImplementation", sdk)
            add("testImplementation", "junit:junit:4.13.2")
            add("testImplementation", "org.json:json:20240303")
        }
    }
}
