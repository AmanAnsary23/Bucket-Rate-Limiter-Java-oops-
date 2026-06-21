# Token Bucket Rate Limiter (Java OOP)

A Java implementation of the Token Bucket Rate Limiter algorithm featuring Free and Premium user tiers, automatic token refill, max-cap enforcement, and user-specific bucket management using HashMap.

---

## 📌 Overview

This project demonstrates the implementation of the Token Bucket Rate Limiter algorithm using Core Java and Object-Oriented Programming principles.

The rate limiter controls how many requests a user can make within a given time period.

### User Plans

| User Type | Max Tokens | Time Window |
| --------- | ---------- | ----------- |
| FREE      | 6          | 24 Hours    |
| PREMIUM   | 10         | 24 Hours    |

Tokens are replenished gradually over time instead of resetting all at once.

---

## 🚀 Features

* Token Bucket Algorithm
* Object-Oriented Design
* Dynamic Token Refill
* Maximum Bucket Capacity Enforcement
* User-Specific Buckets
* Free and Premium User Support
* Automatic Request Allow/Reject Logic
* HashMap-Based Bucket Management
* Extensible Design for Spring Boot and Redis

---

## 🏗️ Project Structure

```text
src/
│
├── UserType.java
├── TokenBucket.java
├── RateLimiterService.java
└── Main.java
```

---

## 📊 Data Flow

```text
Client Request
      │
      ▼
RateLimiterService
      │
      ▼
Get User Bucket
      │
      ▼
Bucket Exists?
   ┌───────┴───────┐
   │               │
  No              Yes
   │               │
   ▼               │
Create New Bucket  │
   │               │
   └───────┬───────┘
           ▼
      refill()
           │
           ▼
     tryConsume()
           │
           ▼
   Token Available?
      ┌────┴────┐
      │         │
     Yes       No
      │         │
      ▼         ▼
   200 OK     429 Too Many Requests
```

---

## 🧩 Class Diagram

```text
+------------------+
| UserType         |
+------------------+
| FREE(6)          |
| PREMIUM(10)      |
+------------------+
| getMaxTokens()   |
+------------------+


+----------------------------------+
| TokenBucket                      |
+----------------------------------+
| - maxTokens : int                |
| - currentTokens : double         |
| - refillRate : double            |
| - lastRefillTime : long          |
+----------------------------------+
| + refill() : void                |
| + tryConsume() : boolean         |
| + toString() : String            |
+----------------------------------+


+----------------------------------+
| RateLimiterService               |
+----------------------------------+
| - buckets : Map<String,          |
|             TokenBucket>         |
+----------------------------------+
| + isAllowed() : boolean          |
+----------------------------------+
```

---

## ⚙️ How It Works

<img width="1536" height="1024" alt="ChatGPT Image Jun 21, 2026, 11_39_19 PM" src="https://github.com/user-attachments/assets/7647e41a-e22a-41bd-b9f2-047983681158" />


### 1. User Sends Request

```java
rateLimiter.isAllowed("aman", UserType.FREE);
```

---

### 2. Check User Bucket

The service searches for the user's bucket inside the HashMap.

```java
buckets.get(userId);
```

---

### 3. Create Bucket If Missing

If the user does not have a bucket yet:

```java
new TokenBucket(userType);
```

A new bucket is created and stored.

---

### 4. Refill Tokens

Before consuming a token, the bucket calculates how much time has passed since the last refill.

```java
tokensToAdd = elapsedSeconds * refillRate;
```

---

### 5. Apply Maximum Capacity

```java
currentTokens =
Math.min(maxTokens,
         currentTokens + tokensToAdd);
```

This ensures the bucket never exceeds its capacity.

---

### 6. Consume Token

```java
if(currentTokens >= 1)
```

One token is consumed.

```java
currentTokens--;
```

Request is allowed.

---

### 7. Reject Request

If no tokens remain:

```java
return false;
```

The request is blocked.

---

## 🧪 Example

### Initial State

```text
Free User Bucket

Tokens = 6
```

### Requests

```text
Request 1 -> Allowed
Request 2 -> Allowed
Request 3 -> Allowed
Request 4 -> Allowed
Request 5 -> Allowed
Request 6 -> Allowed
Request 7 -> Rejected
```

---

## 🔄 Token Refill Example

FREE User:

```text
6 Tokens / 24 Hours
```

Refill Rate:

```text
6 / 86400 seconds
```

If the user waits 4 hours:

```text
1 Token Refilled
```

If the user waits 24 hours:

```text
Bucket Returns To Full Capacity
```

The bucket never exceeds its maximum capacity.

---

## 💡 OOP Concepts Used

* Encapsulation
* Abstraction
* Composition
* Enum Usage
* Object Lifecycle Management
* Service Layer Pattern

---

## 🔮 Future Improvements

### Version 2

* Thread-Safe Implementation
* Concurrent Request Handling
* Synchronization

### Version 3

* Spring Boot REST API
* Request Interceptor
* Global Rate Limiting

### Version 4

* Redis Integration
* Persistent Buckets
* Distributed Rate Limiting

### Version 5

* Cloud Deployment
* API Gateway Integration
* Production Ready Architecture

---

## 🛠️ Technologies Used

* Java
* OOP
* HashMap
* Token Bucket Algorithm

---

## 📄 License

This project is created for educational and learning purposes.

---

## 👨‍💻 Author

Aman Ansary

GitHub:
https://github.com/AmanAnsary23
