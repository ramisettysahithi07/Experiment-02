# Hibernate CRUD Project

## Product Entity with JPA Annotations

### ID Generation Strategies

The Product entity demonstrates different Hibernate ID generation strategies:

**Current Strategy: IDENTITY**
```java
@GeneratedValue(strategy = GenerationType.IDENTITY)
```
- Uses database auto-increment feature
- ID generated after INSERT
- Works with MySQL, PostgreSQL

**Alternative Strategies:**

1. **AUTO** (Default)
```java
@GeneratedValue(strategy = GenerationType.AUTO)
```
- Hibernate picks best strategy based on database

2. **SEQUENCE**
```java
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
@SequenceGenerator(name = "product_seq", sequenceName = "product_sequence")
```
- Uses database sequence
- More efficient for batch inserts

3. **TABLE**
```java
@GeneratedValue(strategy = GenerationType.TABLE)
```
- Uses separate table to generate IDs
- Database independent

## CRUD Operations

- **Create**: Insert multiple products
- **Read**: Retrieve product by ID
- **Update**: Modify price and quantity
- **Delete**: Remove discontinued products

## HQL Queries Implemented

- **Sorting**: By price (ASC/DESC), by quantity
- **Pagination**: First 3, Next 3 products
- **Aggregates**: COUNT, MIN, MAX, GROUP BY
- **Filtering**: WHERE with price range
- **Pattern Matching**: LIKE (starts with, ends with, contains, length)

## Database Setup

```sql
CREATE DATABASE productdb;
```

Update `hibernate.cfg.xml` with your MySQL credentials.

## Run

```bash
mvn clean compile exec:java -Dexec.mainClass="com.crud.Main"
mvn clean compile exec:java -Dexec.mainClass="com.crud.HQLQueries"
```
