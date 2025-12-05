#!/bin/bash
# Build script for IT Ticketing System (Linux/Mac)
# Compiles all Java files with MySQL connector

echo "Compiling IT Ticketing System..."
javac -cp ".:mysql-connector-java-8.0.19/mysql-connector-java-8.0.19.jar" *.java

if [ $? -eq 0 ]; then
    echo ""
    echo "===================================="
    echo "Compilation successful!"
    echo "===================================="
    echo ""
    echo "To run the application:"
    echo "  ./run.sh"
    echo ""
else
    echo ""
    echo "===================================="
    echo "Compilation failed! Check errors above."
    echo "===================================="
    echo ""
fi
