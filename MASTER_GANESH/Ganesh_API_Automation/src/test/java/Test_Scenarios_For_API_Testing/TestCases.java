package Test_Scenarios_For_API_Testing;

public class TestCases {
	
	// PRODUCT MANAGEMENT TEST CASES
	/**
	 * 1. Retrieve Products
Test Case 1: Retrieve All Products

Test Case ID: PM-001
Description: Validate the API for retrieving a list of all products.
Preconditions: API is accessible, and there are products in the database.
Request Type: GET
Endpoint: /api/products
Request Parameters: None
Expected Response:
Status Code: 200 OK
Response Body: JSON array containing product objects with fields (e.g., id, name, price, category).
Postconditions: Verify that the number of products returned matches the number in the database.
	 */
	
	/**
	 * 2. Filter Products
Test Case 2: Filter Products by Category

Test Case ID: PM-002
Description: Test filtering products by category.
Preconditions: Products exist in multiple categories.
Request Type: GET
Endpoint: /api/products
Request Parameters: ?category=Electronics
Expected Response:
Status Code: 200 OK
Response Body: JSON array containing only products from the "Electronics" category.
Postconditions: Verify that all returned products belong to the specified category.

Test Case 3: Filter Products by Price Range

Test Case ID: PM-003
Description: Test filtering products by a specified price range.
Preconditions: Products exist with varying prices.
Request Type: GET
Endpoint: /api/products
Request Parameters: ?minPrice=50&maxPrice=200
Expected Response:
Status Code: 200 OK
Response Body: JSON array containing products priced between 50 and 200.
Postconditions: Verify that all returned products fall within the specified price range.
	 */
/**
 * 3. Product Details
Test Case 4: Retrieve Product Details by Valid Product ID

Test Case ID: PM-004
Description: Ensure the product detail API returns correct information for a specific product ID.
Preconditions: Product with ID 123 exists in the database.
Request Type: GET
Endpoint: /api/products/123
Expected Response:
Status Code: 200 OK
Response Body: JSON object containing product details (e.g., id, name, price, description, category).
Postconditions: Validate that the product details match the information in the database for product ID 123.
Test Case 5: Retrieve Product Details by Invalid Product ID

Test Case ID: PM-005
Description: Ensure the API handles requests for a non-existent product ID.
Preconditions: No product with ID 999 exists.
Request Type: GET
Endpoint: /api/products/999
Expected Response:
Status Code: 404 Not Found
Response Body: JSON object containing an error message (e.g., "Product not found").
Postconditions: Validate that the appropriate error message is returned.
 */
	
	// ORDER MANAGEMENT
	
	/**
	 * 
1. Place Order
Test Case 1: Place Order with Valid Cart and Payment Information

Test Case ID: OM-001
Description: Validate that placing an order with valid cart and payment information works correctly.
Preconditions: User is logged in, and there are items in the cart.
Request Type: POST
Endpoint: /api/orders
Request Body:
json
Copy code
{
    "cartId": "abc123",
    "paymentMethod": "credit_card",
    "shippingAddress": {
        "street": "123 Main St",
        "city": "Anytown",
        "state": "CA",
        "zip": "12345"
    }
}
Expected Response:
Status Code: 201 Created
Response Body: JSON object containing order details (e.g., order ID, total amount, items).
Postconditions: Verify that the order is created in the database with the correct details.
Test Case 2: Place Order with Invalid Payment Information

Test Case ID: OM-002
Description: Validate that the API handles invalid payment information gracefully.
Preconditions: User is logged in, and there are items in the cart.
Request Type: POST
Endpoint: /api/orders
Request Body:
json
Copy code
{
    "cartId": "abc123",
    "paymentMethod": "invalid_method",
    "shippingAddress": {
        "street": "123 Main St",
        "city": "Anytown",
        "state": "CA",
        "zip": "12345"
    }
}
Expected Response:
Status Code: 400 Bad Request
Response Body: JSON object containing an error message (e.g., "Invalid payment method").
Postconditions: Ensure that no order is created in the database.
2. Order Confirmation
Test Case 3: Order Confirmation After Successful Order Placement

Test Case ID: OM-003
Description: Check that the order confirmation API returns the correct details after an order is placed.
Preconditions: An order has been placed successfully.
Request Type: GET
Endpoint: /api/orders/{orderId}
Request Parameters: Replace {orderId} with the valid order ID from the previous test case.
Expected Response:
Status Code: 200 OK
Response Body: JSON object containing order confirmation details (e.g., order ID, items, total amount).
Postconditions: Validate that the response matches the order details stored in the database.
Test Case 4: Order Confirmation with Invalid Order ID

Test Case ID: OM-004
Description: Ensure the API handles requests for a non-existent order ID.
Preconditions: No order exists with the specified ID.
Request Type: GET
Endpoint: /api/orders/999
Expected Response:
Status Code: 404 Not Found
Response Body: JSON object containing an error message (e.g., "Order not found").
Postconditions: Verify that the appropriate error message is returned.
3. Order History
Test Case 5: Retrieve Order History for a User

Test Case ID: OM-005
Description: Ensure users can retrieve their order history and that the details are accurate.
Preconditions: User has placed multiple orders.
Request Type: GET
Endpoint: /api/orders/history
Expected Response:
Status Code: 200 OK
Response Body: JSON array containing order objects with details (e.g., order ID, date, total amount).
Postconditions: Verify that the order history matches the orders in the database for the user.
Test Case 6: Retrieve Order History with No Orders

Test Case ID: OM-006
Description: Ensure the API returns an appropriate message when there are no orders in history.
Preconditions: User has not placed any orders.
Request Type: GET
Endpoint: /api/orders/history
Expected Response:
Status Code: 200 OK
Response Body: JSON object containing a message (e.g., "No orders found").
Postconditions: Validate that the response indicates no orders exist for the user.
	 */
	
