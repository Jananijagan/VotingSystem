# 🗳️ Voting System

## 📌 Project Overview

The Voting System is a Java console-based application developed using Object-Oriented Programming (OOP) concepts and Custom Exception Handling. It verifies whether a user is eligible to vote based on age and validates the voter ID before allowing the voting process.

The application demonstrates the use of packages, user-defined exceptions, and exception handling in Java.

---

## 🚀 Features

- Verify Voter ID
- Check Voting Eligibility Based on Age
- Validate Maximum Age
- Custom Exception Handling
- Console-Based Menu
- Package Implementation

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Exception Handling
- Eclipse / IntelliJ IDEA / VS Code

---

## 📂 Project Structure

```
VotingSystem
│
├── voting
│   ├── Main.java
│   └── Voting.java
│
└── exception
    ├── InvalidAgeException.java
    └── InvalidVoterIdException.java
```

---

## ⚙️ Functionalities

### Validate Voter ID
- Checks whether the entered voter ID is valid.
- Throws `InvalidVoterIdException` if the voter ID is incorrect.

### Check Age Eligibility
- User must be **18 years or older** to vote.
- Throws `InvalidAgeException` if the age is below 18.

### Validate Maximum Age
- If the entered age is greater than 120, the program considers it invalid.
- Throws `InvalidAgeException`.

### Successful Voting
If all validations are passed, the application displays:

```
Voting Successful
```

---

## ❗ Custom Exceptions Used

### InvalidAgeException
Thrown when:
- Age is below 18.
- Age is greater than 120.

### InvalidVoterIdException
Thrown when the entered voter ID does not match the registered voter ID.

---

## ▶️ How to Run

1. Clone or download the project.
2. Open it in Eclipse, IntelliJ IDEA, or VS Code.
3. Compile all Java files.
4. Run `Main.java`.
5. Enter the voter ID and age when prompted.

---

## 📷 Sample Output

### Successful Voting

```
Enter Voter ID: TN12345
Enter Age: 22

Voting Successful
```

### Invalid Voter ID

```
Enter Voter ID: TN11111
Enter Age: 22

Invalid Voter ID
```

### Underage

```
Enter Voter ID: TN12345
Enter Age: 16

Not Eligible to Vote
```

### Invalid Age

```
Enter Voter ID: TN12345
Enter Age: 130

Invalid Age
```

---

## 📖 Concepts Used

- Classes and Objects
- Constructors
- Packages
- Custom Exceptions
- Exception Handling
- Scanner Class
- Method Calling
- User Input Validation

---

## 🎯 Learning Outcomes

- Understand Java package creation.
- Learn how to create and use custom exceptions.
- Validate user input using exception handling.
- Implement a simple real-world application using OOP concepts.
- Improve Java programming and debugging skills.

---

## 👩‍💻 Author

**Janani**

Final Year – Computer Science and Engineering

---

## 📄 License

This project is developed for educational and learning purposes.