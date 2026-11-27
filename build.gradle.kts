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
    compileOnly("io.papermc.paper:paper-api:26.3.build.263-stable")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}
