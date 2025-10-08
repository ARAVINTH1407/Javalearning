# Simple Java Project

This project is designed to help understand basic Java concepts through a simple structure. It includes an entry point, utility classes, a data model, and a service layer.

## Project Structure

```
simple-java-project
├── src
│   ├── Main.java
│   ├── utils
│   │   └── Helper.java
│   ├── models
│   │   └── SampleModel.java
│   └── services
│       └── SampleService.java
├── .gitignore
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Maven

### Setup

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd simple-java-project
   ```

3. Build the project using Maven:
   ```
   mvn clean install
   ```

### Running the Application

To run the application, execute the following command:
```
mvn exec:java -Dexec.mainClass="Main"
```

## Java Concepts Covered

- **Main Method**: The entry point of the application is defined in `Main.java`.
- **Encapsulation**: The `SampleModel` class demonstrates encapsulation through private properties and public getters/setters.
- **Utility Methods**: The `Helper` class provides static methods for common tasks, showcasing the use of utility classes.
- **Service Layer**: The `SampleService` class contains business logic, illustrating the separation of concerns in application design.

## Contributing

Feel free to submit issues or pull requests for improvements or additional features.