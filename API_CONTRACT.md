// 1
Endpoint: /api/v1/products
Method: POST
Purpose: Create a Product

Request:
Headers:
Content-type : application/json
Accept : application/json

Parameters:
path Parameters: None
Query Parameters: None

Body:{
"sku" : "COF-001",
"name" : "Coffee Beans",
"unitPrice" : 14.99,
"reorderLevel" : 10
}

Successful Response:
Status: 201 created

Headers:
Location: /api/v1/products/42

Body:{
"id" : 42 ,
"sku" : "COF-001",
"name" : "Coffee Beans",
"unitPrice" : 14.99,
"reorderLevel" : 10 }

Possible Errors:
Status: 400 Bad Request
Reason: Missing required Field or Invalid Input

Status : 409 Conflict
Reason : SKU already exists.

// 2
Endpoint: /api/v1/products/{id}
Method: GET
Purpose: Return product with the specified id.

Request:
Headers:
Accept : application/json

Parameters:
path Parameters: id = 42
Query Parameters: None

Body:{
}

Successful Response:
Status: 200 OK

Headers:
None

Body:{
"id" : 42 ,
"sku" : "COF-001",
"name" : "Coffee Beans",
"unitPrice" : 14.99,
"reorderLevel" : 10 }

Possible Errors:
Status: 400 Bad Request
Reason: Invalid ID format

Status : 404 Not found
Reason : Product ID doesn't exist.

//3
Endpoint: /api/v1/products
Method: GET
Purpose: Retrieve Product Collection

Request:

Headers:
Accept : application/json

Parameters:
path Parameters: None
Query Parameters:

page:
Default: 0
Description: Requested page number.

size:
Default: 20
Maximum: 100
Description: Number of products per page.

sort:
Default: name,asc
Description: Sort field and direction.

search:
Default: None
Description: Optional search by SKU or product name.
Body:None

Successful Response A:
Status: 200 OK

Headers:
Content-Type: application/json

Body:
{
"content": [{
"id" : 42 ,
"sku" : "COF-001",
"name" : "Coffee Beans",
"unitPrice" : 14.99,
"reorderLevel" : 10 } ,

{
"id" : 43 ,
"sku" : "COF-002",
"name" : "Coffee powder",
"unitPrice" : 13.99,
"reorderLevel" : 10

}
],
"page": 0,
"size":20,
"totalElements" :2,
"totalPages" : 1
}

Successful Response B:
Status: 200 OK
Headers:
Content-Type:application/json
Body:
{
"content": [],
"page": 0,
"size": 20,
"totalElements": 0,
"totalPages": 0
}

Possible Errors:
Status : 400 Bad Request
Reason : 	Invalid page, size or sort parameter.

//4

Endpoint: /api/v1/products/{id}
Method: PUT
Purpose: Update a Product

Request:
Headers:
Content-type : application/json
Accept : application/json

Parameters:
path Parameters: id = 42
Query Parameters: None

Body:{
"sku" : "COF-001",
"name" : "Coffee Beans",
"unitPrice" : 14.99,
"reorderLevel" : 10
}

Successful Response:
Status: 200 OK

Headers:
Content-type : application/json

Body:{
"id" : 42 ,
"sku" : "COF-001",
"name" : "Coffee Beans",
"unitPrice" : 14.99,
"reorderLevel" : 10 }

Possible Errors:
Status: 400 Bad Request
Reason: Invalid Input

Status : 404 Not found
Reason: product not found

Status 409 Conflict
Reason: Sku being updated already exists

//5

Endpoint: /api/v1/products/{id}/deactivation
Method: PATCH
Purpose: Partial Update a Product as specified

Request:
Headers:None required

Parameters:
path Parameters: id = 42
Query Parameters: None

Body: None

Successful Response:
Status: 204 No Content

Headers:
Body:None

Possible Errors:
Status: 400 Bad Request
Reason: Invalid product Idformat

Status : 404 Not found
Reason: product id not found

//6

Endpoint: /api/v1/products/{id}/stock-movements
Method: POST
Purpose: Create a Product's Stock Movement

Receipt Request: (Increase Inventory)

Headers:
Content-type : application/json
Accept: application/json

Parameters:
path Parameters: id = 42
Query Parameters: None

Body:{
"type" : "RECEIPT",
"quantity" : 10,
"reason" : "Supplier Deilvery"
}

Issue Request: (Decrease Inventory)

Header:
Content-type : application/json
Accept : application/json

Body:{
"type" : "ISSUE",
"quantity" : 10
"reason" : "Customer Purchase"
}

Successful Response:
Status: 201 created

Headers:
Location: /api/v1/products/42/stock-movements/9001
Content-type: application/json

Body:
{
"id": 9001,
"productId": 42,
"type": "RECEIPT",
"quantity": 10,
"reason": "Supplier delivery",
"resultingQuantityOnHand": 30
}

Possible Errors:
Status: 400 Bad Request
Reason: Quantity is zero or negative

Status : 400 Bad Request
Reason : Missing movement type or reason

Status : 404 Not Found
Reason : Product 42 doesn't exist

Status : 409 Conflict
Reason : Attempting to issue more inventory than available

Status : 409 Bad Request
Reason : Product is inactive


// 7

Endpoint: /api/v1/products/{id}/stock-movements
Method: GET
Purpose: Retrieve a Product's Stock Movement

Request:

Headers:
Accept : application/json

Parameters:
path Parameters: id = 42
Query Parameters:

page:
Default: 0
Description: Requested page number.

size:
Default: 20
Maximum: 100
Description: Number of products per page.

sort:
Default: createdAt,desc
Description: Sort field and direction.

type:
Default: None
Description: Optional search by type.

quantity:
Default: None
Description: Optional search by quantity.


Request Body:None

Successful Response A:
Status: 200 OK

Headers:
Content-Type: application/json

Body:

{
  "content": [
    {
      "id": 9001,
      "productId": 42,
      "type": "RECEIPT",
      "quantity": 10,
      "reason": "Supplier delivery",
      "createdAt": "2026-12-15T10:00:00"
    },
    {
      "id": 9002,
      "productId": 42,
      "type": "ISSUE",
      "quantity": 5,
      "reason": "Customer purchase",
      "createdAt": "2026-12-15T11:30:00"
    }
  ],
  "page": 0,
  "size": 20,
  "totalElements": 2,
  "totalPages": 1
}

Successful Response B:
Status: 200 OK
Headers:
Content-Type:application/json
Body:
{
"content": [],
"page": 0,
"size": 20,
"totalElements": 0,
"totalPages": 0
}

Possible Errors:
Status : 400 Bad Request
Reason : Invalid page, size or sort parameter.

Status : 404 Not Found
Reason : Product 42 doesn't exist

