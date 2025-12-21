
<h5><b>Assignment 1: Object-Oriented Student Management System
 Project Overview</h5></b>

This project is a simple Object-Oriented Student Management System implemented in Java. The goal of the assignment is to demonstrate understanding of Java fundamentals and core OOP principles such as encapsulation, abstraction, composition, and data hiding.

The system manages students, their academic information (GPA and credits), and their enrollment in a course. It uses arrays of objects, conditional logic, and loops to process and analyze student data.


 <b>Learning Goals Covered:</b>

Java fundamentals: variables, data types, conditions, loops, arrays

Creating and using classes and objects

Constructors and method implementation

Encapsulation using private fields and public methods

Getters and setters for controlled access to data

Composition between classes (Course contains and Student[])

Array processing and basic calculations

<b>Class Descriptions:</b>

<u>1)Student Class:</u>

The Student class represents a student and stores personal and academic information.

<b>Fields:</b>

name – full name of the student

id – student ID 
major – academic program 

gpa – current GPA

credits – total earned credits

<b>Constructor:</b>

Accepts name, id, and major

Initializes gpa to 0.0 and credits to 0

<b>Key Methods:</b>

Getters and setters for fields

addCredits(int c) – increases total credits

updateGPA(double newGPA) – updates GPA with validation 

isHonors() – returns true if GPA ≥ 3.5

toString() – returns a string representation of the student



<u>2)Course Class:</u>

The Course class represents a university course and demonstrates composition by containing an array of Student objects.

<b>Fields:</b>

courseName – name of the course

instructor – instructor name

students[] – array of enrolled students

<b>Constructor:</b>

Accepts courseName, instructor, and array size

<b>Key Methods:</b>

addStudent(Student s, int index) – inserts a student into the array

courseAverageGPA() – calculates average GPA of enrolled students

highestCreditStudent() – returns the student with the highest credits

toString() – returns a summary of the course

<b>How to Compile and Run:</b>

From the src directory:

<b>javac *.java

java Main</b>


<b>Overall</b>


During this assignment, I learned how to design a small Java project using object-oriented principles. The most important concept was **encapsulation**, which helped protect data and keep the code organized. I also improved my understanding of arrays of objects and how classes can interact through composition.

One challenge was deciding where logic should be placed (inside a class or in the main program). This project showed the benefits of separating responsibilities between classes, which makes the code easier to read, maintain, and extend.</b>



