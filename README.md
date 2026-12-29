# TechStock

Desktop inventory project for technology equipment, built with Java Swing and Maven. The repository is still in development.

## Current structure

The code currently includes a login screen, a main menu, user data access, and model classes for products, customers, and sales. Product inventory workflows and database-backed stock operations are still planned; the checklist below distinguishes planned work from implemented code.

## Tech stack

- Java 21
- Java Swing
- Maven
- MySQL Connector/J 9.0.0

## Planned features

- [ ] Register and validate inventory items
- [ ] Search and list stored products
- [ ] Edit products and record stock removals
- [ ] Complete and verify relational database persistence

## Run locally

Requirements: JDK 21 and Maven.

```bash
git clone https://github.com/Angelo469/Techshop.git
cd Techshop
mvn compile
```

The application entry point is `org.example.Main`. Database-backed screens may require a local MySQL setup; configure connection details in the project's connection class before running them.

## Author

Angelo
