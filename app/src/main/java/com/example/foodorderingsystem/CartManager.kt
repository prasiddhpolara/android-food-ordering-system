package com.example.foodorderingsystem

import android.content.Context

/** A small local cart store. Cart contents survive app restarts on this device. */
object CartManager {
    const val TAX = 2.00
    const val DELIVERY = 10.00
    private const val PREFS = "food_order_cart"
    private const val KEY_ITEMS = "quantities"
    private const val MAX_QTY = 99

    private val quantities = LinkedHashMap<Int, Int>()
    private var initialized = false

    @Synchronized
    fun initialize(context: Context) {
        if (initialized) return
        appContext = context.applicationContext
        val stored = context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_ITEMS, "")
            .orEmpty()
        if (stored.isNotBlank()) {
            stored.split(',').forEach { entry ->
                val parts = entry.split(':')
                if (parts.size == 2) {
                    val id = parts[0].toIntOrNull()
                    val qty = parts[1].toIntOrNull()
                    if (id != null && FoodData.byId(id) != null && qty != null && qty in 1..MAX_QTY) {
                        quantities[id] = qty
                    }
                }
            }
        }
        initialized = true
    }

    @Synchronized
    fun add(foodId: Int, qty: Int = 1) {
        if (FoodData.byId(foodId) == null || qty <= 0) return
        quantities[foodId] = ((quantities[foodId] ?: 0) + qty).coerceAtMost(MAX_QTY)
        persist()
    }

    @Synchronized
    fun setQuantity(foodId: Int, qty: Int) {
        if (qty <= 0) quantities.remove(foodId)
        else if (FoodData.byId(foodId) != null) quantities[foodId] = qty.coerceAtMost(MAX_QTY)
        persist()
    }

    @Synchronized
    fun lines(): List<Pair<FoodItem, Int>> =
        quantities.mapNotNull { (id, qty) -> FoodData.byId(id)?.let { it to qty } }

    @Synchronized fun isEmpty(): Boolean = quantities.isEmpty()
    fun itemTotal(): Double = lines().sumOf { (food, qty) -> food.price * qty }
    fun tax(): Double = if (isEmpty()) 0.0 else TAX
    fun delivery(): Double = if (isEmpty()) 0.0 else DELIVERY
    fun grandTotal(): Double = itemTotal() + tax() + delivery()

    @Synchronized
    fun clear() {
        quantities.clear()
        persist()
    }

    @Synchronized
    private fun persist() {
        // initialize() is called by each entry activity before cart actions are available.
        if (!initialized) return
        // Context is captured lazily through the application context below.
        appContext?.getSharedPreferences(PREFS, Context.MODE_PRIVATE)?.edit()
            ?.putString(KEY_ITEMS, quantities.entries.joinToString(",") { "${it.key}:${it.value}" })
            ?.apply()
    }

    @Volatile private var appContext: Context? = null
}
