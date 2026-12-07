/* 
assignment
Assignment No 8 (File Handling)
Ashok Deokar
•
Nov 7 (Edited Nov 18)
100 points
Q1. Write a Java program to store details of 10 students in a file and display students whose percentage is above 75%.
Q2. Write a Java program to merge the contents of two text files into a third file using and .
Q3. Write a Java program to search for a specific word in a text file and display the number of occurrences.
Q4. Write a Java program to read a file and convert all lowercase letters into uppercase letters, then store the result in another file.
Q5. Write a File handling java program to accept the
String as a character input from user in a file, once user enters string
"STOP" quit from the file and display the content added in the file.
Q6. Write a Java program to implement for storing and displaying employee records.
Q7. Write a Java program to serialize a object into a file and then deserialize it to retrieve the object data.
Q8. Write a Java program using to store and retrieve employee records by record number.
Q9. Write a Java program to count the number of words, characters, and lines in a file.
Q10. Write a Java program to read student marks from a file and generate a grade report.
Q11. Write a Java program to implement a using file handling with options to add, search, update, and delete records.
Q12. Write a Java program using to manage employee records and update salaries without rewriting the entire file.
Q13. Write a Java program to serialize multiple employee objects into a file and deserialize them back into a collection.
Q14. Write a Java program to create a using file I/O for storing account details and transactions.
Q15. Write a Java application which accepts 2 file names from the command line. Append the contents of File1 to File2. Perform necessary validations.
Q16. Write a Java program to compare two files and display the differences line by line.
Q17. Write a Java program to implement file-based login authentication using username and password stored in a file.
Q18. Write a Java program to encrypt the contents of a file while writing and decrypt them while reading.
Q19. Write a Java program to create a that reads data from files and generates formatted result sheets using .
Q20. Write a Java program that combines to maintain persistent employee records with update and search facilities.


assignment
Assignment no 4
Ashok Deokar
•
Sep 30 (Edited Oct 1)
100 points
Q1. A university wants to maintain records of its employees. Teaching staff and Non-Teaching staff share common
attributes like id and name, but they differ in their responsibilities.
Create a package named university.
Inside the package, define an abstract class Employee with data members id, name, and an
abstract method showDetails().
Derive two classes TeachingStaff and NonTeachingStaff from Employee.

TeachingStaff should include an additional attribute subject.
NonTeachingStaff should include an additional attribute department. 
Write a main class outside the package to create objects of both types and display their details.


Q2. Write a Java program to demonstrate the use of default, private, protected, and public access modifiers for data members and methods.
Create a package named college.
Inside the package, define a class Student with:

A default data member rollNo and method showRollNo().
A private data member marks and method showMarks().
A protected data member course and method showCourse().
A public data member name and method showName().
Create another class TestAccess in the same package to test accessibility. Finally, write a main class outside the package to test which members are accessible and which are not.

Q3. A bank wants to maintain records of its customers. Each customer has common attributes like id, name, and balance, but different types of accounts (Savings and Current) have specific rules
Create a package named bank.
Inside the package, define an abstract class Account with:
A default data member id.
A private data member balance.
A protected data member accountType.
A public data member name.
An abstract method showDetails().
A public method deposit() and a protected method withdraw().
Derive two classes SavingsAccount and CurrentAccount from Account.
SavingsAccount should include an additional attribute interestRate.
CurrentAccount should include an additional attribute overdraftLimit.
In the main class outside the package, create an array of 10 Account objects (mix of savings and current accounts) and display their details.
Demonstrate which members are accessible based on their access specifiers

Q4. Create an interface Manager with a method  showDetails(). Implement the interface for the HRManager
class which will maintain the information of name and department name and salary. In the main class, create objects of the concrete class HRManager and call the method.

Q5. Create a Java application for a bank domain using interfaces and multiple inheritance.
1.  two interfaces:
Account with methods deposit(double amount) and withdraw(double amount).
Loan with method applyLoan(double amount).
2.
Create a class Customer that implements both Account and Loan interfaces.
Store attributes: customerId, name, balance. Implement
the methods to update balance and print loan application details.
3. In the BankDemo main class:  
Accept customer details and transaction amounts from the user.
Demonstrate deposit, withdrawal, and loan application.

*/