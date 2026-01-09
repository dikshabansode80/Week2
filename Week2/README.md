🏦 Bank Account Memory Utilization (Using Static Keyword in Java)
📌 Project Description

This Java program demonstrates memory utilization using the static keyword with data members and member functions using a real-world Bank Account System example.

The program shows how:

static variables are shared among all objects

Non-static variables get separate memory for each object

static methods can be accessed using the class name

Memory is optimized using static members

🎯 Objectives

To understand the use of static data members in Java

To demonstrate how shared memory works in Java

To differentiate between class-level and object-level data

To implement a real-world example using OOP concepts

🧠 Concept Used
Static Members:

Belong to the class

Only one copy exists in memory

Shared by all objects

Non-Static Members:

Belong to objects

Each object gets separate memory

🏗️ System Design
Static Data Members:

bankName → Same for all accounts (shared memory)

totalAccounts → Counts total objects created (shared memory)

Non-Static Data Members:

accountNumber

holderName

ifscCode

balance

Each object gets its own copy of these.

⚙️ Features

Create multiple bank accounts

Display each account's details

Display shared bank name using static method

Display total number of accounts created using static variable

Demonstrates memory optimization using static keyword

📚 Technologies Used

Java

OOP Concepts

Static Keyword

NetBeans IDE 8.2

🏆 Conclusion

This project clearly demonstrates how the static keyword helps in:

Saving memory

Sharing common data

Improving performance

Designing efficient real-world systems

