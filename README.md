# Automated CI/CD Pipeline Using Jenkins and Docker

A basic DevOps project that builds, tests and packages a Java application with Maven, then packages and runs it in a Docker container through a Jenkins declarative pipeline.

## Tools used

- Linux
- Git and GitHub
- Jenkins
- Maven
- Docker
- Java 17

## Pipeline flow

```text
GitHub push -> Jenkins checkout -> Maven compile/test/package
            -> Archive JAR artifact -> Docker image build
            -> Run container for testing
```

## Project structure

```text
.
├── pom.xml
├── Dockerfile
├── Jenkinsfile
└── src/
    ├── main/java/com/sudeep/app/App.java
    └── test/java/com/sudeep/app/AppTest.java
```

## Run locally

Build and test with Maven:

```bash
mvn clean test package
java -jar target/jenkins-docker-cicd-pipeline-1.0.0.jar
```

Build and run with Docker:

```bash
docker build -t jenkins-docker-cicd-pipeline .
docker run --rm jenkins-docker-cicd-pipeline
```

Expected output:

```text
Hello from the Jenkins and Docker CI/CD pipeline!
Build, test, package and container steps completed successfully.
```

## Jenkins setup

1. Create a Jenkins Pipeline job.
2. Choose **Pipeline script from SCM**.
3. Select Git and enter this repository URL.
4. Set the script path to `Jenkinsfile`.
5. Make sure the Jenkins agent has Java 17, Maven and Docker available, and that the Jenkins user can run Docker commands.
6. Build the job and check each stage: Checkout, Build and Test, Archive Artifact, Build Docker Image, and Run Container.

## Troubleshooting

- **Maven command not found:** install Maven or configure it in Jenkins global tool configuration.
- **Docker permission denied:** add the Jenkins user to the Docker group and restart Jenkins.
- **Tests fail:** read the Surefire output in the Jenkins console log and fix the failing test before packaging.
- **JAR not found:** confirm the artifact name in `target/` matches the name used in the Dockerfile.

## What I learned

- Integrating GitHub with Jenkins
- Writing Jenkins declarative pipeline stages
- Compiling, testing and packaging a Java application with Maven
- Archiving build artifacts in Jenkins
- Building a Docker image and running the application in a container
- Reading pipeline and container logs to troubleshoot failures
