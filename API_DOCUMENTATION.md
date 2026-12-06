# REST API DOCUMENTATION

**Project:** Backend Application  
**Technology:** Java 17 | Spring Boot | Spring Data JPA | Spring Security  
**API Version:** v1

---

# 1. GENERAL API DETAILS

## 1.1 Base URL

```text
http://localhost:8080
```

All API endpoints should use the following base URL:

```text
${BASE_URL}/api/v1/
```

## 1.2 API Design Conventions

The project follows REST API conventions.

| HTTP Method | Purpose |
|---|---|
| GET | Retrieve resources |
| POST | Create a new resource |
| PUT | Replace/update an existing resource |
| PATCH | Partially update an existing resource |
| DELETE | Delete a resource |

### General Rules

1. Use appropriate HTTP methods for each operation.
2. Use meaningful and resource-oriented endpoint names.
3. Use lowercase URLs.
4. Use plural resource names where appropriate.
5. Use appropriate HTTP status codes.
6. All request and response bodies use JSON unless specified otherwise.
7. All protected endpoints require authentication and appropriate authorization.

** for every authentic request check response. status == 403 if yes then redirect to login page ,Except for login and signup 
---

# 2. HTTP STATUS CODES

HTTP status codes are returned separately from the response body.

They can be accessed directly without parsing the JSON response.

### JavaScript Example

```javascript
const response = await fetch(url, options);

response.status;      // HTTP status code (200, 201, 400, etc.)
response.statusText;  // HTTP status text (OK, Created, etc.)
response.ok;          // true for 2xx, false for other status codes
```

### Common HTTP Status Codes

| Status Code | Meaning | Usage |
|---|---|---|
| 200 | OK | Successful GET, PUT, PATCH |
| 201 | Created | Successful resource creation |
| 204 | No Content | Successful deletion without response body |
| 400 | Bad Request | Invalid request or validation failure |
| 401 | Unauthorized | Missing or invalid authentication |
| 403 | Forbidden | Insufficient permissions |
| 404 | Not Found | Requested resource does not exist |
| 409 | Conflict | Duplicate or conflicting resource |
| 500 | Internal Server Error | Unexpected server-side failure |

**Important:** 4xx indicates a client/request-related error, whereas 5xx indicates a server-side failure.

---

# 3. STANDARD RESPONSE STRUCTURE

All APIs should follow the common response structures defined below unless a specific endpoint documents an exception.

## 3.1 Success Response

All successful responses containing content should follow this structure:

```json
{
    "message": "OPERATION_SUCCESS",
    "data": {}
}
```

### Field Description

| Field | Type | Description |
|---|---|---|
| message | String | Indicates the result of the operation |
| data | Generic (T) | Contains the actual response data |

The `data` field can contain:

- A single object.
- A list of objects.
- A paginated response.
- Another required response structure.

### Example: Single Object

```json
{
    "message": "FETCH_SUCCESS",
    "data": {
        "id": 1223,
        "name": "Rohtak",
        "state": "Haryana"
    }
}
```

### Example: List of Objects

```json
{
    "message": "FETCH_SUCCESS",
    "data": [
        {
            "id": 1223,
            "name": "Rohtak",
            "state": "Haryana"
        },
        {
            "id": 1224,
            "name": "Panipat",
            "state": "Haryana"
        }
    ]
}
```

### Success Message Naming Convention

Use consistent operation-based messages:

| Operation | Message |
|---|---|
| Create | CREATE_SUCCESS |
| Update | UPDATE_SUCCESS |
| Delete | DELETE_SUCCESS (only when returning content) |
| Fetch single | FETCH_SUCCESS |
| Fetch all | FETCH_SUCCESS |

---

## 3.2 Error Response

All unsuccessful API responses should follow this common structure:

```json
{
    "error_message": "Please check your input.",
    "error": "City name cannot be empty.",
    "error_code": "INVALID_INPUT"
}
```

### Field Description

| Field | Type | Description |
|---|---|---|
| error_message | String | General user-friendly message for UI notifications |
| error | String | Specific explanation of what went wrong |
| error_code | String | Programmer-defined, machine-readable identifier (optional) |

### Example Error Scenarios

**Validation Error — 400**

```json
{
    "error_message": "Please check your input.",
    "error": "Age must be greater than or equal to 18.",
    "error_code": "INVALID_AGE"
}
```

**Authentication Error — 401**

```json
{
    "error_message": "Authentication failed.",
    "error": "Invalid email or password.",
    "error_code": "INVALID_CREDENTIALS"
}
```

**Resource Not Found — 404**

