# Maven Demo — Java App + Jenkins Pipeline

A simple Java application built and tested with Maven, run through a Jenkins pipeline.

## Project Structure

```
maven-app/
├── pom.xml
├── Jenkinsfile
├── src/
│   ├── main/java/com/example/app/App.java
│   └── test/java/com/example/app/AppTest.java
└── README.md
```

## Prerequisites (local machine or Jenkins agent)

- **Java JDK 17+** — check with `java -version`
- **Maven 3.6+** — check with `mvn -version`

## Run Locally (without Jenkins)

```bash
# Compile
mvn clean compile

# Run tests
mvn test

# Package into a runnable jar
mvn package

# Run the jar
java -jar target/maven-demo.jar
```

Expected output:
```
=================================
 Hello from Maven Demo App!
 Built and run via Jenkins Pipeline
=================================
Result of add(5, 7) = 12
```

## Run via Jenkins

1. Push this folder to a GitHub repo
2. Jenkins → **New Item** → **Pipeline**
3. **Pipeline script from SCM** → Git → your repo URL → Script Path: `Jenkinsfile`
4. **Build Now**

The pipeline will:
1. Checkout code
2. `mvn clean compile`
3. `mvn test` (runs JUnit tests)
4. `mvn package` (creates `target/maven-demo.jar`)
5. Run the jar
6. Archive the jar + publish test results in Jenkins UI

## Troubleshooting

**`mvn: command not found` in Jenkins** — same PATH issue as Docker before.
Find Maven's path:
```bash
which mvn
```
Add that directory to the `PATH` in the Jenkinsfile's `environment {}` block.

**Tests fail to publish** — make sure `target/surefire-reports/` exists; it's created automatically by `mvn test`.
