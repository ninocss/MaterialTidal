group = "dev.materialtidal"

patches {
    about {
        name = "MaterialTidal Patches"
        description = "Material 3 Expressive redesign and UX patches for TIDAL."
        source = "https://github.com/ninocss/MaterialTidal.git"
        author = "ninocss"
        contact = "na"
        website = "https://github.com/ninocss/MaterialTidal"
        license = "GPLv3"
    }
}

dependencies {
    testImplementation(libs.kotlinx.coroutines.core)
}

tasks.register<JavaExec>("verifyPatchTidal") {
    group = "verification"
    description = "End-to-end verification of MaterialTidal patches against tidal.apkm"
    dependsOn("buildAndroid", "testClasses")

    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("dev.materialtidal.verify.VerifyPatchTidalKt")

    val jarTask = tasks.named<org.gradle.jvm.tasks.Jar>("jar")
    args(
        rootProject.file("tidal.apkm").absolutePath,
        jarTask.get().archiveFile.get().asFile.absolutePath,
        layout.buildDirectory.dir("tmp/verify").get().asFile.absolutePath,
    )
    jvmArgs("-Xmx4g")
}

tasks.register<JavaExec>("verifyLinnProtocol") {
    group = "verification"
    description = "Unit and loopback tests for Linn OpenHome protocol & DASH-FLAC remuxer"
    dependsOn(":extensions:tidal:compileReleaseJavaWithJavac", "testClasses")

    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("dev.materialtidal.linn.VerifyLinnProtocolKt")

    args(
        rootProject.file("extensions/tidal/build/intermediates/javac/release/compileReleaseJavaWithJavac/classes").absolutePath,
    )
}
