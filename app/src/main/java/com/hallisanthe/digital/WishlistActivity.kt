package com.hallisanthe.digital

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class WishlistActivity : AppCompatActivity() {

    private lateinit var recyclerWishlist: RecyclerView
    private lateinit var txtWishlist: TextView
    private lateinit var adapter: WishlistAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_wishlist)

        recyclerWishlist = findViewById(R.id.recyclerWishlist)
        txtWishlist = findViewById(R.id.txtWishlist)

        recyclerWishlist.layoutManager =
            LinearLayoutManager(this)

        adapter =
            WishlistAdapter(WishlistManager.wishlistItems)

        recyclerWishlist.adapter = adapter

        txtWishlist.text =
            "Wishlist Items: ${WishlistManager.wishlistItems.size}"
    }
}