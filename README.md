# Study Planner

A Java 21 command-line app that calculates the remaining minutes to reach a study goal. Maven tests cover normal calculations, completed goals, and invalid input.

## Build and test locally

```sh
mvn --batch-mode --no-transfer-progress clean verify
java -jar target/study-planner-1.0.0.jar
```

## Docker image

The Dockerfile uses two stages. Maven and source files stay in the build stage; the runtime image contains only the Java 21 JRE and the executable JAR. The container runs as UID 10001.

```sh
docker pull ghcr.io/artemis271/vo-hw1:latest
docker run --rm ghcr.io/artemis271/vo-hw1:latest
```

The app prints its study goal and remaining time, then exits. To run a specific commit, replace `latest` with the published `sha-<7-character-commit>` tag.

## GitHub Actions and tags

`.github/workflows/ci-cd.yml` runs Maven tests on pushes and pull requests. After a successful push build, GitHub Actions builds and pushes a multi-stage image to GHCR using `GITHUB_TOKEN` with `packages: write` permission. A push to `main` publishes `latest`, `main`, and `sha-<short-commit>` tags; other branch pushes publish the branch and commit tags. The workflow then pulls the SHA tag and runs the container as a smoke test.

Repository: https://github.com/Artemis271/vo-hw1
Image: https://ghcr.io/artemis271/vo-hw1