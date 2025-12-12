package com.example.test_task.core.base.models

import android.graphics.drawable.Drawable
import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
data class ApplicationVO(
    val name: String,
    val packageName: String,
    val version: String,
    val category: String,
    @IgnoredOnParcel val icon: Drawable? = null,
    val apkChecksum: String,
) : Parcelable