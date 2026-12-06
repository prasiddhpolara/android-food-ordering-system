# Foodie – Android Food Ordering Demo

A Kotlin + XML Android portfolio project. It runs locally on an Android device/emulator and demonstrates a food ordering flow without a remote backend.

## Features
- Welcome screen, food catalogue, category filters, search and product details
- Add to cart, quantity controls, persistent local cart and automatic totals
- Local demo account creation/profile editing and logout (not secure production authentication)
- Save/remove favourite foods (tap the Save to favourites button on a product page)
- Add and clear local delivery addresses
- Checkout with address validation, item/tax/delivery summary and `FOOD10` coupon (10% off item subtotal)
- Cash-on-delivery demo and simulated online-payment success (no money is charged)
- Local order history and manually advanced simulated tracking: Order placed → Preparing → Out for delivery → Delivered
- Local ratings/reviews, in-app order update list, support/FAQ information and local data settings
- Data stored on the device using SharedPreferences; cart/order/account data survives app restarts

## Run in Android Studio
1. Install Android Studio and its Android SDK (the project uses compile SDK 37 and minimum Android API 24).
2. Extract this ZIP.
3. In Android Studio choose **Open** and select the `FoodOrderingSystem` folder (the folder containing `settings.gradle.kts`).
4. Allow Gradle sync to finish. Install any SDK platform Android Studio requests.
5. Create an emulator (API 24 or newer) or connect an Android phone with USB debugging enabled.
6. Select the `app` run configuration and press **Run**.

On Windows you can also open PowerShell in the project folder and run:
```powershell
.\gradlew.bat assembleDebug
```
The debug APK is generated at `app\build\outputs\apk\debug\app-debug.apk` if the Android SDK is configured.

## Demo walkthrough
1. Tap Get Started, search/filter foods and open a product.
2. Save a favourite and add food to the cart.
3. Open the cart and tap Checkout.
4. Enter a delivery address, optionally apply `FOOD10`, choose a payment demo and place the order.
5. Open the profile/account tab, choose My orders & simulated tracking, select an order and advance its status.
6. Try reviews, addresses, notifications and settings.

## Important limitations
This is a student portfolio demo, not a production ordering service. Account credentials are not securely authenticated; all data is local to one device. Online payment is simulated and does not use a payment gateway. Cash on delivery is a demo selection only. Tracking status is manually advanced and is not connected to a courier. There is no cloud sync, restaurant admin panel, real push notification service, live inventory, server-side validation or actual order dispatch. Food prices, ratings, calorie counts, tax and delivery charges are sample data. Product feedback and demo orders remain local on the device.

## Suggested next improvements
Add a secure backend/API, real authentication, server-side order storage, admin menu management, payment gateway sandbox integration, push notifications and courier/location integration before describing this as a real-world commerce application.
