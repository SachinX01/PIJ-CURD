#!/bin/bash
# Run script for IT Ticketing System (Linux/Mac)
# Runs the compiled application with MySQL connector

echo "Starting IT Ticketing System..."
echo ""

java -cp ".:mysql-connector-java-8.0.19/mysql-connector-java-8.0.19.jar" Main

echo ""
echo "Application closed."
