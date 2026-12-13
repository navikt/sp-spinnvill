plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.AppKt"
}

dependencies {
    implementation(project(":spinnvill-felles"))

    implementation(libs.slf4j.api)
    implementation(libs.bundles.logback)

    implementation(libs.postgresSocketFactory)
    implementation(libs.postgresJdbcDriver)
    implementation(libs.hikari)
    implementation(libs.bundles.flyway.postgres)
    implementation(libs.rapidsAndRivers)
    implementation(libs.kotliquery)

    testImplementation(libs.testcontainers.postgres)
}
