# Amazon Mobile App – Top 100 Test Cases

Prepared by: Madhu Shree  
Device: OPPO Reno2 F  
OS: Android 11

**Priority:** P0 = Critical, P1 = High, P2 = Medium  
**Smoke Suite:** The first 15 cases are marked [SMOKE].

| ID | Module | Scenario | Precondition | Steps | Test Data | Expected Result | Priority | Type |
|---|---|---|---|---|---|---|---|---|
| TC001 | Login | [SMOKE] Sign in with valid details | Existing test account | Open app, enter valid details, sign in | Valid test account | User signs in successfully | P0 | Functional |
| TC002 | Login | [SMOKE] Sign out | User is signed in | Open account menu and sign out | N/A | User signs out successfully | P1 | Functional |
| TC003 | Search | [SMOKE] Search for a product | App is open | Tap search, enter product name | Mobile phone | Relevant products are displayed | P0 | Functional |
| TC004 | Search | Search with partial product name | App is open | Enter part of a product name | Mob | Relevant suggestions or results appear | P1 | Functional |
| TC005 | Search | [SMOKE] Search with no matching product | App is open | Search for an unlikely product name | XYZ product 987654 | No-results message is displayed | P1 | Negative |
| TC006 | Filter | [SMOKE] Apply a product filter | Search results are displayed | Open filters and select a filter | Brand filter | Results match the selected filter | P1 | Functional |
| TC007 | Sort | [SMOKE] Sort products by price | Search results are displayed | Select price: low to high | Product search | Products are sorted by increasing price | P1 | Functional |
| TC008 | Product | [SMOKE] Open product details | Product results are displayed | Select a product | Any available product | Product details are displayed | P0 | Functional |
| TC009 | Product | View product images | Product details are open | Swipe through product images | Selected product | Available images are displayed | P2 | Functional |
| TC010 | Product | View customer reviews | Product details are open | Scroll to customer reviews | Selected product | Customer reviews are displayed | P1 | Functional |
| TC011 | Cart | [SMOKE] Add product to Cart | Product is available | Tap Add to Cart | Available product | Product is added to Cart | P0 | Functional |
| TC012 | Cart | [SMOKE] Update product quantity | Cart contains a product | Change quantity | Quantity 2 | Cart quantity updates correctly | P1 | Functional |
| TC013 | Cart | [SMOKE] Remove product from Cart | Cart contains a product | Tap Delete or Remove | Existing cart product | Product is removed from Cart | P1 | Functional |
| TC014 | Wishlist | [SMOKE] Add product to Wishlist | User is signed in | Open product and tap Wishlist | Available product | Product is saved to Wishlist | P1 | Functional |
| TC015 | Wishlist | Open a saved Wishlist product | Wishlist contains a product | Open Wishlist and select product | Saved product | Product details open correctly | P2 | Functional |
| TC016 | Coupon | Apply a valid coupon | Eligible product is available | Enter a valid coupon at checkout | Active eligible coupon | Discount is shown when applicable | P1 | Functional |
| TC017 | Coupon | Apply an invalid coupon | Coupon entry is available | Enter an incorrect coupon | INVALID123 | Appropriate error message appears | P1 | Negative |
| TC018 | Checkout | Review delivery address | Test account has an address | Open checkout and review address | Saved test address | Correct address details are displayed | P0 | Functional |
| TC019 | Checkout | Review available payment methods | Checkout is open | Continue to payment selection, without paying | N/A | Available payment methods are displayed | P0 | Functional |
| TC020 | Orders | Track an existing order | An existing order is available | Open Your Orders and select Track Package | Existing order | Available tracking information is displayed | P1 | Functional |

## Execution Note


