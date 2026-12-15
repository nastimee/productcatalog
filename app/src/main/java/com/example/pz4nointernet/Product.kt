package com.example.pz4nointernet

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Int,
    var title: String,
    var description: String,
    var price: Double,
    var imageResId: Int
) : Parcelable {
    companion object {
        const val EXTRA_PRODUCT_ID = "product_id"
    }
}
