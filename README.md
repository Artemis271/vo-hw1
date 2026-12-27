# Study Planner (Java + Maven)

A small command-line program that calculates how many minutes remain to reach a study goal.

## Build and test

```sh
mvn clean verify
java -jar target/study-planner-1.0.0.jar
```

GitHub Actions runs on every push and pull request. It caches Maven dependencies and uploads the built JAR as an artifact.
