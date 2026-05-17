package com.hallisanthe.digital

object WishlistManager {

    val wishlistItems = mutableListOf<WishlistItem>()

    fun addToWishlist(item: WishlistItem) {

        wishlistItems.add(item)
    }
}