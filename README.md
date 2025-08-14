# 📚 Library Management System (Java OOP)

A simple **Library Management System** implemented in **Java** using **Object-Oriented Programming** principles.  
This mini-project manages books and users, allowing you to **issue** and **return** books.

---

## 🛠 Tools Used
- **Java** (JDK 8+)
- **VS Code** or any Java IDE
- **Terminal / Command Prompt**

---

## 📂 Project Structure
```
LibraryManagement/
 ├── Book.java
 ├── User.java
 ├── Library.java
 ├── Main.java
 └── README.md
```

---

## 🚀 Features
- Add books to the library
- Add users
- Show all books with availability status
- Issue a book to a user
- Return a book

---

## 📥 Setup & Run

1. **Clone the project** or copy files into a folder:
   ```bash
   git clone https://github.com/yourusername/LibraryManagement.git
   cd LibraryManagement
   ```

2. **Compile the Java files**:
   ```bash
   javac *.java
   ```

3. **Run the program**:
   ```bash
   java Main
   ```

---

## 📸 Sample Output

### Example Terminal Output:
```
📚 Books in Library:
Java Basics by James Gosling (Available)
Data Structures by Robert Lafore (Available)
Effective Java by Joshua Bloch (Available)

✅ Book 'Java Basics' issued to user ID 1
❌ Book not available or already issued.
✅ Book 'Java Basics' returned successfully.

📚 Books in Library:
Java Basics by James Gosling (Available)
Data Structures by Robert Lafore (Available)
Effective Java by Joshua Bloch (Available)
```

---

## 🧠 Concepts Used
- **Classes & Objects**
- **Encapsulation** (private fields, getters/setters)
- **Lists** to store books and users
- **Methods** for issuing & returning books

---

## 📜 License
This project is free to use and modify for educational purposes.
