ERP System
This is a university registration system for Students, Admins, Professors, TAs.
For a smooth workflow, I used Object-Oriented Programming, generic programming and exception handling when required. This system provide functionalities like course registration, drop of course, view schedule, track progress and submit complaint or feedback. 


How to run the code:
1.Compilation: compile the program on java compiler.
2.Execute: Run Main.java to execute the program.
3.Assumption:
- There is hard-coded list of courses for users (for student they have to first complete CS101-CS105 courses, then CS201-CS205 and at last CS301-305)(ta can register CS201-CS205, and then CS301-CS305, it is assumed that TA completed their CS101-CS105 with overall A grade)
- Courses can be register but to drop the course, first admin has to set a drop deadline, only then student or ta can drop the course.


Object-Oriented Programming:
There are different classes and objects to do appropriate work based on user.
Some methods are used across files to provide smooth workflow, complex methods are hidden from user.
1.Inheritance: Every user (student, prof, admin, ta) has specific attributes and behaviours based on the role and there is some functions which are shared by some classes.
2.Polymorphism: The overall code treats objects of different user uniformly through method overriding.
3.Abstraction: It is used to hide the complex or internal working of code like course registration and handling of complaint, there is simple interface on user who is interacting.
4.Encapsulation: It protects the attributes or class from direct access like course details, etc. There is defined methods only with user can interact.

Generic Programming:
There is use of generic programming in the project at many places,
-Collection of classes: Arraylist and hashmap are used to store the information of courses and complaints. It uses generics for safety while adding and retrieving objects.

Exception Handling:
1.DropDealine Exception: It arise when admin inputs a invalid date format to set drop deadline other than yyyy-mm-dd. then parseexception is caught,and a message will print.
2.InvalidLogin Exception: This exception occurs when a user try to log in with wrong email or password.
3.CourseFull Exception: This exception is thrown when a student try to register in a course in which maximum students enrolled in it set by professor.

Additional features:
1.Course Feedback: Now Student can provide text or number feedback for every course only after when Admin assign grades, and these feedback can only be seen by professors.
2.New type of User-TA: This is a new user which is added to the system, it helps in the work of professor, ta can view or assign/change grades, also ta has all the functionality of student class by extending it, also ta cannot update the course details.
3. Exception handling: 3 Exception cases are added for invalid course registration, invlaid login, course drop failures. There is a custom exception class and uses try-catch block


Main:
There is 4 interface for every user ta/student/admin/professor with their specified methods ensuring exception for invlaid input and a interface to handle complaints which can be used by student and ta to submit their complaint.
Administrator:
This users can access course catalog, view, add or delete course and can assign any proefessor to the course, assign grades to student and ta, and handle complaints using complaint ids.
Professor:
This user can update course details like increase or decrease credits for course, change coursename, coursetitle, enrollment limit but it can not delete or add any course. Prof can view feedback submitted by student or ta , can check enrolled students in courses.
Student:
Student can view courses, register the course (student has to first complete courses from CS101-CS105 before registering CS201-205, same for CS301-305) ,can drop any course registered after the drop deadline has been set by admin, can submit their feedback regarding the course,complaints ,view status of complaint.
Ta:
Ta has the same functionality as of student as it student class is extending in it. and also some more features like viewing or change grades of junior students.
Course:
course class has most of the setter and getter function used in whole code at several blocks.
