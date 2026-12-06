
# Amazon App – 15 End-to-End Test Scenarios

Device: OPPO Reno2 F  
OS: Android 11

## E2E-01: User Login
1. Open Amazon app.
2. Tap Sign in.
3. Enter a registered email or mobile number.
4. Enter the correct password.
5. Tap Sign in.
Expected Result: User should log in successfully.

## E2E-02: Search for a Product
1. Open Amazon app.
2. Tap the search box.
3. Enter "mobile phone".
4. Tap Search.
Expected Result: Relevant mobile phones should appear.

## E2E-03: View Product Details
1. Search for a product.
2. Select a product from the results.
3. Open its product page.
4. Check price, images and description.
Expected Result: Correct product details should be displayed.

## E2E-04: Add Product to Cart
1. Open a product page.
2. Select an available option if required.
3. Tap Add to Cart.
4. Open the cart.
Expected Result: Selected product should appear in the cart.

## E2E-05: Update Cart Quantity
1. Open the cart.
2. Select a product.
3. Change its quantity.
4. Check the updated total.
Expected Result: Quantity and total should update correctly.

## E2E-06: Remove Product from Cart
1. Open the cart.
2. Select a product.
3. Tap Delete or Remove.
Expected Result: Product should be removed from the cart.

## E2E-07: Add Delivery Address
1. Sign in.
2. Open account settings.
3. Go to Your Addresses.
4. Add a valid delivery address.
5. Save the address.
Expected Result: Address should be saved successfully.

## E2E-08: Select Delivery Address
1. Add a product to the cart.
2. Proceed towards checkout.
3. Select a saved delivery address.
Expected Result: Selected address should be displayed.

## E2E-09: Apply Valid Coupon
1. Add an eligible product to the cart.
2. Open checkout.
3. Enter a valid coupon code.
4. Apply the coupon.
Expected Result: Eligible discount should be applied.

## E2E-10: Apply Invalid Coupon
1. Open checkout for an eligible cart.
2. Enter an invalid coupon code.
3. Tap Apply.
Expected Result: An appropriate error message should appear.

## E2E-11: Change Payment Method
1. Proceed to checkout.
2. View available payment methods.
3. Select an available payment method.
Expected Result: Selected payment method should be displayed.

## E2E-12: Check Order Summary
1. Add a product to the cart.
2. Proceed to checkout.
3. Review product price, delivery charges and total.
Expected Result: Order summary should show correct amounts.

## E2E-13: Track an Existing Order
1. Sign in to the account.
2. Open Your Orders.
3. Select an existing order.
4. Tap Track Package if available.
Expected Result: Available order tracking details should appear.

## E2E-14: Logout
1. Open the account menu.
2. Find the Sign Out option.
3. Tap Sign Out.
4. Confirm if requested.
Expected Result: User should be signed out.

## E2E-15: Internet Interruption
1. Open Amazon app.
2. Search for a product.
3. Turn off internet while results are loading.
4. Observe the app.
5. Restore internet connection.
Expected Result: App should handle the interruption and recover appropriately.

## Execution Note
These are planned test scenarios. Actual results must be recorded only after executing them on the app. Do not place a real order or make a payment during testing.

