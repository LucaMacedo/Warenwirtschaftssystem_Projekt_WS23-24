# Wawi Inventory Management System

## Overview

This project is a Java-based inventory and warehouse management system. It models products, stock, warehouses, customers, and orders, and separates database access from business operations. The project is organized into two Maven modules: `wawi-db-layer` and `wawi-service-layer`.

## Architecture

```text
Presentation (JUnit demonstration)
              ↓
Service layer (business operations)
              ↓
Database layer (persistence and DTOs)
              ↓
HSQLDB
```

### Database layer — `wawi-db-layer`

The database layer stores and retrieves data using HSQLDB. It contains persistence classes for customers, orders, products, addresses, and positions, along with read/write interfaces and Data Transfer Objects (DTOs). DTOs carry data between persistence code and the service layer without making database records the business objects themselves.

`InitialDatabaseSetup` creates the tables and inserts sample data. The setup is intended for demonstrations and tests, not as a routine way to preserve or update user data.

### Service layer — `wawi-service-layer`

The service layer contains the business objects in the `business` package (for example, `Customer`, `Product`, `Order`, and `Warehouse`) and services such as `CustomerService` and `OrderService`. Services coordinate operations, perform basic input checks, call persistence interfaces, and translate between DTOs and business objects.

The services receive persistence interfaces through their constructors. This keeps business operations less dependent on specific database implementations and also makes the services easier to test with substitutes such as mocks.

### Presentation layer

The current presentation example is `MainPresentation` under `wawi-service-layer/src/test/java/de/hrw/wi/presentation`. It demonstrates operations through console output, such as listing orders and changing order status. It is a JUnit test, not a standalone GUI or server application. Its setup calls `InitialDatabaseSetup`, which drops and recreates the sample tables; running it can therefore replace data in the local database.

## Object-oriented concepts

### Classes and objects

Classes describe the data and behavior of the system; objects are their concrete instances. For example, a `Product` object represents an article with a name, product code, size, and price, while an `OrderService` object performs operations on orders.

### Encapsulation

Business objects keep their fields private and expose operations to read or change them. This hides internal representation and gives the class a place to validate data. For example, `Product.setProductCode(...)` checks that the code has 13 characters before storing it.

### Interfaces

An interface defines operations that an implementing class promises to provide, without prescribing the implementation. For example, `IOrderService` describes order operations and `OrderService` implements them; persistence interfaces describe database operations separately from their implementations. Coding against these contracts reduces coupling and supports isolated testing.

### Getters and setters

Getters return an object's state, such as `Product.getName()`. Setters change state, such as `Product.setName(...)`. Together they provide controlled access to private fields instead of exposing those fields directly. Not every field needs both: for example, `Customer` provides a getter for its ID but no public setter for it.

### Separation of responsibilities and data mapping

Each layer has a distinct responsibility: persistence handles storage, services implement use cases, and the presentation example invokes and displays those use cases. Conversion methods such as `Customer.generateDTO()` and service-side mapping methods keep database-transfer data separate from domain objects.

## Project layout

```text
.
├── wawi-db-layer/
│   ├── src/main/java/de/hrw/wi/dto/
│   ├── src/main/java/de/hrw/wi/persistence*/
│   └── database/
├── wawi-service-layer/
│   ├── src/main/java/de/hrw/wi/business/
│   ├── src/main/java/de/hrw/wi/{customer,order,position,service}/
│   └── src/test/java/de/hrw/wi/presentation/
└── rep-team1/                 # Contains another copy of the Maven modules
```

The two top-level modules each have their own `pom.xml`; there is no root Maven aggregator. The service module depends on the database module. Use the same project copy for both modules—for example, build both top-level folders, or both corresponding folders under `rep-team1`.

## Technologies

- Java 11 (`--release 11` in the Maven compiler configuration)
- Apache Maven
- HSQLDB 2.7.1
- JUnit 5 and Mockito for tests
- JaCoCo for code coverage and Checkstyle for style checks

## Build and run the presentation example

Prerequisites: JDK 11 and Maven installed and available in PowerShell. From the project root, build and install the database module first, then run the presentation test from the service module:

```powershell
cd .\wawi-db-layer
mvn install
cd ..\wawi-service-layer
mvn -Dtest=MainPresentation test
```

The example's output is printed in the test console. **Warning:** `MainPresentation` initializes the database by dropping and recreating its sample tables. Do not run it if you need to keep data in that local database.
