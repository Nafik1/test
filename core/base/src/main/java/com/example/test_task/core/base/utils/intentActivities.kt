package com.example.test_task.core.base.utils

import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.graphics.drawable.Drawable
import android.os.Build
import java.security.MessageDigest

@SuppressLint("QueryPermissionsNeeded")
fun PackageManager.intentActivities(intent: Intent, flag: Long): MutableList<ResolveInfo> = when {
    Build.VERSION.SDK_INT >= 33 -> queryIntentActivities(
        intent,
        PackageManager.ResolveInfoFlags.of(flag)
    )

    else -> @Suppress("DEPRECATION") queryIntentActivities(intent, 0)
}

fun PackageManager.packageInfo(packageName: String, flag: Long): PackageInfo = when {
    Build.VERSION.SDK_INT >= 33 -> getPackageInfo(
        packageName,
        PackageManager.PackageInfoFlags.of(flag)
    )

    else -> @Suppress("DEPRECATION") getPackageInfo(packageName, 0)
}

fun PackageManager.applicationInfo(packageName: String, flag: Long): ApplicationInfo = when {
    Build.VERSION.SDK_INT >= 33 -> getApplicationInfo(
        packageName,
        PackageManager.ApplicationInfoFlags.of(flag)
    )

    else -> @Suppress("DEPRECATION") getApplicationInfo(packageName, 0)
}

@SuppressLint("QueryPermissionsNeeded")
fun PackageManager.getAllPackages(): List<String> {
    val intent =
        Intent(Intent.ACTION_MAIN, null).apply { addCategory(Intent.CATEGORY_LAUNCHER) }
    val resInfos = intentActivities(intent, 0)
    val existingPackages = hashSetOf<String>()
    for (resolveInfo in resInfos) {
        val packageName = resolveInfo.activityInfo.packageName
        try {
            val appInfo = applicationInfo(
                packageName,
                PackageManager.GET_META_DATA.toLong()
            )
            if (appInfo.flags and ApplicationInfo.FLAG_SYSTEM == 0 &&
                appInfo.flags and ApplicationInfo.FLAG_UPDATED_SYSTEM_APP == 0
            ) {
                existingPackages.add(packageName)
            }
        } catch (e: Exception) {
        }
    }
    return existingPackages.toList()
}

@Suppress("ReturnCount")
private fun PackageManager.loadBanner(packageName: String): Drawable? {
    getLeanbackLaunchIntentForPackage(packageName)?.let { intent ->
        getActivityBanner(intent)?.let { return it }
    }
    getLaunchIntentForPackage(packageName)?.let { intent ->
        getActivityBanner(intent)?.let { return it }
    }
    val info = applicationInfo(
        packageName,
        PackageManager.GET_META_DATA.toLong()
    )
    return info.loadBanner(this) ?: info.loadIcon(this)
}

private fun PackageManager.loadLabel(packageName: String): String = applicationInfo(
    packageName,
    PackageManager.GET_META_DATA.toLong()
).loadLabel(this).toString()

private fun PackageManager.getAppVersion(packageName: String): String? {
    return try {
        val packageInfo = packageInfo(packageName, 0)
        packageInfo.versionName
    } catch (e: Exception) {
        null
    }
}

private fun PackageManager.getAppCategory(packageName: String): String? {
    return try {
        val appInfo = applicationInfo(
            packageName,
            PackageManager.GET_META_DATA.toLong()
        )

        appInfo.metaData?.getString("android.app.category")?.let { return it }

        val packageNameLower = packageName.lowercase()
        return when {
            packageNameLower.contains("game") || packageNameLower.contains("play") -> "Игры"
            packageNameLower.contains("social") || packageNameLower.contains("facebook") ||
                    packageNameLower.contains("twitter") || packageNameLower.contains("instagram") -> "Социальные сети"

            packageNameLower.contains("message") || packageNameLower.contains("chat") ||
                    packageNameLower.contains("whatsapp") || packageNameLower.contains("telegram") -> "Коммуникации"

            packageNameLower.contains("music") || packageNameLower.contains("spotify") ||
                    packageNameLower.contains("soundcloud") -> "Музыка"

            packageNameLower.contains("video") || packageNameLower.contains("youtube") ||
                    packageNameLower.contains("netflix") -> "Видео"

            packageNameLower.contains("photo") || packageNameLower.contains("camera") ||
                    packageNameLower.contains("gallery") -> "Фото"

            packageNameLower.contains("mail") || packageNameLower.contains("gmail") ||
                    packageNameLower.contains("email") -> "Почта"

            packageNameLower.contains("browser") || packageNameLower.contains("chrome") ||
                    packageNameLower.contains("firefox") -> "Браузер"

            packageNameLower.contains("map") || packageNameLower.contains("navigation") -> "Навигация"
            packageNameLower.contains("bank") || packageNameLower.contains("finance") -> "Финансы"
            packageNameLower.contains("health") || packageNameLower.contains("fitness") -> "Здоровье"
            packageNameLower.contains("education") || packageNameLower.contains("learn") -> "Образование"
            packageNameLower.contains("shopping") || packageNameLower.contains("shop") -> "Покупки"
            packageNameLower.contains("travel") || packageNameLower.contains("booking") -> "Путешествия"
            packageNameLower.contains("news") || packageNameLower.contains("rss") -> "Новости"
            packageNameLower.contains("productivity") || packageNameLower.contains("office") -> "Продуктивность"
            else -> null
        }
    } catch (e: Exception) {
        null
    }
}

fun PackageManager.getApkChecksum(packageName: String): String? {
    return try {
        val appInfo = applicationInfo(packageName, 0)
        val apkPath = appInfo.sourceDir

        val md = MessageDigest.getInstance("SHA-256")
        val inputStream = java.io.FileInputStream(apkPath)
        val buffer = ByteArray(8192)
        var bytesRead: Int
        while (inputStream.read(buffer).also { bytesRead = it } != -1) {
            md.update(buffer, 0, bytesRead)
        }
        inputStream.close()

        val digest = md.digest()
        digest.joinToString("") { "%02x".format(it) }
    } catch (e: Exception) {
        null
    }
}

data class Application(
    val name: String,
    val packageName: String,
    val version: String,
    val category: String,
    val icon: Drawable
)

@SuppressLint("QueryPermissionsNeeded")
fun PackageManager.getAllApplications(): List<Application> {
    val packages = getAllPackages()
    val applications = mutableListOf<Application>()

    for (packageName in packages) {
        try {
            val name = loadLabel(packageName)
            val version = getAppVersion(packageName) ?: "Неизвестно"
            val category = getAppCategory(packageName) ?: "Другое"
            val icon = loadBanner(packageName) ?: applicationInfo(
                packageName,
                PackageManager.GET_META_DATA.toLong()
            ).loadIcon(this)

            applications.add(
                Application(
                    name = name,
                    packageName = packageName,
                    version = version,
                    category = category,
                    icon = icon
                )
            )
        } catch (e: Exception) {
        }
    }

    return applications
}