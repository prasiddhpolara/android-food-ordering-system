package com.example.foodorderingsystem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_FOOD_ID = "food_id"
        private const val MAX_QTY = 99
    }

    private lateinit var food: FoodItem
    private var quantity = 1

    private lateinit var tvQty: TextView
    private lateinit var tvTotalPrice: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CartManager.initialize(applicationContext)
        LocalStore.init(applicationContext)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product)
        applySystemBarInsets(findViewById(R.id.root))

        // which food was tapped on Home? (falls back to the first item)
        val foodId = intent.getIntExtra(EXTRA_FOOD_ID, 2)
        food = FoodData.byId(foodId) ?: FoodData.items.first()

        // fill the screen with this food's data
        findViewById<ImageView>(R.id.ivFood).setImageResource(food.imageRes)
        findViewById<TextView>(R.id.tvName).text = food.name
        findViewById<TextView>(R.id.tvPrice).text = food.price.asMoney()
        findViewById<TextView>(R.id.tvRating).text = food.rating
        findViewById<TextView>(R.id.tvTime).text = food.time
        findViewById<TextView>(R.id.tvCalories).text = food.calories
        findViewById<TextView>(R.id.tvDescription).text = food.description

        tvQty = findViewById(R.id.tvQty)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        refreshQuantity()

        findViewById<View>(R.id.btnMinus).setOnClickListener {
            if (quantity > 1) {
                quantity--
                refreshQuantity()
            }
        }

        findViewById<View>(R.id.btnPlus).setOnClickListener {
            if (quantity < MAX_QTY) {
                quantity++
                refreshQuantity()
            }
        }

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<View>(R.id.btnFavourite).setOnClickListener {
            val saved = LocalStore.set("favourites")
            if (saved.contains(food.id.toString())) saved.remove(food.id.toString()) else saved.add(food.id.toString())
            LocalStore.saveSet("favourites", saved)
            findViewById<View>(R.id.btnFavourite).contentDescription = if (saved.contains(food.id.toString())) "Saved favourite" else "Not saved"
            (it as android.widget.Button).text = if (saved.contains(food.id.toString())) "♥ Saved to favourites" else "♡ Save to favourites"
            Toast.makeText(this, if (saved.contains(food.id.toString())) "Saved to favourites" else "Removed from favourites", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.btnAddToCart).setOnClickListener {
            CartManager.add(food.id, quantity)
            Toast.makeText(this, "$quantity x ${food.name} added to cart", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun refreshQuantity() {
        tvQty.text = quantity.toString()
        tvTotalPrice.text = (food.price * quantity).asMoney()
    }
}
