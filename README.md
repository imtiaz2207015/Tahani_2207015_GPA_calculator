# GPA Calculator (JavaFX)

This is a simple JavaFX GPA Calculator application. It allows students to add courses (name, code, credit, teachers, grade), track total credits, and compute a weighted GPA. When the entered credits reach the required total, the "Calculate GPA" button becomes enabled and displays a formatted result page.

## Project structure
- `src/main/java` - Java sources (app launcher, controllers, model, service)
- `src/main/resources` - FXML and CSS resources

## Requirements
- JDK 17+
- Maven
- JavaFX (the pom uses the OpenJFX artifacts)

## Run (Windows PowerShell)
Install dependencies and run using the javafx-maven-plugin:

```powershell
mvn clean javafx:run
```

If you get module errors, ensure your JAVA_HOME points to a JDK 17+ and that the javafx version in `pom.xml` is compatible with your environment.

## Notes
- No PDF export or file saving is implemented per instructions.
- You can delete courses from the table before calculating.
