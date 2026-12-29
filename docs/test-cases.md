#App Overview
This is the shop app for logged users with nine screens:
Login / Register – authentication entry points. A user must be logged in to use the app. 
Home – product catalog with category filtering. 
Search – find products by name. 
Favorites – products the user marked with the heart icon.
Profile – account information (username, phone, address, photo, date of birth).
Product – product details with an "Add to cart" action.
Cart – selected items, quantity changes, removal.
Payment – checkout and payment details.

Navigation:Home, Search, Favorites and Profile are top-level sections
reachable from bottom navigation bar. Opening a product from Home,
Search or Favorites leads to the Product screen. Cart is opened from
Home section right corner and leads to Payment. Login and Register
are shown before the main sections when the user is not authenticated.

Critical flows:
Log in - log in in the app
Sign up - create a new user
Adding product to favorites - select a product from home/search section, click heart icon, go to favorites section and check the added product
Buy a product - select a product from home/search section, add to cart, check the cart, checkout, add payment method, pay
Edit a cart - add several products to cart, check their presence, try to delete/change amount of products
Search for a product – enter a product name on Search, check the results

### TC-01: Log in with valid credentials
Preconditions:
- App is installed and launched, user is logged out.
- A registered test user exists (email: <TEST_EMAIL>, password: <TEST_PASSWORD>).
Steps:
1. On the Login screen, enter the test user's email.
2. Enter the test user's password.
3. Tap the "Log in" button.
Expected result: The user is logged in and the Home screen with "Discover Products" is displayed.
### TC-02: Sign up with a new user
Preconditions:
- App is launched, user is logged out.
- A unique email that is not registered yet is prepared (e.g. user+<timestamp>@example.com).
Steps:
1. On the Login screen, open the Register (Sign up) screen.
2. Fill in all required fields with valid data and the unique email.
3. Tap the "Sign up" button.
Expected result: The account is created and the user gets access to the
app (Home screen is displayed). [VERIFY: does the app require email verification
or log in afterwards?]
### TC-03: Add a product to favorites
Preconditions:
- User is logged in.
- Favorites list is empty.
Steps:
1. On the Home screen, tap the heart icon of any product. Remember its name.
2. Open the Favorites section.
Expected result: The heart icon of the product is marked as active, and the
product appears in the Favorites list with the same name.
### TC-04: Buy a product
Preconditions:
- User is logged in.
- Cart is empty.
- Payment test data is prepared [VERIFY: which payment fields are required].
Steps:
1. On the Home screen, open any product.
2. Tap "Add to cart".
3. Open the Cart and check the product is listed.
4. Proceed to checkout.
5. Add a payment method with valid data.
6. Confirm the payment.
Expected result: The order is completed successfully, a confirmation is
shown [VERIFY: what exactly is shown], and the cart is empty afterwards.
### TC-05: Change quantity and remove a product in the cart
Preconditions:
- User is logged in.
- Cart contains two different products, each with quantity 1.
Steps:
1. Open the Cart.
2. Increase the quantity of the first product to 2.
3. Remove the second product.
Expected result: The first product shows quantity 2 and the total price is
recalculated accordingly. The second product is no longer in the cart.
### TC-06: Search for a product by name
Preconditions:
- User is logged in.
- At least one product with a known name exists in the catalog.
Steps:
1. Open the Search screen.
2. Enter the name (or a part of the name) of an existing product.
Expected result: 
3. The result list shows the matching product(s). Tapping a
result opens the Product screen with the same product name.
### TC-07: Log in with an invalid email format
Preconditions:
- App is launched, user is logged out.
Steps:
1. On the Login screen, enter an email without the "@" sign (e.g. "testuser.example.com").
2. Enter any password.
3. Tap the "Log in" button.
Expected result: The user is not logged in and stays on the Login screen.
A validation error about the email is shown [VERIFY: exact message and
whether it appears before or after tapping the button].
### TC-08: Log in with a wrong password
Preconditions:
- App is launched, user is logged out.
- A registered test user exists (email: <TEST_EMAIL>).
Steps:
1. On the Login screen, enter the test user's email.
2. Enter an incorrect password.
3. Tap the "Log in" button.
Expected result: The user is not logged in and stays on the Login screen.
An authentication error is shown.
### TC-09: Log in with a not registered email
Preconditions:
- App is launched, user is logged out.
Steps:
1. On the Login screen, enter a valid-format email that is not registered.
2. Enter any password.
3. Tap the "Log in" button.
Expected result: The user is not logged in and an error is shown
[VERIFY: exact message]. The app does not crash.
### TC-10: Log in with empty fields
Preconditions:
- App is launched, user is logged out.
Steps:
1. On the Login screen, leave the email and password fields empty.
2. Tap the "Log in" button.
Expected result: The user is not logged in. Validation errors are shown for
the empty fields, or the "Log in" button is disabled [VERIFY: which one].
### TC-11: Sign up with an invalid email format
Preconditions:
- App is launched, user is logged out.
Steps:
1. Open the Register screen.
2. Fill in all fields with valid data, but enter an email without the "@" sign.
3. Tap the "Sign up" button.
Expected result: The account is not created and the user stays on the Register
screen. A validation error about the email is shown [VERIFY: exact message].
