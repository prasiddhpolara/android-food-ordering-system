package com.example.foodorderingsystem

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var llCartItems: LinearLayout
    private lateinit var tvEmpty: TextView
    private lateinit var tvItemTotal: TextView
    private lateinit var tvTax: TextView
    private lateinit var tvDelivery: TextView
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CartManager.initialize(applicationContext)
        LocalStore.init(applicationContext)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)
        applySystemBarInsets(findViewById(R.id.root), findViewById(R.id.bottomNavigation))

        llCartItems = findViewById(R.id.llCartItems)
        tvEmpty = findViewById(R.id.tvEmpty)
        tvItemTotal = findViewById(R.id.tvItemTotal)
        tvTax = findViewById(R.id.tvTax)
        tvDelivery = findViewById(R.id.tvDelivery)
        tvTotal = findViewById(R.id.tvTotal)

        findViewById<Button>(R.id.btnCheckout).setOnClickListener { if (CartManager.isEmpty()) Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show() else startActivity(Intent(this, CheckoutActivity::class.java)) }

        // bottom navigation
        findViewById<View>(R.id.navHome).setOnClickListener { goHome() }
        val hub = { startActivity(Intent(this, FeatureHubActivity::class.java)) }
        findViewById<View>(R.id.navProfile).setOnClickListener { hub() }
        findViewById<View>(R.id.navSupport).setOnClickListener { hub() }
        findViewById<View>(R.id.navSetting).setOnClickListener { hub() }

        render()
    }

    // Redraws every cart row and the totals from CartManager.
    private fun render() {
        llCartItems.removeAllViews()
        val lines = CartManager.lines()
        tvEmpty.visibility = if (lines.isEmpty()) View.VISIBLE else View.GONE

        for ((food, qty) in lines) {
            val row = layoutInflater.inflate(R.layout.item_cart, llCartItems, false)

            row.findViewById<ImageView>(R.id.ivFood).setImageResource(food.imageRes)
            row.findViewById<TextView>(R.id.tvName).text = food.name
            row.findViewById<TextView>(R.id.tvPrice).text = food.price.asMoney()
            row.findViewById<TextView>(R.id.tvQty).text = qty.toString()
            row.findViewById<TextView>(R.id.tvLineTotal).text = (food.price * qty).asMoney()

            // "-" at quantity 1 removes the item from the cart
            row.findViewById<View>(R.id.btnMinus).setOnClickListener {
                CartManager.setQuantity(food.id, qty - 1)
                render()
            }
            row.findViewById<View>(R.id.btnPlus).setOnClickListener {
                CartManager.setQuantity(food.id, qty + 1)
                render()
            }
            llCartItems.addView(row)
        }

        tvItemTotal.text = CartManager.itemTotal().asMoney()
        tvTax.text = CartManager.tax().asMoney()
        tvDelivery.text = CartManager.delivery().asMoney()
        tvTotal.text = CartManager.grandTotal().asMoney()
    }

    private fun checkout() {
        if (CartManager.isEmpty()) {
            Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            return
        }

        val total = CartManager.grandTotal().asMoney()
        AlertDialog.Builder(this)
            .setTitle("Demo checkout complete")
            .setMessage("Your demo order total is $total.\nNo payment was processed and no restaurant order was sent. This is a portfolio demonstration.")
            .setCancelable(false)
            .setPositiveButton("OK") { _, _ ->
                CartManager.clear()
                goHome()
            }
            .show()
    }

    // Returns to the existing Home screen instead of stacking a new one.
    private fun goHome() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(intent)
        finish()
    }

}
