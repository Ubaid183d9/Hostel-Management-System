# STAYO - Hostel Management System

**STAYO** is a comprehensive Java-based desktop application designed to streamline the management of hostel facilities. It provides dedicated portals for both administrators and students (allotees) to handle daily operations efficiently.

## Key Features

### For Administrators
- **Dashboard**: Centralized control panel (`ControlPanelAdmin`) for managing all hostel activities.
- **Room Management**: Manage room availability, booking, and allocation.
- **Student Management**: Handle student registrations and records.
- **Billing System**: Generate and manage bills for residents.
- **Mess Management**: Oversee mess facilities and operations.
- **Complaint Handling**: View and resolve complaints filed by students.

### For Students (Allotees)
- **Student Portal**: Personalized dashboard (`ControlPanelAllotee`).
- **Room Booking**: View available rooms and book directly.
- **Bill Payment**: View billing status.
- **Complaint Submission**: File complaints regarding facilities.

## Technologies Used
- **Language**: Java
- **GUI Framework**: Swing (Customized with modern UI components and glassmorphism effects)
- **Database**: Microsoft Access (`.accdb`)
- **Database Connectivity**: JDBC with UCanAccess
- **Build Tool**: Apache Ant (NetBeans project structure)

## Prerequisites
- **Java Development Kit (JDK)**: JDK 8 or higher.
- **NetBeans IDE**: Recommended for opening and running the project directly.
- **Microsoft Access** (Optional): To view or modify the database file manually.

## Setup & Installation

### Critical Configuration
The project currently uses a **hardcoded database path**. You must strictly follow one of the two options below for the application to work:

#### Option A: Move the Project (Recommended)
1.  Move the entire project folder to the `D:/` drive.
2.  Ensure the database file is located exactly at:
    `D:/HostelManagementSystem/database/DATABASE1.accdb`

#### Option B: Update the Code
1.  Open `src/hostel_management_system/ConnectionToDB.java`.
2.  Locate line 14:
    ```java
    String dbPath = "D:/HostelManagementSystem/database/DATABASE1.accdb";
    ```
3.  Change this path to the actual location of the `database/DATABASE1.accdb` file on your machine.

### Running the Application
1.  Clone or download this repository.
2.  Open the project in **NetBeans IDE**.
3.  Ensure all required JAR libraries (UCanAccess and dependencies) are added to the project's library path. *Note: The `Database` folder or `lib` folder usually contains these drivers.*
4.  Right-click `MainPage.java` and select **Run File**.

## Usage
- **Main Interface**: The application launches a modern landing page allowing users to Login or Book rooms.
- **Login**:
  - **Admin Login**: Access strict administrative features.
  - **Allotee Login**: Access student-specific features.
- **Room Booking**: Browse rooms and confirm bookings via the `Rooms` interface.

## Project Structure
- `src/hostel_management_system/`: Contains all Java source files.
- `database/`: Contains the MS Access database file (`DATABASE1.accdb`).
- `build.xml`: Ant build script.
- `Images/`: Contains UI assets and icons.

* **Developed By**: [Muhammad Ubaid Raza](https://ubaidraza-jpg.github.io/portfolio/)
  
## License
This project is for educational and portfolio purposes.
