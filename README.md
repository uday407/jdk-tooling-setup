# JDK Tooling Setup

A clean Maven Java 17 project configured for IntelliJ IDEA with a runnable entry point (`com.uday.tooling.Application`), environment diagnostics helper, and Git version control.

## Prerequisites

- **JDK 17+** (verified with OpenJDK Temurin `17.0.16`)
- **IntelliJ IDEA** (Community or Ultimate — includes bundled Maven)
- **Git** (`2.40+`)

## Project Structure

```text
jdk-tooling-setup/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── uday/
                    └── tooling/
                        ├── Application.java
                        └── EnvironmentInspector.java
```

## How to Run

### 1. IntelliJ IDEA (Recommended)

1. Launch IntelliJ IDEA and select **File → Open**.
2. Select `C:\Users\dell\uday\jdk-tooling-setup\pom.xml` and open it as a **Maven Project**.
3. Wait for IntelliJ to sync dependencies (click **Reload All Maven Projects** if prompted).
4. Verify Project SDK is set to **JDK 17** (**File → Project Structure → Project**).
5. Open `src/main/java/com/uday/tooling/Application.java` and click the green **Run** button (or press `Shift + F10`).

### 2. Maven CLI

If Maven (`mvn`) is available on your `PATH`:

```bash
# Compile and run directly
mvn compile exec:java

# Or package a runnable JAR and execute it
mvn package
java -jar target/jdk-tooling-setup-1.0.0.jar
```

### 3. JDK CLI (`javac` / `java`)

If Maven is not installed globally, compile and run directly with JDK 17:

```powershell
# Compile
javac -d target/classes src/main/java/com/uday/tooling/*.java

# Run
java -cp target/classes com.uday.tooling.Application
```

## Sample Output

```text
================================================
  JDK Tooling & Environment Verification Report 
================================================
  Timestamp          : 2026-12-30 18:39:17 IST
  Java Version       : 17.0.16
  Java Vendor        : Eclipse Adoptium
  Java Home          : C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot
  JVM Name           : OpenJDK 64-Bit Server VM
  Operating System   : Windows 11 (amd64)
  Working Directory  : C:\Users\dell\uday\jdk-tooling-setup
------------------------------------------------
  Status             : READY
================================================
```

## Git & GitHub Workflow

To publish this project to GitHub:

1. Create a new empty repository named `jdk-tooling-setup` at https://github.com/new (do **not** initialize with a README or `.gitignore`).
2. Add the remote and push:

```powershell
cd C:\Users\dell\uday\jdk-tooling-setup
git remote add origin https://github.com/uday407/jdk-tooling-setup.git
git branch -M main
git push -u origin main
```

## Author

- **Uday** (`uday407`)