```json
{
    "error_message": "Requested resource was not found.",
    "error": "City with ID 1223 does not exist.",
    "error_code": "CITY_NOT_FOUND"
}
```

**Internal Server Error — 500**

```json
{
    "error_message": "Something went wrong. Please try again later.",
    "error": "An unexpected internal error occurred.",
    "error_code": "INTERNAL_SERVER_ERROR"
}
```

### Error Handling Rules

1. `error_message` should be understandable to ordinary users.
2. `error` should explain the actual reason for failure.
3. `error_code` should be consistent and unique for each error type.
4. Do not expose database exceptions, SQL queries, stack traces, or sensitive internal information.
5. Error responses must use the appropriate HTTP status code.

---

## 3.3 SPECIAL RESPONSE CASE: 204 NO CONTENT

Some APIs, particularly DELETE operations, may return:

**HTTP Status:** `204 NO CONTENT`

In this case:

- No response body should be returned.
- Do not return the generic success response object.
- Do not return an empty JSON object.
- The frontend should not attempt to parse a JSON response body.

Example Spring Boot implementation:

```
return ResponseEntity.noContent().build();
```

This is an intentional exception to the standard success-response structure.

---

# 4. REQUEST CONVENTIONS

## 4.1 Request Body

Used when sending data to the backend, generally with POST, PUT or PATCH.

Example:

```http
POST /api/v1/city
```

```json
{
    "name": "Rohtak",
    "state": "Haryana"
}
```

## 4.2 Path Variables

Used to identify a specific resource through its URL.

Example:

```http
GET /api/v1/city/1223
```

Path Variable:

| Parameter | Description |
|---|---|
| cityId | Unique ID of the city |

## 4.3 Query Parameters

Used for filtering, searching, sorting and pagination.

Example:

```http
GET /api/v1/city?state=Haryana&page=0&size=10
```

Query Parameters:

| Parameter | Description |
|---|---|
| state | Filter cities by state |
| page | Page number (zero-based) |
| size | Number of records per page |

Query parameters are optional unless explicitly marked as required.

## 4.4 Authentication Headers

Protected endpoints require an authentication token.

Example:

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

Public endpoints do not require an authentication token.

---

# 5. AUTHORIZATION CONVENTIONS

Each endpoint must clearly specify its authentication and authorization requirements.

| Authorization | Meaning |
|---|---|
| PUBLIC | Accessible without authentication |
| AUTHENTICATED | Any authenticated user |
| ADMIN | Only ADMIN role |
| SUPER_ADMIN | Only SUPER_ADMIN role |


If multiple roles are allowed, document all permitted roles.

Example:

```text
AUTH_ROLE: ADMIN, SUPER_ADMIN
```

**Note:** Authorization requirements are enforced by the backend through Spring Security. Documenting a role does not itself enforce access control.

---

# 6. API DOCUMENTATION TEMPLATE

Use this template when adding new APIs to the project.

## [MODULE NAME] APIs

### [OPERATION NAME]

**Endpoint Details**

- **URL:** `${BASE_URL}/api/v1/{resource}`
- **Method:** GET / POST / PUT / PATCH / DELETE
- **AUTH_ROLE:** PUBLIC / AUTHENTICATED / ADMIN / SUPER_ADMIN

**Path Variables:** (If applicable)

| Parameter | Type | Required | Description |
|---|---|---|---|
| resourceId | Long | Yes | Unique resource identifier |

**Query Parameters:** (If applicable)

| Parameter | Type | Required | Description |
|---|---|---|---|
| page | Integer | No | Page number |
| size | Integer | No | Page size |

**Request Body:** (If applicable)

```json
{
    "field1": "value1",
    "field2": "value2"
}
```

**Success Response:**

- **HTTP Status:** 200 OK / 201 CREATED / Other applicable status

```json
{
    "message": "OPERATION_SUCCESS",
    "data": {
        "id": 1
    }
}
```

**Error Response:**

- **HTTP Status:** Applicable 4xx / 5xx status

Uses the common error response structure defined in Section 3.2.

**Special Notes:** (If applicable)

Document any exceptions to the standard request, response, authentication or authorization conventions here.

---

# 7. CITY APIs

This section demonstrates the standard API conventions used by the project.

## 7.1 CREATE CITY

**Endpoint Details**

- **URL:** `${BASE_URL}/api/v1/city`
- **Method:** POST
- **AUTH_ROLE:** SUPER_ADMIN

**Request Body:**

```json
{
    "name": "Rohtak",
    "state": "Haryana"
}
```

**Success Response:**

