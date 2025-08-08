A Spring Boot application that simulates a simple animal ecosystem with lions, cows, goats, and grass, implementing predator-prey relationships and feeding mechanics.

### Project Overview
This application models a food chain ecosystem where:
- Lions (predators) can eat cows and goats
- Cows and Goats (herbivores) can eat grass
- Each entity maintains its alive status and feeding relationships

![img_1.png](img_1.png)

### Rules:
- Predators can only eat meat.
- Herbivores can only eat plant-based food.
- Predators cannot eat animals that have already been eaten.
- Animals that have been eaten cannot eat.
- Predators cannot eat animals that do not exist.

## Technology Stack
- Java 21+
- Spring Boot 3.5.4
- Spring Data JPA
- MySQL
- Lombok
- Hibernate (ORM)
- Maven 3.9.9

## Installation
### 1. Clone repository:
```
git clone 
cd interview-task
```

### 2. Run with Docker Compose:

### Default Configuration
```
docker-compose up -d
```

The application will be available at http://localhost:8080

### Custom Configuration with Environment Variables:

Create a `.env` file in the project root:

```
# Database Configuration
MYSQL_ROOT_PASSWORD=your_custom_root_password
MYSQL_DATABASE=your_database_name
MYSQL_USER=your_username
MYSQL_PASSWORD=your_password

# Application Configuration
APP_PORT=8080
MYSQL_PORT=3306

# Spring Boot Configuration
SPRING_PROFILES_ACTIVE=docker
SPRING_JPA_DDL_AUTO=update
SPRING_JPA_SHOW_SQL=true
```

Then run:
```
docker-compose --env-file .env up -d
```

### Available Environment Variables
| Variable               | Value          | Description                   |
|------------------------|----------------|-------------------------------|
| MYSQL_ROOT_PASSWORD    | rootpassword   | MySQL root user password      |
| MYSQL_DATABASE         | interview_task | Database name                 |
| MYSQL_USER             | appuser        | Application database user     |
| MYSQL_PASSWORD         | apppassword    | Application database password |
| APP_PORT               | 8080           | Application port              |
| MYSQL_PORT             | 3306           | MySQL port                    |
| SPRING_PROFILES_ACTIVE | docker         | Spring Boot active profile    |
| SPRING_JPA_DDL_AUTO    | update         | Hibernate DDL mode            |
| SPRING_JPA_SHOW_SQL    | true           | Show SQL queries in logs      |


## API Documentation
### Lions

- **Create Lion**
```
POST /lions/{name}
```
Creates a new Lion with the specified name

- **Get All Lions**
```
GET /lions
```
Return a list of all lions in the system

- **Get Lion By Name**
```
GET /lions/{name}
```
Returns details of a specific lion.

- **Feed Lion**
```
PUT /lions/{lionName}
Content-Type: application/json

{
  "foodName": "Bessie",
  "foodType": "cow"
}
```
Feeds a lion with a cow or goat. The prey must exist and be alive. \

Food Types: cow, goat

### Cows
- **Create Cow**
```
POST /cows/{name}
```
Creates a new Cow with the specified name

- **Get All Cows**
```
GET /cows
```
Return a list of all cows in the system

- **Get Cow By Name**
```
GET /cows/{name}
```
Returns details of a specific cow.

- **Feed Cow**
```
PUT /cows/{name}
```
Feeds the cow with grass (automatically generated)

### Goats

- **Create Goat**
```
POST /goats/{name}
```
Creates a new Goat with the specified name

- **Get All Goats**
```
GET /goats
```
Return a list of all goats in the system

- **Get Goat By Name**
```
GET /goats/{name}
```
Returns details of a specific goat.

- **Feed Goat**
```
PUT /goats/{name}
```
Feeds the goat with grass (automatically generated)

