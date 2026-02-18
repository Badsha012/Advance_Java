# 🍔 FoodItem Inheritance Project (Java OOP)

This project demonstrates basic Object-Oriented Programming (OOP) concepts in Java using inheritance, constructor overloading, and method overriding.

## 📌 Project Description

The project consists of:

- A base class: `FoodItem`
- Two derived classes: `Burger` and `Pizza`
- A `Start` class containing the `main()` method

The program creates one object of `Burger` and one object of `Pizza` using their parameterized constructors and displays their details.

---

## 🏗️ Class Structure

### 🔹 FoodItem (Base Class)
**Attributes:**
- `double price`
- `String name`

**Constructors:**
- Default Constructor
- Parameterized Constructor

**Method:**
- `void showDetails()` → Displays name and price

---

### 🔹 Burger (Derived Class)

**Inherits:** `FoodItem`

**Additional Attribute:**
- `int numberOfPatties`

**Constructors:**
- Default Constructor
- Parameterized Constructor

**Method:**
- Overrides `showDetails()` to display burger details including patties

---

### 🔹 Pizza (Derived Class)

**Inherits:** `FoodItem`

**Additional Attribute:**
- `String size`

**Constructors:**
- Default Constructor
- Parameterized Constructor

**Method:**
- Overrides `showDetails()` to display pizza details including size

---

## 🚀 OOP Concepts Used

- ✔ Inheritance
- ✔ Constructor Overloading
- ✔ Method Overriding
- ✔ Use of `super` keyword
- ✔ Use of `this` keyword
- ✔ Encapsulation (basic)

---

## ▶️ How to Run the Program

1. Compile the Java file:
