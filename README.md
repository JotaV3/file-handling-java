# Java File Handling Exercise

A simple Java project developed to practice **file handling**, **exception handling**, and **object-oriented programming (OOP)**.

## 📚 Concepts Practiced

* File Input/Output (I/O)
* Reading text files
* Writing text files
* BufferedReader
* BufferedWriter
* Try-with-resources
* Exception Handling
* Java Collections (`List`)
* Object-Oriented Programming (OOP)

---

## 📋 About

This application reads a CSV file containing product information, calculates the total value of each product (`price × quantity`), and generates a new file containing the results.

The output file is automatically created inside an **`out`** directory named `summary.txt`.

---

## ▶️ Example

```text
Path file: C:\Users\Joao\Documents\products.csv
```

Input file (`products.csv`):

```text
TV,1000.00,2
Mouse,40.00,5
Keyboard,80.00,3
```

Generated file:

```text
out/summary.csv

TV, 2000.0
Mouse, 200.0
Keyboard, 240.0
```
---

## 🛠️ Technologies

* Java
* IntelliJ IDEA

---

## 🎯 Learning Goals

This project was created to practice:

* Reading files with `BufferedReader`
* Writing files with `BufferedWriter`
* Working with directories and files
* Handling exceptions using `try-with-resources`
* Organizing code using classes and packages