	// Shopping Cart 
	
	/**
	 * 1. Add to Cart
Test Case 1: Add Product to Cart Successfully

Test Case ID: SC-001
Description: Test adding a product to the cart and verify that it has been added correctly.
Preconditions: User is logged in and product with ID 101 exists.
Request Type: POST
Endpoint: /api/cart/add
Request Body:
json
Copy code
{
    "productId": 101,
    "quantity": 1
}
Expected Response:
Status Code: 200 OK
Response Body: JSON object confirming the product was added (e.g., cart ID, items).
Postconditions: Verify that the cart now contains the product with the correct quantity.
Test Case 2: Add Product to Cart with Invalid Product ID

Test Case ID: SC-002
Description: Validate the API's response when trying to add a product with an invalid ID.
Preconditions: User is logged in.
Request Type: POST
Endpoint: /api/cart/add
Request Body:
json
Copy code
{
    "productId": 999,
    "quantity": 1
}
Expected Response:
Status Code: 404 Not Found
Response Body: JSON object containing an error message (e.g., "Product not found").
Postconditions: Ensure the cart remains unchanged.
2. Remove from Cart
Test Case 3: Remove Item from Cart Successfully

Test Case ID: SC-003
Description: Validate that an item can be removed from the cart successfully.
Preconditions: User is logged in and has items in the cart.
Request Type: DELETE
Endpoint: /api/cart/remove
Request Body:
json
Copy code
{
    "productId": 101
}
Expected Response:
Status Code: 200 OK
Response Body: JSON object confirming the product was removed (e.g., updated cart items).
Postconditions: Verify that the cart no longer contains the removed product.
Test Case 4: Remove Non-Existent Item from Cart

Test Case ID: SC-004
Description: Ensure the API handles attempts to remove an item that is not in the cart.
Preconditions: User is logged in and the cart does not contain product ID 999.
Request Type: DELETE
Endpoint: /api/cart/remove
Request Body:
json
Copy code
{
    "productId": 999
}
Expected Response:
Status Code: 400 Bad Request
Response Body: JSON object containing an error message (e.g., "Product not in cart").
Postconditions: Ensure the cart remains unchanged.
3. Update Cart Item Quantity
Test Case 5: Update Item Quantity in Cart Successfully

Test Case ID: SC-005
Description: Check if updating the quantity of a product in the cart works as expected.
Preconditions: User is logged in and has product ID 101 in the cart.
Request Type: PUT
Endpoint: /api/cart/update
Request Body:
json
Copy code
{
    "productId": 101,
    "quantity": 3
}
Expected Response:
Status Code: 200 OK
Response Body: JSON object confirming the product quantity was updated (e.g., updated cart items).
Postconditions: Verify that the cart reflects the updated quantity for product ID 101.
Test Case 6: Update Item Quantity to Zero

Test Case ID: SC-006
Description: Validate the behavior when updating an item’s quantity to zero (should remove the item).
Preconditions: User is logged in and has product ID 101 in the cart.
Request Type: PUT
Endpoint: /api/cart/update
Request Body:
json
Copy code
{
    "productId": 101,
    "quantity": 0
}
Expected Response:
Status Code: 200 OK
Response Body: JSON object confirming the product was removed from the cart.
Postconditions: Verify that product ID 101 is no longer in the cart.
	 */
	