| TC021 | Cart | Add an unavailable product | Product is unavailable | Open product details | Unavailable product | Add to Cart option is disabled or unavailable | P1 | Negative |
| TC022 | Cart | Set quantity to zero | Cart contains a product | Try entering 0 as quantity | 0 | App prevents invalid quantity or removes item according to its design | P1 | Edge |
| TC023 | Cart | Enter a negative quantity | Cart contains a product | Try entering -1 | -1 | App rejects the invalid quantity | P1 | Negative |
| TC024 | Cart | Enter a very large quantity | Cart contains a product | Enter an unusually large quantity | 9999 | App validates quantity and displays an appropriate message | P1 | Edge |
| TC025 | Search | Search with an empty input | App is open | Tap search without entering text | Empty | App handles empty search without crashing | P2 | Negative |
| TC026 | Search | Search while internet is disconnected | App is open | Disconnect internet and search | Headphones | App displays a network error or retry option | P1 | Negative |
| TC027 | Checkout | Continue without a delivery address | Test account has no saved address | Open checkout | No address | App asks the user to add an address | P1 | Negative |
| TC028 | Checkout | Enter an invalid PIN code | Address form is available | Enter an invalid PIN code | 123 | App displays a validation message | P1 | Negative |
| TC029 | Coupon | Apply an expired coupon | Coupon field is available | Enter an expired coupon | Expired test coupon | App rejects the coupon and explains why | P1 | Negative |
| TC030 | Coupon | Apply an empty coupon | Coupon field is available | Submit without entering a coupon | Empty | App handles the empty input appropriately | P2 | Negative |
| TC031 | Performance | Check app launch time | App is installed | Close and reopen the app | N/A | App launches within an acceptable time | P2 | Performance |
| TC032 | Performance | Check search response time | Internet is available | Search for a product | Headphones | Search results load within an acceptable time | P2 | Performance |
| TC033 | Performance | Check scrolling performance | Product list is displayed | Scroll through product results | Product list | Scrolling is smooth without freezing | P2 | Performance |
| TC034 | Security | Check password masking | Sign-in screen is open | Enter password | Test password | Password characters are masked | P1 | Security |
| TC035 | Security | Check session after sign out | User is signed in | Sign out and use the Back button | Test account | Signed-out user cannot access protected account pages | P0 | Security |
| TC036 | Usability | Check search bar visibility | App home screen is open | Observe the search bar | N/A | Search bar is easy to locate | P2 | Usability |
| TC037 | Usability | Check error message readability | An error can be triggered safely | Observe the error message | Invalid test input | Error message is clear and understandable | P2 | Usability |
| TC038 | Accessibility | Check screen reader labels | Accessibility feature is enabled | Navigate using screen reader | N/A | Important controls have understandable labels | P2 | Accessibility |
| TC039 | Accessibility | Check text readability | App is open | Increase device text size and inspect screens | Large text setting | Important text remains readable | P2 | Accessibility |
| TC040 | Accessibility | Check button visibility | App is open | Inspect important buttons | N/A | Buttons are distinguishable and easy to identify | P2 | Accessibility |
These are planned test cases. Results must be recorded only after actual testing.

Do not place a real order or make a payment. Stop before Place Order or payment confirmation.

