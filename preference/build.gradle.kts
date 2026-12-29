plugins {
	alias(libs.plugins.android.library)
}

android {
	namespace = "org.jellyfin.preference"
	compileSdk {
		val (major, minor) = parseCompileSdk(libs.versions.android.compileSdk.get())
		version = release(major) {
			minorApiLevel = minor
		}
	}

	defaultConfig {
		minSdk = libs.versions.android.minSdk.get().toInt()
	}

	buildFeatures {
		viewBinding = true
	}

	lint {
		lintConfig = file("$rootDir/android-lint.xml")
		abortOnError = false
	}

	testOptions.unitTests.all {
		it.useJUnitPlatform()
	}
}

dependencies {
	// Kotlin
	implementation(libs.kotlinx.coroutines)

	// Logging
	implementation(libs.timber)

	// Testing
	testImplementation(libs.kotest.runner.junit5)
	testImplementation(libs.kotest.assertions)
	testImplementation(libs.mockk)
}
