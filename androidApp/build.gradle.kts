import com.google.firebase.appdistribution.gradle.firebaseAppDistribution
import org.gradle.api.DefaultTask
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction
import org.gradle.work.DisableCachingByDefault
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.firebaseAppDistribution)
}

val releaseBranchProp = providers.gradleProperty("releaseBranch").orNull?.trim()?.takeIf { it.isNotEmpty() }
val releaseBranchEnv = providers.environmentVariable("RELEASE_BRANCH").orNull?.trim()?.takeIf { it.isNotEmpty() }
val targetReleaseRef = releaseBranchProp ?: releaseBranchEnv ?: "HEAD"

val explicitVersionCode = providers.gradleProperty("versionCode").orNull?.trim()?.takeIf { it.isNotEmpty() }?.toInt()
    ?: providers.environmentVariable("VERSION_CODE").orNull?.trim()?.takeIf { it.isNotEmpty() }?.toInt()

val computedVersionCode = explicitVersionCode ?: providers.exec {
    commandLine("git", "rev-list", "--count", targetReleaseRef)
    isIgnoreExitValue = true
}.standardOutput.asText.get().trim().toIntOrNull()?.coerceAtLeast(1) ?: 1

val computedVersionName = providers.gradleProperty("versionName").orNull?.trim()?.takeIf { it.isNotEmpty() }
    ?: providers.environmentVariable("VERSION_NAME").orNull?.trim()?.takeIf { it.isNotEmpty() }
    ?: "0.1.0"

val keystoreFilePath = providers.gradleProperty("androidKeystoreFile").orNull?.trim()?.takeIf { it.isNotEmpty() }
    ?: providers.environmentVariable("ANDROID_KEYSTORE_FILE").orNull?.trim()?.takeIf { it.isNotEmpty() }
val keystorePasswordValue = providers.gradleProperty("androidKeystorePassword").orNull?.trim()?.takeIf { it.isNotEmpty() }
    ?: providers.environmentVariable("ANDROID_KEYSTORE_PASSWORD").orNull?.trim()?.takeIf { it.isNotEmpty() }
val keyAliasValue = providers.gradleProperty("androidKeyAlias").orNull?.trim()?.takeIf { it.isNotEmpty() }
    ?: providers.environmentVariable("ANDROID_KEY_ALIAS").orNull?.trim()?.takeIf { it.isNotEmpty() }
val keyPasswordValue = providers.gradleProperty("androidKeyPassword").orNull?.trim()?.takeIf { it.isNotEmpty() }
    ?: providers.environmentVariable("ANDROID_KEY_PASSWORD").orNull?.trim()?.takeIf { it.isNotEmpty() }

val hasReleaseKeystore = keystoreFilePath != null &&
    keystorePasswordValue != null &&
    keyAliasValue != null &&
    keyPasswordValue != null

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}
dependencies {
    implementation(project(":shared"))

    implementation(libs.androidx.activity.compose)
    implementation(libs.play.services.ads)

    implementation(libs.compose.uiToolingPreview)
    debugImplementation(libs.compose.uiTooling)
}

android {
    namespace = "com.underachiever.alcoholemy"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.underachiever.alcoholemy"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = computedVersionCode
        versionName = computedVersionName
    }
    signingConfigs {
        if (hasReleaseKeystore) {
            create("release") {
                storeFile = file(requireNotNull(keystoreFilePath))
                storePassword = keystorePasswordValue
                keyAlias = keyAliasValue
                keyPassword = keyPasswordValue
            }
        }
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = if (hasReleaseKeystore) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            firebaseAppDistribution {
                artifactType = providers.gradleProperty("firebaseArtifactType").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_ARTIFACT_TYPE").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: "APK"
                (providers.gradleProperty("firebaseAppId").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_APP_ID").orNull?.trim()?.takeIf { it.isNotEmpty() })
                    ?.let { appId = it }
                (providers.gradleProperty("firebaseServiceCredentialsFile").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_SERVICE_CREDENTIALS_FILE").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("GOOGLE_APPLICATION_CREDENTIALS").orNull?.trim()?.takeIf { it.isNotEmpty() })
                    ?.let { serviceCredentialsFile = it }
                (providers.gradleProperty("firebaseGroups").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_TESTER_GROUPS").orNull?.trim()?.takeIf { it.isNotEmpty() })
                    ?.let { groups = it }
                (providers.gradleProperty("firebaseTesters").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_TESTERS").orNull?.trim()?.takeIf { it.isNotEmpty() })
                    ?.let { testers = it }
                (providers.gradleProperty("firebaseReleaseNotesFile").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_RELEASE_NOTES_FILE").orNull?.trim()?.takeIf { it.isNotEmpty() })
                    ?.let { releaseNotesFile = it }
                (providers.gradleProperty("firebaseReleaseNotes").orNull?.trim()?.takeIf { it.isNotEmpty() }
                    ?: providers.environmentVariable("FIREBASE_RELEASE_NOTES").orNull?.trim()?.takeIf { it.isNotEmpty() })
                    ?.let { releaseNotes = it }
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

@DisableCachingByDefault(because = "Prints resolved version metadata to stdout")
abstract class PrintVersionInfoTask : DefaultTask() {
    @get:Input
    abstract val releaseRef: Property<String>

    @get:Input
    abstract val versionName: Property<String>

    @get:Input
    abstract val versionCode: Property<Int>

    @TaskAction
    fun printVersionInfo() {
        println("releaseRef=${releaseRef.get()}")
        println("versionName=${versionName.get()}")
        println("versionCode=${versionCode.get()}")
    }
}

tasks.register<PrintVersionInfoTask>("printVersionInfo") {
    group = "versioning"
    description = "Prints the resolved Android versionName and versionCode."
    releaseRef.set(targetReleaseRef)
    versionName.set(computedVersionName)
    versionCode.set(computedVersionCode)
}