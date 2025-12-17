#!/bin/bash

# Script to compile and run the MySQL connection example

# Set variables
PROJECT_DIR="/Users/soumyasumankar/Desktop/mysql-connector-j-9.5.0"
EXAMPLES_DIR="$PROJECT_DIR/examples"
LIB_DIR="$PROJECT_DIR/lib"
CLASSPATH="$EXAMPLES_DIR:$LIB_DIR/mysql-connector-j-9.5.0.jar"

# Compile the Java file
echo "Compiling App.java..."
javac -cp "$CLASSPATH" "$EXAMPLES_DIR/App.java"

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    
    # Run the application
    echo "Running the application..."
    if [ $# -eq 0 ]; then
        # Run with default credentials
        java -cp "$CLASSPATH" App
    elif [ $# -eq 2 ]; then
        # Run with provided username and password
        java -cp "$CLASSPATH" -Ddb.user="$1" -Ddb.password="$2" App
    else
        echo "Usage: ./run.sh [username] [password]"
        echo "   Or: ./run.sh (to use default credentials)"
        exit 1
    fi
else
    echo "Compilation failed!"
    exit 1
fi