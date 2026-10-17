# **STAYO -** Hostel Management System

Modular Java Swing desktop application for resident room allocation, check-in and check-out workflows, and automated billing.

---

## Features

- Room Allocation Engine: Tracks room status (vacant, reserved, occupied) with validation checks that prevent double-booking.
- Resident Lifecycle Management: Handles registration, room assignments, and check-out record archiving.
- Automated Fee Computation: Calculates rental dues, meal options, and security deposits into itemized billing receipts.
- Modular Architecture: Structured OOP separation between data entities, service controllers, and GUI presentation components.
- Desktop Graphical Interface: Built with Java Swing components featuring tabular resident listings, status indicators, and input dialogs.

---

## Tech Stack

- Language: Java (JDK 8 or later)
- Graphical Framework: Java Swing / AWT
- Architecture: Object-Oriented Programming (OOP, MVC Pattern)
- Build Tool: javac / Java runtime

---

## How to Build and Run

### Prerequisites

- Java Development Kit (JDK 8 or higher) installed and configured on your system PATH.

### Compilation

```bash
# Compile all Java source files into the bin directory:
javac -d bin src/*.java
```

### Execution

```bash
# Run the application:
java -cp bin Main
```

---

## Project Structure

```text
Hostel-Management-System/
├── src/
│   ├── Main.java             # Application launcher
│   ├── models/               # Domain entities (Resident.java, Room.java, Bill.java)
│   ├── services/             # Business logic (AllocationService.java, BillingService.java)
│   └── ui/                   # Swing GUI windows and dialog forms
├── bin/                      # Compiled byte-code (.class files)
└── README.md                 # Project documentation
```

---

## Author

Muhammad Ubaid Raza
- GitHub: https://github.com/UbaidRaza-jpg
- LinkedIn: https://linkedin.com/in/muhammad-ubaid-raza-9b2912297
- Portfolio: https://ubaidraza-jpg.github.io/portfolio/
