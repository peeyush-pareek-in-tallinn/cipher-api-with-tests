🔐 Cipher API




A Java Spring Boot API that provides encryption and decryption services using ROT13 and Adcash ciphers, complete with an automated test suite.

Perfect for learning, experimenting, or small-scale encryption tasks.

✨ Features
Encrypt & Decrypt text using:
ROT13 🔀
Adcash 🔁
Handles:
Uppercase and lowercase letters 🅰️🅱️
Non-alphabetic characters (numbers, symbols, spaces) 🔣
Empty strings ⬜
Simple HTTP API with POST requests
Fully tested using JUnit 5 🧪
🏗️ Project Structure
CipherApi/
├─ src/
│  ├─ main/java/
│  │  ├─ CipherApiApplication.java
│  │  ├─ CipherController.java
│  │  ├─ CipherRequest.java
│  │  ├─ CipherService.java
│  │  ├─ AdcashCipherService.java
│  │  └─ ROT13CipherService.java
│  └─ test/java/
│     ├─ CipherApiApplicationTests.java
│     ├─ AdcashCipherServiceTest.java
│     └─ ROT13CipherServiceTest.java
├─ .gitignore
├─ README.md
└─ pom.xml / build.gradle
🚀 Getting Started
Prerequisites
Java 17+
Maven or Gradle
Spring Boot 3.x
Clone the repository
git clone https://github.com/your-username/cipher-api.git
cd cipher-api
Build & Run Tests

Using Maven

mvn clean install
mvn test

Using Gradle

gradle build
gradle test
🔗 API Endpoints
Encrypt

POST /encrypt
Content-Type: application/json

Request Body

{
  "text": "Hello World!",
  "algorithm": "rot13"
}

Response

"Uryyb Jbeyq!"
Decrypt

POST /decrypt
Content-Type: application/json

Request Body

{
  "text": "Uryyb Jbeyq!",
  "algorithm": "rot13"
}

Response

"Hello World!"
📜 Supported Algorithms
Algorithm	Description	Emoji
ROT13	Shift letters 13 positions	🔀
Adcash	Reverse alphabet (A ↔ Z)	🔁
💻 Usage Examples
ROT13CipherService rot13Service = new ROT13CipherService();
String encrypted = rot13Service.encrypt("Hello World!"); // "Uryyb Jbeyq!"
String decrypted = rot13Service.decrypt(encrypted);      // "Hello World!"

AdcashCipherService adcashService = new AdcashCipherService();
String encrypted2 = adcashService.encrypt("Hello World!"); // "Svool Dliow!"
String decrypted2 = adcashService.decrypt(encrypted2);     // "Hello World!"
🧪 Tests
Located in src/test/java/
Fully automated using JUnit 5
Covers:
Encryption & decryption
Empty strings
Non-alphabetic characters
Upper/lowercase letters
🎉 Fun Cipher Easter Eggs
ROT13: "Hello" → "Uryyb" 🔀
Adcash: "Hello" → "Svool" 🔁

💡 Joke:

ROT13 hides your message in plain sight,
Adcash flips the alphabet upside down — because sometimes letters need a little exercise 😎

📄 License

MIT License — free to use, modify, and share.
