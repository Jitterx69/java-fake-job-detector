# Fake Job Posting Detection System (Java Lab Project)

This project is a Java-based desktop application designed to identify fraudulent job postings using a rule-based detection engine. It demonstrates key **Object-Oriented Programming (OOP)** principles while providing a modern, premium user interface.

## 🚀 How to Run

### Option 1: Using Maven (Recommended)
1. Ensure you have **Java 17+** and **Maven** installed.
2. In the terminal, navigate to the project root and run:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="com.fakejob.Main"
   ```

### Option 2: Using an IDE (IntelliJ / Eclipse / BlueJ)
1. Import the project as a Maven project OR manually add the `src/main/java` folder to your sources.
2. If manually adding, ensure the `FlatLaf` (Laf) and `GSON` dependencies from `pom.xml` are in your classpath.
3. Run the `Main.java` class.

---

## 🏗️ Architecture (MVC Pattern)
The project is strictly structured using the **Model-View-Controller** approach:

1.  **Model**: `Job` class (state of a posting).
2.  **Engine (Logic)**: `DetectionEngine` using multiple `DetectionStrategy` implementations.
3.  **Repository (Persistence)**: `JobRepository` for managing data.
4.  **UI (View)**: `MainFrame` and `AnalysisResultDialog` using Swing and FlatLaf.

---

## 🧩 OOP Concepts Demonstrated (Presentation Cheat Sheet)

If the teacher asks how you used OOP, refer to these:

1.  **Encapsulation**:
    *   Used in the `Job` class. All fields are `private`, and access is provided through `getters` and `setters`. This protects the data integrity.
2.  **Abstraction**:
    *   The `DetectionStrategy` and `JobRepository` are **Interfaces**. They define *what* should be done (e.g., `evaluate()` or `save()`) without specifying *how*.
3.  **Polymorphism**:
    *   The `DetectionEngine` maintains a `List<DetectionStrategy>`. When it runs, it calls `evaluate()` on each object. Since each strategy (like `SalaryAnomalyStrategy`) implements this differently, the behavior is polymorphic.
4.  **Inheritance**:
    *   The `MainFrame` class inherits from `javax.swing.JFrame`, and `AnalysisResultDialog` inherits from `javax.swing.JDialog`. We extend existing classes to add custom functionality.
5.  **Composition / Separation of Concerns**:
    *   Instead of putting logic in the UI, we separated the "Backend" (Engine/Repository) from the "Frontend" (Swing UI).

---

## 🔍 How it Works (Logic)
The system uses a weighted scoring method:
- **Keyword Check**: Penalizes posts with suspicious phrases like "Whatsapp only" or "Application Fee".
- **Salary Check**: Flags entry-level jobs with unreasonably high salaries.
- **Company Check**: Flags anonymous or generic company names.
- **Final Verdict**: If the average trust score falls below 70%, the job is flagged as **🚩 SUSPICIOUS**.

---

## ✨ Premium Features Included
*   **FlatLaf Dark Theme**: Modern material-design look.
*   **Pre-loaded Seed Data**: The app start with one "Safe" job and one "Fraudulent" job for instant demonstration.
*   **Rich HTML Reporting**: Detailed popup dialogs with colored status indicators and explanation reasons.

---
*Created for the Java Lab Project Presentation (2026).*
