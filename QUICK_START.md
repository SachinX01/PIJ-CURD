# QUICK START GUIDE
## IT Support Ticket Management System

---

## ⚡ 5-MINUTE SETUP

### Step 1: Setup MySQL Database (2 minutes)
```sql
-- Open MySQL command line or workbench
CREATE DATABASE ticketing_system;
USE ticketing_system;

-- Copy and paste all commands from sql_commands.txt
-- This creates tables and adds sample data
```

### Step 2: Build the Application (1 minute)
```bash
# Windows
build.bat

# Linux/Mac
chmod +x build.sh run.sh
./build.sh
```

### Step 3: Run the Application (30 seconds)
```bash
# Windows
run.bat

# Linux/Mac
./run.sh
```

### Step 4: First Login (1 minute)
```
First run setup:
- Enter database URL: jdbc:mysql://localhost:3306/ticketing_system
- Username: root
- Password: (your MySQL password or leave empty)

Test Login:
- Technician ID: 2
- Password: asdf456
```

---

## 🎮 WHAT TO TRY

### As Regular Technician (ID: 2)
1. **View your open tickets** → Menu option 1
2. **Create a new ticket** → Menu option 1 (from main menu)
3. **Assign yourself to unassigned ticket** → Menu option 4
4. **Search tickets** → Menu option 2, then 7
5. **View procedures** → Menu option 9

### As Administrator (ID: 9)
1. **Logout and login again**:
   - ID: 9
   - Password: newOne2020
2. **Access admin menu** → Option 1-4
3. **Create new technician** → Admin menu → 1 → 1
4. **Edit any ticket** → Admin menu → 3 → 1
5. **Delete records** → Admin menu → 4

---

## 🔧 COMMON ISSUES

### "Can't connect to MySQL"
- Check MySQL is running: `mysql -u root -p`
- Verify database exists: `SHOW DATABASES;`
- Check credentials.txt file

### "Class not found exception"
- Make sure mysql-connector-java-8.0.19 folder exists
- Use the build scripts (build.bat or build.sh)
- Check classpath in compile command

### "Invalid technician ID"
- Use test accounts: ID 2 or ID 9
- Check sql_commands.txt was run successfully
- Verify data exists: `SELECT * FROM Technician;`

---

## 📖 MENU NAVIGATION

### Main Menu Options
```
1 → Create new ticket
2 → View/search tickets
3 → Edit tickets (yours only)
4 → Assign yourself to unassigned ticket
5 → Delete tickets (yours only)
6 → View employees
7 → View technicians
8 → Edit your profile
9 → View procedures
q → Quit
```

### Admin Menu Options
```
1 → Create (technician, employee, procedure, ticket)
2 → Read (use regular menu - option 5)
3 → Update (any records)
4 → Delete (any records)
5 → Access regular technician menu
q → Quit
```

---

## 🎯 TEST ACCOUNTS

| ID | Password     | Name              | Role  | Level |
|----|--------------|-------------------|-------|-------|
| 2  | asdf456      | Dale Kowalski     | Tech  | 1     |
| 3  | whatever674  | Jenny Nguyen      | Tech  | 2     |
| 6  | chicago_is_cool!! | Greg Jackson | Tech  | 3     |
| 9  | newOne2020   | Christina Miller  | Admin | 3     |

---

## 💡 TIPS

1. **Always read the prompt carefully** - Some operations ask for confirmation
2. **Use option 6 to read detailed ticket info** - Shows all ticket details
3. **Search is your friend** - Use option 7 in ticket menu to find specific tickets
4. **Press Enter to continue** - After most operations
5. **Type 'q' to go back** - Works in most menus

---

## 🚀 NEXT STEPS

Once comfortable with basic operations:
1. Read [README_UPDATED.md](README_UPDATED.md) for full documentation
2. Check [UPDATE_SUMMARY.md](UPDATE_SUMMARY.md) for technical details
3. Explore [sql_commands.txt](sql_commands.txt) to understand database structure
4. Try creating your own test data

---

## 🆘 GETTING HELP

### Error Messages
- Read the error message carefully
- Check if database connection is active
- Verify you have permissions for the operation

### Database Issues
```sql
-- Check tables exist
SHOW TABLES;

-- Verify sample data
SELECT COUNT(*) FROM Ticket;
SELECT COUNT(*) FROM Technician;

-- Reset if needed
DROP DATABASE ticketing_system;
-- Then re-run setup
```

### Code Issues
- Check Java version: `java -version` (need 11+)
- Verify compilation: Look for .class files
- Check classpath includes MySQL connector

---

## 📞 SUPPORT

- **Documentation**: README_UPDATED.md
- **Technical Details**: UPDATE_SUMMARY.md
- **Database Schema**: sql_commands.txt

---

**Happy Ticketing! 🎫**
