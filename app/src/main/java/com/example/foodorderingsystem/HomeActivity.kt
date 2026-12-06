package com.example.foodorderingsystem

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var llRecommended: LinearLayout
    private lateinit var etSearch: EditText

    private var selectedCategory: String? = null   // null = show all categories
    private var searchText = ""

    // category name -> its pill view (used to highlight the selected one)
    private val categoryViews = mutableMapOf<String, View>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CartManager.initialize(applicationContext)
        LocalStore.init(applicationContext)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        applySystemBarInsets(findViewById(R.id.root), findViewById(R.id.bottomNavigation))

        llRecommended = findViewById(R.id.llRecommended)
        etSearch = findViewById(R.id.etSearch)

        setupSearch()
        setupCategories()
        setupBanner()
        setupBottomNav()
        showFoods()
    }

    // ---------- Search ----------
    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                searchText = s?.toString()?.trim() ?: ""
                showFoods()
            }
        })
    }

    // ---------- Categories ----------
    private fun setupCategories() {
        categoryViews["Pizza"] = findViewById(R.id.catPizza)
        categoryViews["Burger"] = findViewById(R.id.catBurger)
        categoryViews["Hotdog"] = findViewById(R.id.catHotdog)
        categoryViews["Drink"] = findViewById(R.id.catDrink)

        for ((category, view) in categoryViews) {
            view.setOnClickListener {
                // tapping the selected category again clears the filter
                selectedCategory = if (selectedCategory == category) null else category
                showFoods()
            }
        }

        findViewById<TextView>(R.id.tvSeeMore).setOnClickListener {
            selectedCategory = null
            etSearch.setText("")      // also triggers showFoods() through the TextWatcher
            showFoods()
        }
    }

    private fun highlightSelectedCategory() {
        for ((category, view) in categoryViews) {
            view.setBackgroundResource(
                if (category == selectedCategory) R.drawable.bg_rounded_orange
                else R.drawable.bg_category_pill
            )
        }
    }

    // ---------- Recommended list ----------
    private fun showFoods() {
        highlightSelectedCategory()
        llRecommended.removeAllViews()

        val foods = FoodData.items.filter { food ->
            (selectedCategory == null || food.category == selectedCategory) &&
                food.name.contains(searchText, ignoreCase = true)
        }

        if (foods.isEmpty()) {
            val empty = TextView(this)
            empty.text = "No food found"
            empty.setPadding(8, 24, 8, 24)
            llRecommended.addView(empty)
            return
        }

        for (food in foods) {
            val card = layoutInflater.inflate(R.layout.item_food_card, llRecommended, false)
            card.findViewById<ImageView>(R.id.ivFood).setImageResource(food.imageRes)
            card.findViewById<TextView>(R.id.tvName).text = food.name
            card.findViewById<TextView>(R.id.tvPrice).text = food.price.asMoney()

            // tap the card -> product details
            card.setOnClickListener { openProduct(food.id) }

            // tap the + button -> quick add 1 to cart
            card.findViewById<View>(R.id.btnAdd).setOnClickListener {
                CartManager.add(food.id)
                Toast.makeText(this, "${food.name} added to cart", Toast.LENGTH_SHORT).show()
            }
            llRecommended.addView(card)
        }
    }

    private fun openProduct(foodId: Int) {
        val intent = Intent(this, ProductActivity::class.java)
        intent.putExtra(ProductActivity.EXTRA_FOOD_ID, foodId)
        startActivity(intent)
    }

    // ---------- Banner ----------
    private fun setupBanner() {
        findViewById<View>(R.id.btnOrderNow).setOnClickListener {
            openProduct(2)   // Cheese Burger is the banner dish
        }
    }

    // ---------- Bottom navigation ----------
    private fun setupBottomNav() {
        findViewById<View>(R.id.navCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        val hub = { startActivity(Intent(this, FeatureHubActivity::class.java)) }
        findViewById<View>(R.id.navProfile).setOnClickListener { hub() }
        findViewById<View>(R.id.navSupport).setOnClickListener { hub() }
        findViewById<View>(R.id.navSetting).setOnClickListener { hub() }
    }

}
