# Online Shopping Selenium Project

A beginner-friendly Selenium WebDriver + TestNG + Maven automation project testing core user flows on [SauceDemo](https://www.saucedemo.com/).

## Tech Stack
- **Java** 17+
- **Selenium WebDriver** 4 (`4.39.0`)
- **TestNG** 7 (`7.11.0`)
- **Maven**
- **Chrome Browser**

## Project Structure
```text
Online-Shopping-Selenium-Project
├── .gitignore
├── README.md
├── pom.xml
└── src
    └── test
        ├── java
        │   └── com
        │       └── shopping
        │           └── beginner
        │               └── ShoppingTest.java
        └── resources
            └── testng.xml
```

## Automated Test Cases
1. **Verify Home Page Title** – Opens SauceDemo and checks that the title is `"Swag Labs"`.
2. **Verify Login Elements** – Checks that the username field, password field, and login button are displayed.
3. **Login to Website** – Logs in using demo credentials (`standard_user` / `secret_sauce`) and verifies navigation to the inventory page.
4. **Add Product to Cart** – Adds the Sauce Labs Backpack to the cart, opens the cart, and verifies the item is present.

## How to Run
1. Clone or download this repository.
2. Open the project in **Eclipse** or **IntelliJ IDEA** as a Maven project.
3. Update/reload Maven dependencies (`Right-click project → Maven → Update Project`).
4. Run `ShoppingTest.java` as a **TestNG Test** (or run `src/test/resources/testng.xml` as a **TestNG Suite**).
