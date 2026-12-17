/*
 * Copyright (c) 2025. Müller und Wulff GmbH. All rights reserved.
 */

object AppConfig {
    const val appName = "Conifer"
    const val namespace = "eu.heha.conifer"

    const val minSdk = 30
    const val targetSdk = 37

    /** compileSdk is [targetSdk].[compileSdkMinor]: Compose 1.13 requires 37.1 or later. */
    const val compileSdkMinor = 2
    const val javaVersion = 21

    const val versionName = "1.4.0"
    const val versionCode = 17
}