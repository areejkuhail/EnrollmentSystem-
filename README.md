# 🎓 Enrollment System

A robust and modular **JavaFX** desktop application built using **Maven**. This system manages student and course enrollments efficiently by leveraging modern software design patterns and database connectivity.

---

## 🏗️ Project Architecture & Structure

The project strictly follows the **MVC (Model-View-Controller)** and **DAO (Data Access Object)** design patterns to ensure separation of concerns and clean code maintenance:

*   **`app` / `com.task.enrollmentsystem`**: Contains the main entry points (`Main.java`, `App.java`) to bootstrap the JavaFX runtime environment.
*   **`models`**: Contains the core data structures, specifically `Enrollment.java` representing the enrollment entities.
*   **`dao`**: Implements the Data Access Object pattern (`EnrollmentDAO.java`) to separate low-level database operations from business logic.
*   **`controllers`**: Contains `EnrollmentController.java`, `PrimaryController.java`, and `SecondaryController.java` to handle user interactions and update the UI.
*   **`config`**: Manages backend infrastructure operations such as database connectivity (`DBConnection.java`).
*   **`resources`**: Contains UI design layouts written in FXML (`MainView.fxml`, `primary.fxml`, `secondary.fxml`).

---

## 🛠️ Technologies & Tools Used

*   **Programming Language:** Java ☕
*   **UI Framework:** JavaFX & FXML 🎨
*   **Build & Dependency Management:** Maven (`pom.xml`) 📦
*   **Database Connector:** JDBC (Managed via `DBConnection.java`) 💾
*   **IDE Support:** Apache NetBeans / IntelliJ IDEA 💻

---

## 🚀 Key Features

*   **Dynamic UI Navigation:** Fluid transition between multiple views utilizing dedicated structural controllers.
*   **Database Management:** Structured DAO implementation providing secure CRUD operations for student enrollment data.
*   **Decoupled View Architecture:** Clean separation of UI logic using customized FXML layouts.
*   **Configuration Control:** Centralized environment setup for database operations.

---

## 💻 How to Setup and Run the Project

### Prerequisites
Make sure you have the following installed on your machine:
*   **Java Development Kit (JDK 11 or higher)**
*   **Apache Maven**
*   **NetBeans IDE** (or any preferred Java IDE)

### Installation Steps

1. **Clone the Repository:**
```bash
   git clone [https://github.com/YOUR_USERNAME/EnrollmentSystem.git](https://github.com/YOUR_USERNAME/EnrollmentSystem.git)
