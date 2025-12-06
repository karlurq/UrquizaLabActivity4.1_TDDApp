package com.example.urq_ttd

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ListItem(
    val position: Int,
    val title: String
) : Parcelable
