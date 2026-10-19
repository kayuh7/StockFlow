# Inventory and Purchasing Management System

## Overview

The Inventory and Purchasing Management System is a full-stack web application designed to help businesses manage inventory, vendors, purchase orders, and inventory reporting from a centralized system.

The application allows authorized users to view inventory information, search records, manage vendors, create purchase orders, receive inventory, and generate inventory reports. Role-based security controls which users can modify application data.

## Technologies

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA / Hibernate
- Spring Security
- Thymeleaf
- HTML
- CSS
- PostgreSQL
- Maven
- JUnit
- Git / GitLab
- Docker

## Application Architecture

The application uses a layered architecture:

`Browser → Controller → Service → Repository → PostgreSQL Database`

### Controller Layer

Controllers receive HTTP requests, communicate with the service layer, add data to the model, and return Thymeleaf templates.

Location:

`src/main/java/com/example/inventory/controller`

### Service Layer

Services contain application business logic and communicate between controllers and repositories.

Location:

`src/main/java/com/example/inventory/service`

### Repository Layer

Repositories use Spring Data JPA to communicate with the PostgreSQL database.

Location:

`src/main/java/com/example/inventory/repository`

### Model Layer

Model classes represent application entities and other domain objects.

Location:

`src/main/java/com/example/inventory/model`

Important model classes include:

- InventoryItem
- Vendor
- PurchaseOrder
- PurchaseOrderItem
- User
- Role
- Report
- InventoryReport

## Main Features

- User registration and authentication
- ADMIN and EMPLOYEE roles
- Inventory CRUD operations
- Inventory search
- Low-stock identification
- Vendor CRUD operations
- Vendor search
- Purchase order creation
- Multiple items per purchase order
- Purchase order receiving
- Automatic inventory quantity updates when orders are received
- Inventory reporting
- Inventory value calculation
- Form validation
- Role-based access control

## Database Configuration

The application uses PostgreSQL. Database credentials are provided through environment variables instead of being stored directly in the source code.

The following environment variables are required:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

The `application.properties` file uses these variables:

```properties
spring.application.name=inventory
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

Database usernames, passwords, and connection credentials should never be committed to GitLab.

## Running the Application Locally

### Prerequisites

- Java 21
- Maven
- Git
- IntelliJ IDEA or another Java IDE
- Access to the PostgreSQL database

### Setup

1. Clone the GitLab repository.
2. Open the project in IntelliJ IDEA.
3. Configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` as environment variables.
4. Allow Maven to download the project dependencies.
5. Run the Spring Boot application.
6. Open a browser and navigate to:

`http://localhost:8080`

Unauthenticated users will be redirected to the login page.

## Security

Spring Security provides authentication and authorization.

### EMPLOYEE

Employees can view application information including inventory, vendors, purchase orders, reports, and dashboard information.

Employees cannot perform administrative modification operations.

### ADMIN

Administrators can view application information and perform modification operations including:

- Adding, editing, and deleting inventory items
- Adding, editing, and deleting vendors
- Creating purchase orders
- Adding and deleting purchase order items
- Receiving purchase orders

Newly registered accounts are assigned the `EMPLOYEE` role.

Passwords are encrypted using `BCryptPasswordEncoder` before being stored in the database.

## Updating the Application

Changes should be made within the appropriate application layer.

### Adding or Modifying Database Fields

1. Open the appropriate class in the `model` package.
2. Add or modify the required field.
3. Add validation annotations when appropriate.
4. Add the necessary getter and setter methods.
5. Update related Thymeleaf forms and pages.
6. Update the service and controller layers if additional business logic is required.
7. Test the change before committing it.

### Adding Database Queries

Custom database queries should be added to the appropriate repository.

Repository methods should normally be accessed through the service layer.

### Updating Business Logic

Business logic should be placed in the appropriate service or model class.

For example, receiving a purchase order is handled through the purchase order service. When a purchase order is received, inventory quantities are updated and the purchase order status changes to `Received`.

### Updating Web Pages

Thymeleaf templates are located in:

`src/main/resources/templates`

The shared stylesheet is located at:

`src/main/resources/static/css/style.css`

When adding a new page:

1. Create the Thymeleaf HTML template.
2. Create or update the corresponding controller route.
3. Add any required model attributes.
4. Add navigation to the page if necessary.
5. Verify Spring Security permissions for the new route.

### Updating Security

Security configuration is located in `SecurityConfig.java`.

When adding a route, determine whether it should be:

- Public
- Available to authenticated users
- Restricted to ADMIN users

Modification operations should remain restricted to ADMIN users when appropriate.

CSRF protection should remain enabled.

## Object-Oriented Design

The application demonstrates encapsulation, inheritance, and polymorphism.

### Encapsulation

Class fields are private and accessed through public methods.

### Inheritance

`InventoryReport` extends the abstract `Report` class.

```java
public class InventoryReport extends Report
```

### Polymorphism

An `InventoryReport` can be referenced using the parent `Report` type:

```java
Report report = new InventoryReport(inventoryItems);
```

The overridden `generateSummary()` method can then be called through the parent type.

## Database Relationships

The purchasing system contains the following relationships:

- One Vendor can be associated with multiple PurchaseOrders.
- One PurchaseOrder can contain multiple PurchaseOrderItems.
- One InventoryItem can be associated with multiple PurchaseOrderItems.

`PurchaseOrderItem` connects an inventory item to a purchase order and stores the quantity and unit cost for that order line.

## Inventory Report

The Inventory Report displays:

- Item name
- Category
- Quantity
- Reorder level
- Unit cost
- Inventory value
- Stock status
- Report generation date and time
- Total inventory value

## Building and Testing

To build the application with Maven:

```bash
./mvnw clean package
```

To run the automated tests:

```bash
./mvnw test
```

## Version Control

Git is used for version control and GitLab stores the project repository.

Before committing changes:

```bash
git status
git add .
git commit -m "Describe the changes made"
git push
```

Changes should be tested before being committed.

## Deployment

The application is designed to be containerized using Docker and deployed as a web application.

Production database credentials should be supplied through environment variables or another secure secret-management method and should never be stored directly in the source code.

When deploying an updated version:

1. Test the application locally.
2. Run the automated tests.
3. Build the application.
4. Build the Docker container.
5. Configure the required environment variables.
6. Deploy the new application version.
7. Verify application functionality after deployment.

## Maintenance Checklist

Before deploying an updated version, verify that:

- Authentication works.
- ADMIN permissions work.
- EMPLOYEE restrictions work.
- Inventory CRUD operations work.
- Vendor CRUD operations work.
- Search functionality works.
- Purchase orders can be created and received.
- Receiving a purchase order updates inventory quantities.
- Reports generate correctly.
- Form validation prevents invalid input.