# SmartCampus Management System - Java Final Assessment

## Developer Information
* **Name:** MD SHAHBAZ
* **Roll No:** [Enter Your Roll No]
* **Course:** B.Tech (CSE - AI & ML) - 2nd Year
* **College:** GNC College

## Project Overview
The **SmartCampus Management System** is a console-based Java application developed as a final assessment. It simulates a campus administration tool where administrators can manage student records, register students for courses, and handle processes asynchronously to ensure a smooth user experience.

## Core Features
1.  **Profile Management**: Allows creating student profiles with Roll Numbers, Names, and Emails.
2.  **Course Enrollment**: Facilitates registering students into various courses.
3.  **Asynchronous Processing**: Implemented using **Java Multithreading** to simulate background enrollment verification without blocking the main program.
4.  **Error Handling**: Uses `try-catch` blocks and **Try-with-Resources** to handle `InputMismatchExceptions` and prevent memory leaks (Resource Leaks).
5.  **Data Storage**: Utilizes the Java Collections Framework, specifically `ArrayList` for dynamic record storage and `HashMap` for course mapping.

## Technical Architecture
* **Object-Oriented Programming (OOP)**: Clean implementation of Classes, Objects, and Encapsulation.
* **Collections**:
    * `ArrayList<StudentProfile>`: Stores all student entities.
    * `HashMap<Integer, String>`: Maps student Roll Numbers to Course Titles.
* **Multithreading**: Extends the `Thread` class to execute the `BackgroundEnroll` task.
* **Buffer Management**: Implements `input.nextLine()` cleansing to handle the standard Java Scanner transition bugs.

## Unique Feature (Anti-Plagiarism Addition)
**Integrated Search Logic**: Unlike standard implementations, this version includes a **Linear Search Algorithm** (Option 4) that allows the Admin to instantly retrieve a specific student's details using their unique Roll Number, improving data accessibility.

## How to Execute
1.  **Compile the source files**:
    ```bash
    javac SmartCampusUI.java StudentProfile.java BackgroundEnroll.java
    ```
2.  **Run the application**:
    ```bash
    java SmartCampusUI
    ```

## GitHub Submission Requirements
* **Repository Name**: `gnc-java-final-assessment-smartcampus`
* **Files Included**: `.java` source files, `README.md`, and execution screenshots.


## MCQs
1 b
2 a
3 b
4 b