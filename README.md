# JMS Demo (Jakarta Messaging + ActiveMQ Artemis)

## Prérequis
- Java 21+
- Maven 3.9+
- Docker & Docker Compose

## Démarrage du broker
```bash
docker compose up -d
```
# Console Artemis : http://localhost:8161 (admin/admin)

## Compilation
```bash
mvn clean package
```

## Lancer le consommateur
```bash
mvn -Dexec.mainClass="com.example.jmsdemo.ConsumerApp" exec:java
```

## Envoyer des messages
```bash
mvn -Dexec.mainClass="com.example.jmsdemo.ProducerApp" -Dexec.args="5" exec:java
```
