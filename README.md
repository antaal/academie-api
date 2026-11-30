# Académie API

Projet fil rouge du cours Développement Web Full-Stack (Spring Boot) — M1 MIAGE, SupDeco Dakar.

## Prérequis
- Java 21
- Maven 3.10+
- Git

## Lancer le projet
mvn spring-boot:run

L'application démarre sur http://localhost:8080 avec une base H2 en mémoire.

Avec un profil explicite :

mvn spring-boot:run "-Dspring-boot.run.profiles=dev"


## URLs de test
- http://localhost:8080/api/ping
- http://localhost:8080/actuator/health