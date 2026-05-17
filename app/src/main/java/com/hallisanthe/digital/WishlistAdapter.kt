package com.hallisanthe.digital

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WishlistAdapter(
    private val wishlist: List<WishlistItem>
) : RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder>() {

    class WishlistViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val image: ImageView =
            itemView.findViewById(R.id.wishlistImage)

        val name: TextView =
            itemView.findViewById(R.id.wishlistName)

        val price: TextView =
            itemView.findViewById(R.id.wishlistPrice)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WishlistViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wishlist, parent, false)

        return WishlistViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: WishlistViewHolder,
        position: Int
    ) {

        val item = wishlist[position]

        holder.image.setImageResource(item.image)
        holder.name.text = item.name
        holder.price.text = item.price
    }

    override fun getItemCount(): Int {

        return wishlist.size
    }
}