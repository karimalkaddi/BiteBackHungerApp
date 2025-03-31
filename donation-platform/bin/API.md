# Donation Platform API Documentation

## Base URL

```
http://localhost:8080
```

## Endpoints

### 1. Campaign Management

**Base Path**: `/api/campaigns`

#### List All Campaigns

- **Method**: GET
- **Endpoint**: `/api/campaigns`
- **Description**: Retrieves all available donation campaigns
- **Response**:
  - Success (200 OK):
    ```json
    [
      {
        "id": "long",
        "name": "string",
        "description": "string",
        "targetAmount": "decimal",
        "startDate": "datetime",
        "endDate": "datetime",
        "status": "string",
        "donations": [
          {
            "id": "long",
            "amount": "decimal",
            "paymentStatus": "string",
            "paymentMethod": "string",
            "createdAt": "datetime"
          }
        ]
      }
    ]
    ```
  - Error (500 Internal Server Error):
    ```json
    {
      "error": "Error message"
    }
    ```

#### Create Campaign

- **Method**: POST
- **Endpoint**: `/api/campaigns`
- **Description**: Creates a new donation campaign
- **Request Body**:

```json
{
  "name": "string",
  "description": "string",
  "targetAmount": "decimal",
  "startDate": "datetime",
  "endDate": "datetime",
  "status": "string"
}
```

- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "name": "string",
      "description": "string",
      "targetAmount": "decimal",
      "startDate": "datetime",
      "endDate": "datetime",
      "status": "string",
      "donations": []
    }
    ```
  - Error (400 Bad Request):
    ```json
    {
      "error": "Error message"
    }
    ```

### 2. Donor Management

**Base Path**: `/api/users`

#### Register Donor

- **Method**: POST
- **Endpoint**: `/api/users`
- **Description**: Registers a new donor
- **Request Body**:

```json
{
  "title": "string",
  "firstName": "string",
  "lastName": "string",
  "email": "string",
  "phone": "string",
  "postcode": "string"
}
```

- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "title": "string",
      "firstName": "string",
      "lastName": "string",
      "email": "string",
      "phone": "string",
      "postcode": "string",
      "createdAt": "datetime",
      "donations": []
    }
    ```
  - Error (400 Bad Request):
    ```json
    {
      "error": "Error message"
    }
    ```

#### Get Donor by ID

- **Method**: GET
- **Endpoint**: `/api/users/{id}`
- **Description**: Retrieves donor information by ID
- **Path Parameters**:
  - `id` (long): The donor's ID
- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "title": "string",
      "firstName": "string",
      "lastName": "string",
      "email": "string",
      "phone": "string",
      "postcode": "string",
      "createdAt": "datetime",
      "donations": [
        {
          "id": "long",
          "amount": "decimal",
          "paymentStatus": "string",
          "paymentMethod": "string",
          "createdAt": "datetime"
        }
      ]
    }
    ```
  - Error (404 Not Found):
    ```json
    {
      "error": "Donor not found"
    }
    ```
  - Error (500 Internal Server Error):
    ```json
    {
      "error": "Error message"
    }
    ```

### 3. Donation Management

**Base Path**: `/api/donations`

#### Create Donation

- **Method**: POST
- **Endpoint**: `/api/donations`
- **Description**: Creates a new donation
- **Request Body**:

```json
{
  "donor": {
    "id": "long"
  },
  "amount": "decimal",
  "paymentStatus": "string",
  "paymentMethod": "string",
  "campaign": {
    "id": "long"
  }
}
```

- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "amount": "decimal",
      "paymentStatus": "string",
      "paymentMethod": "string",
      "createdAt": "datetime"
    }
    ```
  - Error (400 Bad Request):
    ```json
    {
      "error": "Error message"
    }
    ```

#### Get Donation by ID

- **Method**: GET
- **Endpoint**: `/api/donations/{id}`
- **Description**: Retrieves a specific donation by ID
- **Path Parameters**:
  - `id` (long): The donation's ID
- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "amount": "decimal",
      "paymentStatus": "string",
      "paymentMethod": "string",
      "createdAt": "datetime"
    }
    ```
  - Error (404 Not Found):
    ```json
    {
      "error": "Donation not found with id: {id}"
    }
    ```

#### Update Donation

- **Method**: PUT
- **Endpoint**: `/api/donations/{id}`
- **Description**: Updates an existing donation
- **Path Parameters**:
  - `id` (long): The donation's ID
- **Request Body**:

```json
{
  "donor": {
    "id": "long"
  },
  "amount": "decimal",
  "paymentStatus": "string",
  "paymentMethod": "string",
  "campaign": {
    "id": "long"
  }
}
```

- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "amount": "decimal",
      "paymentStatus": "string",
      "paymentMethod": "string",
      "createdAt": "datetime"
    }
    ```
  - Error (404 Not Found):
    ```json
    {
      "error": "Donation not found with id: {id}"
    }
    ```

#### List All Donations

- **Method**: GET
- **Endpoint**: `/api/donations`
- **Description**: Retrieves all donations
- **Response**:
  - Success (200 OK):
    ```json
    [
      {
        "id": "long",
        "amount": "decimal",
        "paymentStatus": "string",
        "paymentMethod": "string",
        "createdAt": "datetime"
      }
    ]
    ```
  - Error (500 Internal Server Error):
    ```json
    {
      "error": "Error message"
    }
    ```

### 4. Payment Processing

**Base Path**: `/api/payments`

#### Process Payment

- **Method**: POST
- **Endpoint**: `/api/payments`
- **Description**: Processes a payment for a donation
- **Request Body**:

```json
{
  "donation": {
    "id": "long"
  },
  "transactionId": "string",
  "paymentMethod": "string",
  "status": "string",
  "amount": "decimal"
}
```

- **Response**:
  - Success (200 OK):
    ```json
    {
      "id": "long",
      "transactionId": "string",
      "paymentMethod": "string",
      "status": "string",
      "amount": "decimal",
      "createdAt": "datetime"
    }
    ```
  - Error (400 Bad Request):
    ```json
    {
      "error": "Error message"
    }
    ```

## Error Handling

All endpoints follow a consistent error handling pattern:

1. **400 Bad Request**

   - Returned when the request is invalid
   - Includes specific error message

2. **404 Not Found**

   - Returned when requested resource doesn't exist
   - Includes "not found" message

3. **500 Internal Server Error**
   - Returned for unexpected server errors
   - Includes error message

Error Response Format:

```json
{
  "error": "Descriptive error message"
}
```

## Data Types

- `long`: Integer number
- `decimal`: Decimal number (BigDecimal)
- `string`: Text string
- `datetime`: ISO 8601 formatted date-time string (e.g., "2024-03-30T18:15:21.918653")

## CORS Configuration

The API allows cross-origin requests from:

- Origin: `http://localhost:5173`
- Methods: GET, POST, PUT, DELETE, OPTIONS
- Headers: All headers allowed
- Credentials: Allowed

## Authentication

Currently, the API endpoints are not protected with authentication. It's recommended to implement authentication for production use.

## Data Models

### Campaign

```json
{
  "id": "long",
  "name": "string",
  "description": "string",
  "targetAmount": "decimal",
  "startDate": "datetime",
  "endDate": "datetime",
  "status": "string",
  "donations": ["array of donations"]
}
```

### Donor

```json
{
  "id": "long",
  "title": "string",
  "firstName": "string",
  "lastName": "string",
  "email": "string",
  "phone": "string",
  "postcode": "string",
  "createdAt": "datetime",
  "donations": ["array of donations"]
}
```

### Donation

```json
{
  "id": "long",
  "donor": "donor object",
  "amount": "decimal",
  "paymentStatus": "string",
  "paymentMethod": "string",
  "campaign": "campaign object",
  "createdAt": "datetime"
}
```

### Payment

```json
{
  "id": "long",
  "donation": "donation object",
  "transactionId": "string",
  "paymentMethod": "string",
  "status": "string",
  "amount": "decimal",
  "createdAt": "datetime"
}
```
