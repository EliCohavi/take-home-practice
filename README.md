# Coding Challenge: Library Management System

**Goal:**
Create a console-based Java program that manages a small library’s collection of books and members.

---

## Requirements

### 1. Data Models

- Implement at least two classes with appropriate fields and methods: \
•	Book \
•	Fields: id, title, author, yearPublished, isAvailable \
•	Methods: getters/setters, toString() \
•	Member \
•	Fields: id, name, checkedOutBooks (a List<Book>) \
•	Methods: getters/setters, toString()

### 2. Library Class
   •	Stores a Collection of books (e.g., ArrayList<Book>) \
   •	Stores a Collection of members 
   - **Methods:** \
   •	addBook(Book book) \
   •	addMember(Member member) \
   •	checkoutBook(int bookId, int memberId) \
   •	returnBook(int bookId, int memberId) \
   •	listAvailableBooks() \
   •	listMemberBooks(int memberId)

### 3. Main Program
   •	A simple menu-based interface in the console:

```
1. Add Book
2. Add Member
3. Checkout Book
4. Return Book
5. List Available Books
6. List Member’s Books
0. Exit
``` 
\
	Accept user input and call the corresponding methods.

---

## Constraints
•	No frameworks — standard Java only (java.util for collections is fine) \
•	Use enhanced for loops where appropriate \
•	Handle invalid input gracefully (e.g., book not found, member not found, already checked out) \
•	Keep your code readable and organized (separate classes into different files)

---

## Deliverables
•	Java source files (.java) \
•	Short README explaining: \
•	How to compile and run your program \
•	Any design choices you made