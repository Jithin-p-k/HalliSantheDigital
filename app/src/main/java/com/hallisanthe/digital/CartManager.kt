package com.hallisanthe.digital

object CartManager {

    val cartItems = ArrayList<CartItem>()

    fun addToCart(item: CartItem) {
        cartItems.add(item)
    }

    fun getTotalPrice(): Int {

        var total = 0

        for (item in cartItems) {

            val cleanPrice =
                item.price.replace("₹", "")

            total += cleanPrice.toInt()
        }

        return total
    }
}