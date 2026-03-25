# Project Title

Pell Proxy-Service System

Sistema distribuido en Spring Boot compuesto por dos aplicaciones: un servicio matematico que calcula la sucesion de Pell y un proxy que reenvia las solicitudes al servicio principal o al de respaldo en caso de fallo.

## Getting Started

These instructions will get you a copy of the project up and running on your local machine for development and testing purposes. See deployment for notes on how to deploy the project on a live system.

### Prerequisites

What things you need to install the software and how to install them

```bash
# Java 17
java -version

# Maven 3.9+
mvn -version

# Docker (optional, for deployment)
docker --version
```

### Installing

A step by step series of examples that tell you how to get a development env running

Say what the step will be

```bash
# 1) Clone the repository
git clone <repo-url>
cd ArepPreparcial
```

And repeat

```bash
# 2) Build the service module
cd preparcialService
mvn clean package

# 3) Build the proxy module
cd ../preparcialProxy
mvn clean package
```

```bash
# 4) Run service instance 1 (default 8080)
cd ../preparcialService
mvn spring-boot:run
```

```bash
# 5) Run service instance 2 (backup on 8081)
cd ../preparcialService
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

```bash
# 6) Run proxy and configure upstream services
cd ../preparcialProxy
set SERVICE1=http://localhost:8080
set SERVICE2=http://localhost:8081
mvn spring-boot:run
```

End with an example of getting some data out of the system or using it for a little demo

```bash
# Request Pell numbers through the proxy
curl "http://localhost:8080/pell?value=8"

# Expected response
[0,1,2,5,12,29,70,169]
```

## Running the tests

Explain how to run the automated tests for this system

```bash
cd preparcialService
mvn test

cd ../preparcialProxy
mvn test
```

### Break down into end to end tests

Explain what these tests test and why

```bash
# Integration-style check of the HTTP flow (manual e2e example)
curl "http://localhost:8080/pell?value=5"
```

### And coding style tests

Explain what these tests test and why

```bash
# Validate code compiles and tests pass (current project baseline)
mvn clean verify
```

## Deployment

Add additional notes about how to deploy this on a live system

1. Build jars in both modules with `mvn clean package`.
2. Build Docker images for each module.
3. Configure environment variables in proxy container: `SERVICE1` and `SERVICE2`.
4. Expose different host ports for proxy and service instances to avoid conflicts.

Example:

```bash
# Service image
cd preparcialService
docker build -t pell-service:latest .

# Proxy image
cd ../preparcialProxy
docker build -t pell-proxy:latest .

# Run service containers
docker run -d --name service1 -p 8082:8080 pell-service:latest
docker run -d --name service2 -p 8083:8080 pell-service:latest

# Run proxy container
docker run -d --name proxy -p 8080:8080 \
  -e SERVICE1=http://host.docker.internal:8082 \
  -e SERVICE2=http://host.docker.internal:8083 \
  pell-proxy:latest
```

## Built With

* [Spring Boot](https://spring.io/projects/spring-boot) - Framework for REST services
* [Maven](https://maven.apache.org/) - Dependency Management
* [Docker](https://www.docker.com/) - Containerization and deployment

## Authors

* **Santiago Hurtado** - *Initial work* - [SantiagoHM20](https://github.com/SantiagoHM20)

See also the list of [contributors](https://github.com/your/project/contributors) who participated in this project.