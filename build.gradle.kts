plugins {
    java
}

repositories {
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    implementation(libs.guava)
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.63-stable")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}
