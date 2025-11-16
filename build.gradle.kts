// Top-level Gradle build file

plugins {
    id("com.android.application") version "8.1.2" apply false
    id("com.android.library") version "8.1.2" apply false
    id("com.google.gms.google-services") version "4.4.0" apply false

}

task<Delete>("clean") {
    delete(rootProject.buildDir)
}
