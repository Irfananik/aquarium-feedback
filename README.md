# 🌊 Japan Aquarium Visitor Feedback System

A full-stack web application built with **Kotlin** and **Spring Boot** designed to collect, manage, and analyze visitor experiences for a Japanese Marine Life Aquarium.

---

## 📋 Project Overview
This project provides an interactive platform for visitors to provide detailed feedback on their aquarium experience. It features a high-fidelity survey form and a secure admin dashboard to view real-time responses.

### ✨ Key Features
* **Comprehensive Survey:** Includes **17 unique questions** covering staff interaction, animal well-being, cleanliness, and facilities.
* **Modern GUI:** A visually appealing, responsive user interface designed with CSS3 for an "aquatic" theme.
* **Data Persistence:** Integrated with an **H2 In-Memory Database** to store responses using Spring Data JPA.
* **Admin Dashboard:** A dedicated view to monitor all visitor submissions in a structured table format.
* **Identity Integration:** Displays Student Name and ID directly on the interface as per project requirements.

---

## 🛠️ Tech Stack
* **Language:** Kotlin
* **Framework:** Spring Boot 3.2.x (Web, Data JPA)
* **Template Engine:** Thymeleaf
* **Database:** H2 (In-Memory)
* **Styling:** CSS3 (Custom Styles)
* **Build Tool:** Maven

---

## 📂 Project Structure
```text
src/main/
├── kotlin/com/example/aquariumfeedback/
│   ├── controller/      # Handles navigation and data routing
│   ├── model/           # Feedback Entity with 17 survey fields
│   ├── repository/      # JPA Repository for H2 interaction
├── resources/
│   ├── templates/       # HTML views (Form & Admin View)
│   └── application.properties # Database configuration
