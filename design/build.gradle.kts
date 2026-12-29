plugins {
	alias(libs.plugins.android.library)
}

android {
	namespace = "org.jellyfin.design"
	compileSdk {
		val (major, minor) = parseCompileSdk(libs.versions.android.compileSdk.get())
		version = release(major) {
			minorApiLevel = minor
		}
	}

	defaultConfig {
		minSdk = libs.versions.android.minSdk.get().toInt()
	}

	lint {
		lintConfig = file("$rootDir/android-lint.xml")
		abortOnError = false
	}
}

dependencies {
	implementation(libs.androidx.compose.ui.graphics)
}
