package com.openclassrooms.notes.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

/**
 * A data class representing a note.
 */
@Parcelize
data class Note (
    val title : String,
    val body : String
) : Parcelable

