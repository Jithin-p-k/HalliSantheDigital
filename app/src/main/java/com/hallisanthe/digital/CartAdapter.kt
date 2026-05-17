package com.hallisanthe.digital

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(private val cartList: List<CartItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val cartImage: ImageView = itemView.findViewById(R.id.cartImage)
        val cartName: TextView = itemView.findViewById(R.id.cartName)
        val cartPrice: TextView = itemView.findViewById(R.id.cartPrice)
        val cartQuantity: TextView = itemView.findViewById(R.id.cartQuantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)

        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {

        val item = cartList[position]

        holder.cartImage.setImageResource(item.image)
        holder.cartName.text = item.name
        holder.cartPrice.text = item.price
        holder.cartQuantity.text = "Quantity: ${item.quantity}"
    }

    override fun getItemCount(): Int {
        return cartList.size
    }
}