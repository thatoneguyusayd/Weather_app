# Weather App

A simple Java weather application that consumes a public weather API and maps the JSON response into strongly-typed Java classes (e.g., `Root`, `Properties`, `Period`, `ProbabilityOfPrecipitation`, `Elevation`, `Geometry`, etc.). The app demonstrates:

- Making HTTP requests to a weather API
- Parsing JSON into POJOs
- Working with a multi-period forecast model in Java

---

## Features

- Fetches forecast data from a remote weather API
- Maps the response into rich domain models (`Root`, `Properties`, `Period`, etc.)
- Exposes key pieces of forecast information such as:
  - Time periods (day/night)
  - Temperatures
  - Probability of precipitation
  - Basic metadata like elevation and geometry of the forecast grid

> **Note:** This project is primarily a backend / logic demo for consuming and modeling a weather API in Java, not a fully polished end-user GUI.

---

## Tech Stack

- **Language:** Java (100% of code in this repo)
- **Build Tool:** Maven (`pom.xml` in the project root)
- **Paradigm:** Object-oriented, with dedicated classes matching the JSON schema of the weather API

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 11+ (17 recommended)
- Maven 3.8+ (if you want to build/run via Maven)
- A Java IDE (IntelliJ IDEA, VS Code, Eclipse, etc.) or terminal if you prefer CLI

---

## Running the App

### Option 1: Run from an IDE

1. Clone the repository:

   ```bash
   git clone https://github.com/thatoneguyusayd/Weather_app.git
   cd Weather_app



https://github.com/user-attachments/assets/90840caf-3d89-4712-954b-c187eda61539

