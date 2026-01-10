🎬 Cinema Booking System

Overview

The Cinema Booking System is a Java-based desktop application that allows users to book movie tickets through a Graphical User Interface (GUI). It demonstrates Object-Oriented Programming (OOP) and Data Structures & Algorithms (DSA) concepts while providing an interactive and user-friendly experience.

Features

User login and authentication

Movie selection from a list

Seat selection with visual feedback (seat color changes when booked)

Booking summary display

Implements Bubble Sort for sorting movies and Binary Search for searching

Demonstrates OOP concepts: Encapsulation, Inheritance, Polymorphism, Abstraction

GUI built using Java Swing


Project Structure

MovieBookingSystem/
├─ src/
│  ├─ Main.java
│  ├─ GUI.java
│  ├─ WelcomePage.java
│  ├─ CinemaManager.java
│  ├─ Customer.java
│  ├─ Movie.java
│  ├─ Seat.java
│  ├─ Booking.java
│  ├─ DatabaseConnection.java
│  └─ CinemaBookingSystem.java
├─ images/
│  ├─ cinema-with-popcorn-box.jpg
│  └─ ticket.png
└─ README.md

Technologies Used

Programming Language: Java

GUI Framework: Java Swing

Database: MySQL (for console-based version)

IDE: NetBeans / IntelliJ / Eclipse


Installation

1. Clone the repository:

git clone https://github.com/your-username/CinemaBookingSystem.git


2. Open the project in your preferred Java IDE.


3. Run Main.java to start the application.


4. Make sure to place the images folder in the project root if using the GUI version.



How to Use

1. Launch the application.


2. Enter your email and password for login (admin@cinema.com, password: 12345 for admin).


3. On the Welcome Page, click "Start Booking".


4. Enter your name, select a movie, and choose your seat.


5. The selected seat will turn red and the booking summary will display.


6. Click "Reset All" to clear selections.



OOP Concepts Used

Encapsulation: Private variables with public getters/setters

Inheritance: GUI classes extend JFrame

Polymorphism:

Constructor overloading in Booking class (compile-time)

Overriding actionPerformed() in ActionListener (runtime)


Abstraction: Using interfaces like ActionListener for event handling


DSA Concepts Used

Bubble Sort: Sorting movie names alphabetically

Binary Search: Searching movies in sorted list

Time Complexity: O(n²) for Bubble Sort, O(log n) for Binary Search

Space Complexity: O(1) (in-place)


Future Enhancements

Online payment integration

Real-time database synchronization

Multiple cinema screens

Admin panel for movie and seat management


License

This project is open-source and available under the MIT License.

👩‍💻 Group Project
Areesha shoukat ali and Filza BS Software Engineering Student
Szabist University
