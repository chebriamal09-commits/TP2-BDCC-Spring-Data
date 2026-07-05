# TP2 - Spring Data JPA

## Réalisé par
**Amal Chebri**

## Objectif

Ce projet présente un exemple d'utilisation de **Spring Boot**, **Spring Data JPA**, **H2 Database** et **MySQL**.

Le travail reprend les éléments demandés dans le TP :

- Création d'un projet Spring Initializr
- Utilisation des dépendances : Spring Web, Spring Data JPA, H2 Database, Lombok
- Création de l'entité `Product`
- Création du repository Spring Data JPA
- Réalisation des opérations CRUD
- Recherche de produits
- Configuration de H2
- Préparation de la migration vers MySQL
- Ajout des exemples Patient, Médecin, Rendez-vous, Consultation, Users et Roles

---

## Technologies utilisées

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- MySQL
- Lombok
- Maven
- IntelliJ IDEA

---

## Entité Product

L'entité `Product` contient les attributs suivants :

- `id` : Long
- `name` : String
- `price` : double
- `quantity` : int

---

## Fonctionnalités Product

Les opérations suivantes sont disponibles :

- Ajouter des produits
- Consulter tous les produits
- Consulter un produit par id
- Chercher des produits par nom
- Mettre à jour un produit
- Supprimer un produit

---

## API REST Product

| Méthode | URL | Description |
|---|---|---|
| GET | `/api/products` | Consulter tous les produits |
| GET | `/api/products/{id}` | Consulter un produit |
| GET | `/api/products/search?keyword=computer` | Chercher des produits |
| POST | `/api/products` | Ajouter un produit |
| PUT | `/api/products/{id}` | Modifier un produit |
| DELETE | `/api/products/{id}` | Supprimer un produit |

Exemple JSON pour ajouter ou modifier un produit :

```json
{
  "name": "Computer",
  "price": 3400,
  "quantity": 2
}
```

---

## H2 Database

Configuration utilisée dans `application.properties` :

```properties
spring.datasource.url=jdbc:h2:mem:product-db
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true
```

Console H2 :

```text
http://localhost:8080/h2-console
```

JDBC URL :

```text
jdbc:h2:mem:product-db
```

---

## Migration vers MySQL

Pour migrer vers MySQL, remplacer la configuration H2 par :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tp2_bdd?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

---

## Exemples supplémentaires

Le projet contient aussi les entités suivantes :

- `Patient`
- `Medecin`
- `RendezVous`
- `Consultation`
- `AppUser`
- `AppRole`

Ces entités permettent de reprendre les exemples de la vidéo concernant la gestion des patients, médecins, rendez-vous, consultations, utilisateurs et rôles.

---

## Exécution

Pour exécuter le projet :

```bash
mvn spring-boot:run
```

Ou bien lancer la classe :

```text
Tp2BdccSpringDataApplication.java
```

---

## Structure du projet

```text
src/main/java/net/amal/demobdccspringdata
├── entities
├── enums
├── repositories
└── web
```
