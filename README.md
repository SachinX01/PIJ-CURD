# IT Support Ticket Management System

A command-line Java application for managing IT support tickets with MySQL database integration. Built with JDK 11 and modern Java practices.

## Features

- **Complete CRUD Operations** for tickets, technicians, employees, and procedures
- **Role-Based Access Control** with admin and regular technician privileges
- **MySQL Database Integration** with JDBC connectivity
- **Input Validation** for data integrity and security
- **Modern Java Practices** including try-with-resources and PreparedStatements
- **Cross-Platform Support** with Windows (.bat) and Linux (.sh) scripts

## Quick Start

### Prerequisites

- Java JDK 11 or higher
- MySQL Server 8.0+
- MySQL Connector/J (included in `mysql-connector-java-8.0.19/`)

### Database Setup

1. Create the database and tables using `sql_commands.txt`:

```bash
mysql -u root -p < sql_commands.txt
```

Or manually execute the SQL commands in your MySQL client.

### Building and Running

**Windows:**
```bash
build.bat    # Compile the project
run.bat      # Run the application
```

**Linux/Mac:**
```bash
chmod +x build.sh run.sh
./build.sh   # Compile the project
./run.sh     # Run the application
```

### Test Accounts

- **Regular Technician**: ID `2`, Password: `asdf456`
- **Administrator**: ID `9`, Password: `newOne2020`

## Project Structure

```
ticketing_system-master/
├── Main.java              # Main application with CRUD operations
├── DatabaseConfig.java    # Database connection management
├── InputValidator.java    # Input validation utilities
├── MenuPrinter.java       # Menu display logic
├── Technician.java        # Technician entity class
├── sql_commands.txt       # Database schema and sample data
├── build.bat/build.sh     # Build scripts
├── run.bat/run.sh         # Run scripts
└── mysql-connector-java-8.0.19/  # JDBC driver
```

## Database Schema

The system uses 4 main tables:

- **Ticket** - IT support tickets with status tracking
- **Technician** - IT support staff with role management
- **Employee** - Company employees who request support
- **StandardProcedure** - Standard troubleshooting procedures

## Documentation

- [QUICK_START.md](QUICK_START.md) - 5-minute setup guide
- [CHANGES_SUMMARY.md](CHANGES_SUMMARY.md) - Overview of modernization updates
- [UPDATE_SUMMARY.md](UPDATE_SUMMARY.md) - Detailed technical changes

## Features by Role

### Regular Technician
- Create, view, and search tickets
- Edit/delete assigned tickets
- Assign yourself to unassigned tickets
- View employees and technicians
- View standard procedures
- Edit own profile

### Administrator
- Full CRUD access to all tables
- Create technicians and employees
- Manage standard procedures
- Unrestricted ticket management
- All regular technician features

## Technical Details

- **Language**: Java 11
- **Database**: MySQL 8.0+
- **JDBC Driver**: MySQL Connector/J 8.0.19
- **Architecture**: CLI-based with direct JDBC connectivity

## Security Notes

This is an educational project. For production use, implement:
- Password hashing (BCrypt recommended)
- Complete PreparedStatement migration (partially implemented)
- Connection pooling
- Proper authentication/authorization layer
- Input sanitization enhancements

## License

Educational project for coursework submission.

## Author

Created as part of Java database programming coursework.
