package com.hallisanthe.digital

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var productImage: ImageView
    private lateinit var productName: TextView
    private lateinit var productPrice: TextView

    private lateinit var btnBuyNow: Button
    private lateinit var btnWishlist: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_product_details)

        productImage =
            findViewById(R.id.productDetailImage)

        productName =
            findViewById(R.id.productDetailName)

        productPrice =
            findViewById(R.id.productDetailPrice)

        btnBuyNow =
            findViewById(R.id.btnBuyNow)

        btnWishlist =
            findViewById(R.id.btnWishlist)

        val name =
            intent.getStringExtra("name")

        val price =
            intent.getStringExtra("price")

        val image =
            intent.getIntExtra("image", 0)

        productName.text = name
        productPrice.text = price
        productImage.setImageResource(image)

        btnBuyNow.setOnClickListener {

            val cartItem = CartItem(
                name ?: "",
                price ?: "",
                image,
                1
            )

            CartManager.addToCart(cartItem)

            Toast.makeText(
                this,
                "Added to Cart 🛒",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnWishlist.setOnClickListener {

            val wishlistItem = WishlistItem(
                name ?: "",
                price ?: "",
                image
            )

            WishlistManager.addToWishlist(wishlistItem)

            Toast.makeText(
                this,
                "Added to Wishlist ❤️",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}