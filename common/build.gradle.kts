plugins {
    id("architectury-plugin")
    id("dev.architectury.loom")
}

architectury {
    common(
//        "neoforge",
        "fabric"
    )
}

loom {
    silentMojangMappingsLicense()
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings(loom.officialMojangMappings())

    modImplementation("com.cobblemon:mod:${property("cobblemon_version")}") {
        isTransitive = false
    }
    modImplementation("maven.modrinth:cobblemon-tim-core:${property("tim_core_fabric_version")}") {
        isTransitive = false
    }
    modImplementation("maven.modrinth:cobblemon-droploottables:${property("droploottables_fabric_version")}") {
        isTransitive = false
    }

    testImplementation(platform("org.junit:junit-bom:${property("junit_version")}"))
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}