	//CHECKOUT PROCESS
	/**
	 * 1. Initiate Checkout: Validate the API for starting the checkout process with valid cart details
	 * 
Test Case 1.1: Successful Initiation of Checkout with Valid Cart
Objective: Ensure the checkout process starts successfully with valid cart details.
Precondition: User is logged in and has items in the cart.
Input:
Valid user token
Valid cart details (product IDs, quantities, and prices)
Shipping address
Expected Output:
HTTP Status: 200 OK
Response body contains:
Order ID
Cart summary (items, prices, and taxes)
Shipping options
Successful initiation message

Test Case 1.2: Initiation with Empty Cart
Objective: Validate API response when attempting to checkout with an empty cart.
Precondition: Cart is empty.
Input:
Valid user token
Empty cart
Expected Output:
HTTP Status: 400 Bad Request
Response body contains an appropriate error message (e.g., "Cart is empty.")

Test Case 1.3: Invalid Cart Details
Objective: Verify the response when the cart contains invalid product details.
Precondition: Cart contains invalid product IDs or incorrect quantities.
Input:
Valid user token
Invalid product ID or quantity (e.g., negative quantity)
Expected Output:
HTTP Status: 400 Bad Request
Response body contains an appropriate error message (e.g., "Invalid product in cart.")


2. Apply Discounts: Test the API's handling of discount codes and validate the total amount

Test Case 2.1: Successful Discount Application
Objective: Verify successful application of a valid discount code.
Precondition: User has valid cart details and a valid discount code.
Input:
Valid user token
Valid discount code
Expected Output:
HTTP Status: 200 OK
Response body contains:
Updated total amount
Discount applied
Cart summary
Discount is correctly applied to the total.

Test Case 2.2: Invalid or Expired Discount Code
Objective: Validate the API response when applying an invalid or expired discount code.
Precondition: User has valid cart details but provides an invalid or expired discount code.
Input:
Valid user token
Invalid or expired discount code
Expected Output:
HTTP Status: 400 Bad Request
Response body contains an appropriate error message (e.g., "Invalid or expired discount code.")

Test Case 2.3: Discount Code Exceeding Maximum Usage Limit
Objective: Verify the response when applying a discount code that has exceeded its usage limit.
Precondition: Discount code has reached its maximum usage.
Input:
Valid user token
Discount code with exceeded usage limit
Expected Output:
HTTP Status: 400 Bad Request
Response body contains an appropriate error message (e.g., "Discount code usage limit exceeded.")

3. Payment Processing: Verify the payment API by simulating different payment methods and handling responses

Test Case 3.1: Successful Payment with Credit Card
Objective: Ensure successful payment processing using a valid credit card.
Precondition: User provides valid cart details and valid credit card information.
Input:
Valid user token
Valid payment details (credit card number, expiry date, CVV)
Expected Output:
HTTP Status: 200 OK
Response body contains:
Payment confirmation
Transaction ID
Updated order status (e.g., "Payment completed.")
Payment is processed successfully.

Test Case 3.2: Failed Payment due to Insufficient Funds
Objective: Verify the API's response when the payment fails due to insufficient funds.
Precondition: User provides valid cart details but has insufficient funds in their account.
Input:
Valid user token
Payment method with insufficient funds
Expected Output:
HTTP Status: 402 Payment Required
Response body contains an appropriate error message (e.g., "Payment failed due to insufficient funds.")

Test Case 3.3: Payment with Invalid Payment Details
Objective: Validate the response when the user provides invalid payment details (e.g., incorrect card number).
Precondition: User provides invalid payment information.
Input:
Valid user token
Invalid credit card number or expiration date
Expected Output:
HTTP Status: 400 Bad Request
Response body contains an appropriate error message (e.g., "Invalid payment details.")

Test Case 3.4: Payment Timeout or Gateway Error
Objective: Ensure the API handles payment timeouts or gateway errors gracefully.
Precondition: Simulate a payment timeout or gateway failure.
Input:
Valid user token
Payment details with simulated network or gateway issues
Expected Output:
HTTP Status: 504 Gateway Timeout or 500 Internal Server Error
Response body contains an appropriate error message (e.g., "Payment gateway error.")
	 */

}