| TC041 | Compatibility | Check app on Android 11 | App is installed | Open and navigate through app | OPPO Reno2 F, Android 11 | App works correctly | P1 | Compatibility |
| TC042 | Compatibility | Check portrait orientation | App is open | Use app in portrait mode | Portrait | Screen displays correctly | P2 | Compatibility |
| TC043 | Compatibility | Check screen rotation | App is open | Rotate device if supported | Landscape | Layout adjusts without overlapping | P2 | Compatibility |
| TC044 | Network | Switch from Wi-Fi to mobile data | App is open | Change network connection | Wi-Fi and mobile data | App continues working or shows a clear reconnect message | P1 | Compatibility |
| TC045 | Network | Use app with slow internet | App is open | Use a slow connection and search | Product name | Loading indicator or clear message appears | P2 | Performance |
| TC046 | Interruption | Receive a phone call while browsing | App is open | Receive and end a call | Incoming call | App resumes without losing important progress | P2 | Interruption |
| TC047 | Interruption | Minimize and reopen app | App is open | Move to another app and return | N/A | App resumes correctly | P2 | Interruption |
| TC048 | Interruption | Lock and unlock device | App is open | Lock screen and unlock device | N/A | App behaves correctly after unlocking | P2 | Interruption |
| TC049 | Orders | View order history | Existing orders are available | Open Your Orders | Existing account | Order history is displayed | P1 | Functional |
| TC050 | Orders | Open order details | Existing order is available | Select an order | Existing order | Correct order details are displayed | P1 | Functional |
| TC051 | Returns | View return eligibility | Eligible existing order is available | Open order and view return options | Existing order | Return eligibility is displayed | P1 | Functional |
| TC052 | Returns | View return policy | App is open | Open return policy information | N/A | Return policy details are displayed | P2 | Functional |
| TC053 | Reviews | Open review form | Eligible purchased product is available | Open review entry screen | Existing eligible product | Review form is displayed | P2 | Functional |
| TC054 | Reviews | Submit empty review | Review form is open | Try submitting without required details | Empty review | App displays validation guidance | P2 | Negative |
| TC055 | Account | View account details | User is signed in | Open Your Account | Test account | Account details are displayed correctly | P1 | Functional |
| TC056 | Account | Navigate back from account page | Account page is open | Tap Back | N/A | Previous screen opens correctly | P2 | Usability |
| TC057 | Localization | Check currency display | Product page is open | Observe displayed price | India region | Price is displayed in the correct regional currency | P2 | Localization |
| TC058 | Localization | Check date format | Order details are open | Observe displayed dates | Existing order | Dates are displayed clearly and consistently | P2 | Localization |
| TC059 | Compatibility | Check app after screen-size change | App is open | Change display size if supported | Device display settings | Content remains readable and usable | P2 | Compatibility |
| TC060 | Security | Check app logout after session expiry | Test session can safely expire | Wait for session expiry or use a test session | Test account | App requests sign-in when required | P1 | Security |
| TC061 | Search | Search using uppercase letters | App is open | Enter uppercase product name | HEADPHONES | Relevant results appear | P2 | Functional |
| TC062 | Search | Search using lowercase letters | App is open | Enter lowercase product name | headphones | Relevant results appear | P2 | Functional |
| TC063 | Search | Search using spaces | App is open | Search with spaces before and after text | " headphones " | App handles extra spaces appropriately | P2 | Edge |
| TC064 | Search | Search using special characters | App is open | Enter special characters | @#$% | App handles input without crashing | P2 | Negative |
| TC065 | Filter | Clear applied filters | A filter is applied | Select Clear Filters | N/A | Filters are removed | P2 | Functional |
| TC066 | Filter | Apply multiple filters | Search results are displayed | Select two available filters | Brand and price | Results match selected filters | P1 | Functional |
| TC067 | Sort | Sort by customer rating | Search results are displayed | Select rating sort option if available | Customer rating | Results follow selected sorting option | P2 | Functional |
| TC068 | Product | Open product with unavailable stock | Product is listed | Open unavailable product | Out-of-stock product | Availability status is displayed | P1 | Functional |
| TC069 | Product | Check product price | Product details are open | Observe displayed price | Selected product | Price is displayed clearly | P1 | Functional |
| TC070 | Product | Check delivery information | Product details are open | View delivery information | Delivery PIN code | Available delivery information is displayed | P1 | Functional |
| TC071 | Cart | Open empty Cart | Cart has no products | Tap Cart | Empty cart | Empty-cart message is displayed | P2 | Functional |
| TC072 | Cart | Check Cart total | Cart contains a product | Review displayed total | Existing cart item | Total is calculated and displayed correctly | P1 | Functional |
| TC073 | Wishlist | Remove product from Wishlist | Wishlist contains a product | Remove saved product | Saved product | Product is removed from Wishlist | P2 | Functional |
| TC074 | Wishlist | Open empty Wishlist | Wishlist is empty | Open Wishlist | N/A | Empty-Wishlist message is displayed | P2 | Functional |
| TC075 | Checkout | Change delivery address | Multiple saved addresses exist | Select another saved address | Test address | Selected address is displayed | P1 | Functional |
| TC076 | Checkout | Go back from checkout | Checkout review is open | Tap Back | N/A | Previous screen opens without unexpected errors | P2 | Usability |
| TC077 | Network | Disconnect internet while opening product | Product list is displayed | Disconnect internet and open product | N/A | App shows an appropriate network message | P1 | Negative |
| TC078 | Network | Reconnect internet after failure | Network error is displayed | Restore internet and retry | N/A | App loads the requested information | P1 | Recovery |
| TC079 | Performance | Check repeated screen navigation | App is open | Move between Home, Search and Cart repeatedly | N/A | App remains responsive | P2 | Performance |
| TC080 | Performance | Check repeated product searches | App is open | Search for different products several times | Multiple product names | Search works without freezing | P2 | Performance |
| TC081 | Accessibility | Check screen reader navigation order | Screen reader is enabled | Navigate through the Home screen | N/A | Controls are announced in a logical order | P2 | Accessibility |
| TC082 | Accessibility | Check colour contrast | App is open | Inspect text and background | N/A | Text is distinguishable from background | P2 | Accessibility |
| TC083 | Accessibility | Check touch target size | App is open | Inspect important buttons | N/A | Buttons are easy to tap | P2 | Accessibility |
| TC084 | Usability | Check loading indicator | App is open | Open a product page | Available product | Loading status is clear | P2 | Usability |
| TC085 | Usability | Check navigation menu | App is open | Open navigation menu | N/A | Menu options are understandable | P2 | Usability |
| TC086 | Security | Check password visibility option | Sign-in screen is open | Use password visibility toggle | Test password | Password visibility changes as expected | P1 | Security |
| TC087 | Security | Check sensitive information in screenshots | Test account is open | Inspect screens for exposed sensitive details | N/A | Sensitive information is appropriately protected | P1 | Security |
| TC088 | Compatibility | Check app after device restart | App is installed | Restart device and open app | OPPO Reno2 F | App opens and works correctly | P2 | Compatibility |
| TC089 | Compatibility | Check app after app update | Update is available | Update app and open it | Latest available version | App opens and existing data is handled correctly | P1 | Compatibility |
| TC090 | Interruption | Handle notification during browsing | App is open | Receive and dismiss a notification | Test notification | App resumes correctly | P2 | Interruption |
| TC091 | Functional | Open Help section | App is open | Navigate to Help | N/A | Help information is displayed | P2 | Functional |
| TC092 | Functional | Open Customer Service | App is open | Navigate to Customer Service | N/A | Available support options are displayed | P2 | Functional |
| TC093 | Functional | Check product availability by PIN code | Product page is open | Enter a valid serviceable PIN code | Valid PIN code | Delivery availability is displayed | P1 | Functional |
| TC094 | Negative | Enter alphabetic PIN code | Address form is open | Enter letters in PIN field | ABCDEF | App rejects invalid PIN input | P1 | Negative |
| TC095 | Negative | Enter incomplete PIN code | Address form is open | Enter fewer than 6 digits | 12345 | App displays validation guidance | P1 | Negative |
| TC096 | Edge | Enter PIN code with leading zero | Address form is open | Enter a 6-digit PIN starting with zero | 012345 | Input is handled according to PIN validation rules | P2 | Edge |
| TC097 | Functional | Check product availability after changing PIN | Product page is open | Change delivery PIN code | Two valid test PIN codes | Delivery availability updates correctly | P1 | Functional |
| TC098 | Functional | Check cart after app restart | Cart contains a product | Close and reopen app, then open Cart | Existing cart item | Cart contents are retained as expected | P1 | Functional |
| TC099 | Functional | Check Wishlist after app restart | Wishlist contains a product | Close and reopen app, then open Wishlist | Saved product | Wishlist contents are retained as expected | P1 | Functional |
| TC100 | Compatibility | Check app behaviour with low battery | Device battery is low | Open and navigate through app | Low battery condition | App remains usable without unexpected errors | P2 | Compatibility |
