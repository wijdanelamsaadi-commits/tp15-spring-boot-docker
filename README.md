# TP15 - Conteneurisation avec Docker

## Objectif TP15

Conteneuriser une application Spring Boot avec Docker afin de produire une image portable et de lancer l'application dans un conteneur.

## Technologies

- Java 17
- Spring Boot 3.3.0
- Spring Web
- Maven
- Docker
- Docker Compose

## Prerequis

- JDK 17
- Maven
- Docker Desktop
- Docker Compose

## How to run avec Maven

```bash
mvn clean package
java -jar target/tp15-spring-boot-docker-0.0.1-SNAPSHOT.jar
```

Tester:

```bash
curl http://localhost:8080/api/hello
curl http://localhost:8080/health
```

## How to run avec Docker

Construire le package Maven:

```bash
mvn clean package
```

Construire l'image:

```bash
docker build -t tp15-spring-boot-docker .
```

Lancer le conteneur:

```bash
docker run --rm -p 8080:8080 --name tp15-spring-boot-docker tp15-spring-boot-docker
```

## How to run avec Docker Compose

```bash
docker compose up --build
```

Arreter:

```bash
docker compose down
```

## Endpoints test

| Methode | URL | Description |
| --- | --- | --- |
| GET | `/` | Informations de l'application |
| GET | `/api/hello` | Endpoint de test |
| GET | `/health` | Health check simple |

## Remarques Docker

- Le projet ne depend pas d'une base de donnees, donc aucun service MySQL/PostgreSQL n'est requis.
- Le Dockerfile copie le fichier JAR depuis `target/`; executer `mvn clean package` avant `docker build`.
- `.dockerignore` evite de copier les fichiers inutiles dans le contexte Docker.
- Le port expose par le conteneur est `8080`.
- Le processus Java utilise le compte non privilégié `10001:10001` dans le conteneur.
- Aucun mot de passe, secret, API key ou credential prive n'est versionne.
