# 🧪 Java Manual Testing (Maven + Selenium)

A simple project for manual form testing using **Java**, **Maven**, and **Selenium WebDriver** with **Firefox** (via **GeckoDriver**).

## 📋 Description
This project opens the [DemoQA Form](https://demoqa.com/automation-practice-form) page and automatically fills out the form fields.

## 🧠 Project Structure

```
src/
└── main/java/org/example/
  ├── Driver.java # Initializes Firefox WebDriver (local / remote)
  ├── pom/FormPom.java # Page Object for form interaction
  └── test/FormTest.java # Test that fills and submits the form
```


## ⚙️ Requirements
- Java 17+
- Maven 3+
- Firefox installed
- GeckoDriver (automatically managed via [WebDriverManager](https://github.com/bonigarcia/webdrivermanager))

## ▶️ How to Run
```bash
# Clone the project
git clone https://github.com/sarkans404/TestForm.git
cd TestForm

# Run the test
mvn test
```

## 🧩 Technologies Used

- Java 17
- Maven
- Selenium 4
- JUnit 5
- WebDriverManager