- **HTTP Status:** 201 CREATED

```json
{
    "message": "CREATE_SUCCESS",
    "data": {
        "id": 1223,
        "name": "Rohtak",
        "state": "Haryana"
    }
}
```

**Error Response:**

Uses the common error response structure.

---

## 7.2 UPDATE CITY

**Endpoint Details**

- **URL:** `${BASE_URL}/api/v1/city/{cityId}`
- **Method:** PUT
- **AUTH_ROLE:** SUPER_ADMIN

**Path Variable:**

- `cityId`: ID of the city to be updated.

**Request Body:**

```json
{
    "name": "Rohtak",
    "state": "Haryana"
}
```

**Success Response:**

- **HTTP Status:** 200 OK

```json
{
    "message": "UPDATE_SUCCESS",
    "data": {
        "id": 1223,
        "name": "Rohtak",
        "state": "Haryana"
    }
}
```

**Error Response:**

Uses the common error response structure.

---

## 7.3 DELETE CITY

**Endpoint Details**

- **URL:** `${BASE_URL}/api/v1/city/{cityId}`
- **Method:** DELETE
- **AUTH_ROLE:** SUPER_ADMIN

**Path Variable:**

- `cityId`: ID of the city to be deleted.

**Success Response:**

- **HTTP Status:** 204 NO CONTENT
- **Response Body:** None.

**Error Response:**

Uses the common error response structure.

---

## 7.4 GET CITY BY ID

**Endpoint Details**

- **URL:** `${BASE_URL}/api/v1/city/{cityId}`
- **Method:** GET
- **AUTH_ROLE:** PUBLIC

**Path Variable:**

- `cityId`: ID of the city to retrieve.

**Success Response:**

- **HTTP Status:** 200 OK

```json
{
    "message": "FETCH_SUCCESS",
    "data": {
        "id": 1223,
        "name": "Rohtak",
        "state": "Haryana"
    }
}
```

**Error Response:**

Uses the common error response structure.

---

## 7.5 GET ALL CITIES

**Endpoint Details**

- **URL:** `${BASE_URL}/api/v1/city`
- **Method:** GET
- **AUTH_ROLE:** PUBLIC

**Success Response:**

- **HTTP Status:** 200 OK

```json
{
    "message": "FETCH_SUCCESS",
    "data": [
        {
            "id": 1223,
            "name": "Rohtak",
            "state": "Haryana"
        },
        {
            "id": 1224,
            "name": "Panipat",
            "state": "Haryana"
        }
    ]
}
```

**Error Response:**

Uses the common error response structure.

---

# 8. FRONTEND RESPONSE HANDLING

The frontend should handle success and error responses based on the HTTP status code.

### JavaScript Example

```javascript
const response = await fetch(url, options);

if (response.status === 204) {
    // Successful operation with no response body
    console.log("Operation completed successfully.");
    return;
}

const result = await response.json();

if (response.ok) {
    // Handle success
    console.log(result.message);
    console.log(result.data);
} else {
    // Handle error
    console.log(result.error_message);
    console.log(result.error);
    console.log(result.error_code);
}
```

### Frontend Responsibilities

On successful responses, the frontend decides what action to perform.

Examples:

- Display success notification.
- Update the UI with returned data.
- Clear submitted forms.
- Refresh resource lists.
- Navigate to another page.

On unsuccessful responses:

- Display an appropriate error notification.
- Show validation messages when required.
- Handle authentication or authorization failures.
- Allow users to correct their input and retry when appropriate.

The backend is responsible for processing requests and returning the appropriate response. The frontend is responsible for deciding how to present the result.

---

# 9. GENERAL DEVELOPMENT GUIDELINES

1. Follow the standard success-response structure across all APIs.
2. Follow the standard error-response structure across all APIs.
3. Use appropriate HTTP status codes.
4. Do not duplicate HTTP status codes unnecessarily inside the response body.
5. Use the generic `data` field to support different response types.
6. Use `204 NO CONTENT` when a successful operation intentionally returns no content.
7. Keep API endpoint names meaningful and consistent.
8. Document all required request parameters and authorization roles.
9. Document any endpoint-specific exception separately.
10. Never expose sensitive internal implementation details in API responses.
11. Keep this documentation updated whenever an endpoint or response contract changes.

---

# 10. STANDARDIZATION POLICY

The conventions defined in this document are the default standards for all project APIs.

Any API that requires a different request structure, response structure, HTTP status code or authorization rule must explicitly document that exception in its respective endpoint section.

**Primary Objective:** Maintain consistency, readability, reusability and predictable API behavior across all project modules.

