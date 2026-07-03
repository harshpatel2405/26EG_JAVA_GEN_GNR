/*
JAVA MULTITHREADING + OOP PROJECT
==================================================
STEP 1 : CREATE CLASS Library
==================================================

Create a class named Library.

Data Members:
- libraryName
- totalBooks
- issuedBooks

Constructor:
Initialize all values using constructor.

Methods:

1. issueBook(String studentName)
Purpose:
- Check if books are available
- If available:
    - reduce totalBooks
    - increase issuedBooks
    - print:
      "<studentName> borrowed a book"

- Otherwise print:
  "No books available"

--------------------------------------------------

2. returnBook(String studentName)
Purpose:
- Increase totalBooks
- Decrease issuedBooks
- Print:
  "<studentName> returned a book"

--------------------------------------------------

3. displayStatus()
Purpose:
Display current library information.

Format:

------ Library Status ------
Library Name: City Library
Available Books: 10
Issued Books: 5

==================================================
STEP 2 : CREATE CLASS Student
==================================================

Create a class named Student.

Data Members:
- studentName
- bookCount

Constructor:
Initialize values.

Methods:

1. borrowBook(Library lib)
Purpose:
- Call:
  lib.issueBook(studentName)

- Increase:
  bookCount

--------------------------------------------------

2. submitBook(Library lib)
Purpose:
- Call:
  lib.returnBook(studentName)

- Decrease:
  bookCount

==================================================
STEP 3 : CREATE THREAD CLASSES
==================================================

Create 3 separate thread classes.

--------------------------------------------------

1. IssueThread
Extends:
- Thread

Data Members:
- Library object
- Student array

Purpose:
- Continuously issue books
- Select students one by one using loop
- Call:
  borrowBook()

Inside run():
- Use while loop
- Add Thread.sleep()

--------------------------------------------------

2. ReturnThread
Extends:
- Thread

Purpose:
- Continuously return books
- Call:
  submitBook()

--------------------------------------------------

3. StatusThread
Extends:
- Thread

Purpose:
- Display library status every 2 seconds

==================================================
STEP 4 : CREATE STUDENT ARRAY
==================================================

Create array of Student objects.

Example:

Student students[] = new Student[3];

students[0] = new Student("Rahul");
students[1] = new Student("Priya");
students[2] = new Student("Aman");

==================================================
STEP 5 : CREATE MAIN CLASS
==================================================

Create:
- Library object
- Student array
- All thread objects

==================================================
STEP 6 : START THREADS
==================================================

Use:
- start()

Example:

issueThread.start();
returnThread.start();
statusThread.start();

==================================================
STEP 7 : USE sleep()
==================================================

Inside threads use:

Thread.sleep(1000);

Purpose:
- Create delay
- Simulate real system

==================================================
STEP 8 : OPTIONAL SYNCHRONIZATION
==================================================

Use synchronized keyword in:

- issueBook()
- returnBook()

Purpose:
Prevent multiple threads from changing same data together.

==================================================
CONCEPTS USED
==================================================

OOP:
- Class
- Object
- Constructor
- Methods
- Encapsulation

THREADING:
- Thread class
- run()
- start()
- sleep()

ARRAYS:
- Object arrays

==================================================
EXPECTED OUTPUT
==================================================

Rahul borrowed a book

------ Library Status ------
Library Name: City Library
Available Books: 9
Issued Books: 1

Priya borrowed a book

Aman returned a book

------ Library Status ------
Library Name: City Library
Available Books: 9
Issued Books: 1
*/
