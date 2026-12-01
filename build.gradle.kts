plugins {
    kotlin("jvm") version "2.4.21"
}


kotlin {
    jvmToolchain(25) // Or 17, 24, 25, depending on what JDK you want to run on
}


sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.4.1"
    }
}
