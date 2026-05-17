package com.hallisanthe.digital

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var cartRecyclerView: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private lateinit var txtTotal: TextView
    private lateinit var btnCheckout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cart)

        cartRecyclerView =
            findViewById(R.id.cartRecyclerView)

        txtTotal =
            findViewById(R.id.txtTotal)

        btnCheckout =
            findViewById(R.id.btnCheckout)

        cartRecyclerView.layoutManager =
            LinearLayoutManager(this)

        cartAdapter =
            CartAdapter(CartManager.cartItems)

        cartRecyclerView.adapter =
            cartAdapter

        txtTotal.text =
            "Total: ₹${CartManager.getTotalPrice()}"

        btnCheckout.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CheckoutActivity::class.java
                )
            )
        }
    }
}