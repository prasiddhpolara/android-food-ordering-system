package com.example.foodorderingsystem

// Single source of truth for all food items shown in the app.
// Change a name or price here and Home, Product and Cart all update.
object FoodData {

    val items = listOf(
        FoodItem(
            1, "Pepperoni pizza", "Pizza", 13.10, R.drawable.pizza2,
            "4.8", "25 min", "250 calories",
            "Hand-stretched crust, mozzarella, tomato sauce and crispy pepperoni slices"
        ),
        FoodItem(
            2, "Cheese Burger", "Burger", 9.76, R.drawable.burgerr,
            "4.9", "20 min", "70 calories",
            "100% Beef Patty, Pasteurized Process American Cheese, Ketchup, Pickle Slices, Onions, Mustard"
        ),
        FoodItem(
            3, "vegetable Pizza", "Pizza", 11.10, R.drawable.pizza3,
            "4.6", "25 min", "210 calories",
            "Fresh bell peppers, olives, onions, mushrooms and sweetcorn on a cheesy base"
        ),
        FoodItem(
            4, "Hot Dog", "Hotdog", 6.50, R.drawable.hotdog2,
            "4.5", "15 min", "290 calories",
            "Grilled sausage in a soft bun with mustard, ketchup and crispy onions"
        ),
        FoodItem(
            5, "Cold Drink", "Drink", 2.50, R.drawable.drink2,
            "4.4", "5 min", "140 calories",
            "Chilled soft drink served with ice"
        )
    )

    fun byId(id: Int): FoodItem? = items.firstOrNull { it.id == id }
}
