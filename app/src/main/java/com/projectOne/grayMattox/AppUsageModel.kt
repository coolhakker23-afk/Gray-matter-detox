package com.projectOne.grayMattox

import android.graphics.drawable.Drawable

data class AppUsageModel(
    val appName : String,
    val packageName : String,
    val usageTimeMs : Long,
    val icon : Drawable?
)