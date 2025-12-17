# MySQL Database Connection Example

This is a simple Java application that demonstrates how to connect to a MySQL database using JDBC and query data from a table.

## Prerequisites

1. Java Development Kit (JDK) 8 or higher
2. MySQL Server running locally
3. MySQL Connector/J JAR file

## Files

- `App.java` - Main Java application that connects to a MySQL database
- `mysql-connector-j-9.5.0.jar` - MySQL JDBC driver (located in the lib directory)

## How to Compile

```bash
javac -cp "lib/mysql-connector-j-9.5.0.jar" examples/App.java
```

## How to Run

### Using default credentials (root user with no password):
```bash
java -cp "examples:lib/mysql-connector-j-9.5.0.jar" App
```

### Using custom credentials:
```bash
java -cp "examples:lib/mysql-connector-j-9.5.0.jar" -Ddb.user="your_username" -Ddb.password="your_password" App
```

## Database Configuration

The application connects to:
- Host: localhost
- Port: 3306
- Database: sql_training
- Default User: root
- Default Password: (empty)

Make sure your MySQL server is running and the "sql_training" database exists before running the application.

## Functionality

The application:
1. Establishes a connection to the MySQL database
2. Attempts to query data from the "Order_Full_Data_1NF" table
3. Displays the first 10 records from the table if it exists and has data
4. Shows all column names and values for each record
5. Handles cases where the table doesn't exist gracefully

## Troubleshooting

If you encounter connection issues, check:
1. MySQL server is running
2. Database 'sql_training' exists
3. Username and password are correct
4. MySQL is accepting connections on localhost:3306

If you see a message about the 'Order_Full_Data_1NF' table not existing, you'll need to ensure this table exists in your database. This table should contain order data in 1NF (First Normal Form).