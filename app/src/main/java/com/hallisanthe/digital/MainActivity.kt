package com.hallisanthe.digital

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var searchBar: EditText

    private lateinit var productList: ArrayList<Product>
    private lateinit var originalList: ArrayList<Product>

    private lateinit var db: FirebaseFirestore

    // BANNER SLIDER
    private lateinit var bannerSlider: ViewPager2
    private lateinit var bannerAdapter: BannerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView =
            findViewById(R.id.recyclerView)

        searchBar =
            findViewById(R.id.searchBar)

        bannerSlider =
            findViewById(R.id.bannerSlider)

        recyclerView.layoutManager =
            GridLayoutManager(this, 2)

        productList = ArrayList()
        originalList = ArrayList()

        productAdapter =
            ProductAdapter(productList) { product ->

                val intent =
                    Intent(
                        this,
                        ProductDetailsActivity::class.java
                    )

                intent.putExtra("name", product.name)
                intent.putExtra("price", product.price)
                intent.putExtra("image", product.image)

                startActivity(intent)
            }

        recyclerView.adapter = productAdapter

        db = FirebaseFirestore.getInstance()

        loadProducts()

        // BANNER IMAGES

        val bannerImages: List<Int> = listOf(
            R.drawable.banner1,
            R.drawable.banner2,
            R.drawable.banner3
        )

        bannerAdapter =
            BannerAdapter(bannerImages)

        bannerSlider.adapter =
            bannerAdapter

        // AUTO SLIDE BANNER

        val handler = Handler(Looper.getMainLooper())

        val runnable = object : Runnable {

            override fun run() {

                val nextItem =
                    (bannerSlider.currentItem + 1) % bannerImages.size

                bannerSlider.currentItem = nextItem

                handler.postDelayed(this, 3000)
            }
        }

        handler.postDelayed(runnable, 3000)

        // BOTTOM NAVIGATION

        val bottomNavigation =
            findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )

        bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {
                    true
                }

                R.id.nav_cart -> {

                    startActivity(
                        Intent(
                            this,
                            CartActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }

    private fun loadProducts() {

        db.collection("products")
            .get()
            .addOnSuccessListener { documents ->

                productList.clear()
                originalList.clear()

                for (document in documents) {

                    val name =
                        document.getString("name") ?: ""

                    val price =
                        document.getString("price") ?: ""

                    val imageName =
                        document.getString("image") ?: ""

                    val imageResId =
                        resources.getIdentifier(
                            imageName,
                            "drawable",
                            packageName
                        )

                    val product =
                        Product(
                            name,
                            price,
                            imageResId
                        )

                    productList.add(product)
                    originalList.add(product)
                }

                productAdapter.notifyDataSetChanged()
            }
    }
}