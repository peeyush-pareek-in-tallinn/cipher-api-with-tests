# 🔐 Cipher API with Tests

A simple and extensible REST API built with Spring Boot that provides text encryption and decryption using multiple cipher algorithms.

This project demonstrates clean architecture, polymorphism, and strong unit testing practices.

---

## 🚀 Features

* 🔑 Encrypt and decrypt text via REST endpoints
* 🔄 Supports multiple cipher algorithms:

  * Adcash Cipher (Atbash-style substitution)
  * ROT13 Cipher
  * Can be easily expanded with [New Algorithms](#-adding-a-new-cipher)
* 🧪 Comprehensive unit tests for each cipher
* 🧩 Extensible design for adding new algorithms easily
* ⚡ Case-sensitive transformations with preservation of non-alphabetic characters

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* JUnit 5 (Testing)
* Maven (Build tool)

---

## 📁 Project Structure

```
cipher-api-with-tests/
│
├── controller/          # REST controllers
├── service/             # Cipher implementations
│   ├── CipherService.java
│   ├── AdcashCipherService.java
│   └── ROT13CipherService.java
│
├── model/               # Request/response models
├── tests/               # Unit tests
│
└── pom.xml              # Maven dependencies
```

---

## ⚙️ Installation & Setup

### 1. Clone the repository

```bash
git clone https://github.com/peeyush-pareek-in-tallinn/cipher-api-with-tests.git
cd cipher-api-with-tests
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the application

```bash
mvn spring-boot:run
```

---

## 📡 API Endpoints

### 🔐 Encrypt Text

```http
POST /encrypt
```

### 🔓 Decrypt Text

```http
POST /decrypt
```

### 📥 Request Body

```json
{
  "algorithm": "rot13",
  "text": "Hello World!"
}
```

### 📤 Example Response

```json
Uryyb Jbeyq!
```

---

## 🧠 Supported Algorithms

### 1. Adcash Cipher

* Symmetric substitution cipher (A ↔ Z, B ↔ Y, etc.)
* Same function used for encryption and decryption

Example:

```
Hello → Svool
```

---

### 2. ROT13 Cipher

* Rotates each letter by 13 positions
* Applying twice returns original text

Example:

```
Hello → Uryyb
```

---

## 🧪 Running Tests

Run all unit tests:

```bash
mvn test
```

### ✔️ Test Coverage Includes:

* Encryption ↔ Decryption consistency
* Empty string handling
* Non-alphabetic character preservation
* Case sensitivity handling

---

## 🧩 Design Overview

* Uses **Strategy Pattern** via `CipherService` interface
* Algorithms are injected and selected dynamically using a map:

  ```java
  Map<String, CipherService>
  ```
* Easy to extend by adding new implementations

---

## ➕ Adding a New Cipher

1. Implement `CipherService`
2. Add it to the controller map:

   ```java
   cipherServiceMap = Map.of(
       "adcash", adcash,
       "rot13", rot13,
       "newcipher", newCipher
   );
   ```

---

## ⚠️ Error Handling

* Throws exception when unsupported algorithm is requested:

  ```
  Requested algorithm not supported!
  ```

---

## 📌 Future Improvements

* Add global exception handling (Spring `@ControllerAdvice`)
* Input validation
* Swagger/OpenAPI documentation
* Docker support
* Integration tests

---

## 👨‍💻 Author

**Peeyush Pareek**
Aspiring Backend Java Developer


---
