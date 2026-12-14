# Facility Maintenance & Compliance Management System

A Java-based Object-Oriented Programming (OOP) application designed to streamline facility operations, track maintenance work orders, manage vendor contracts, and generate regulatory compliance reports.

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation & Execution](#installation--execution)
- [Usage](#usage)
- [Contributing](#contributing)
- [License](#license)

## 📖 Overview
The **Facility Maintenance & Compliance Management System** provides a centralized platform for facility managers to oversee day-to-day maintenance operations. Built with core OOP principles in Java, it connects work orders, third-party vendor agreements, and compliance auditing into a unified dashboard.

## ✨ Features
- **Centralized Dashboard:** View high-level metrics, active tasks, and facility statuses at a glance.
- **Work Order Management:** Create, assign, track, and resolve facility maintenance requests.
- **Facility Manager Controls:** Role-specific operations and oversight tools for facility administrators.
- **Vendor Contract Tracking:** Manage third-party service agreements, terms, and active contracts.
- **Compliance Reporting:** Generate and review compliance audits and safety/regulatory reports.

## 📁 Project Structure
All source files are located within the `OOP/` package directory:

```text
OOP/
├── MaintenanceSystem.java   # Main entry point and core system orchestrator
├── Dashboard.java           # User interface / overview display for system metrics
├── WorkOrder.java           # Model and logic for maintenance tasks and work orders
├── facilityManager.java     # Encapsulates facility manager attributes and permissions
├── VendorContract.java      # Manages vendor details, SLAs, and contract lifecycles
└── complianceReport.java    # Handles generation and tracking of compliance audits
```

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK):** Version 8 or higher installed on your machine.
- A terminal or an IDE (such as IntelliJ IDEA, Eclipse, or VS Code).

### Installation & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/your-repo-name.git
   cd your-repo-name
   ```

2. **Compile the Java source files:**
   ```bash
   javac OOP/*.java
   ```

3. **Run the application:**
   ```bash
   java OOP.MaintenanceSystem
   ```
   *(Note: Ensure you run the command from the root directory containing the `OOP` folder.)*

## 💻 Usage
Upon launching `MaintenanceSystem`, use the interactive dashboard menu to:
1. Log new maintenance `WorkOrder` tickets.
2. Assign tasks to internal staff or external contractors linked via `VendorContract`.
3. Audit facility status and export or view a `complianceReport`.

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!
1. Fork the project.
2. Create your feature branch (`git checkout -b feature/AmazingFeature`).
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4. Push to the branch (`git push origin feature/AmazingFeature`).
5. Open a Pull Request.

## 📄 License
Distributed under the MIT License. See `LICENSE` for more information.