# ­ƒôÜ Library Management System

A desktop-based **Library Management System** built with **Java Swing** and **MySQL**, designed to help libraries manage books, students, and book issue/return operations efficiently.

---

## ­ƒûÑ´©Å Application Flow

```
Splash Screen (L1) ÔåÆ Loading Screen with Progress Bar (L2) ÔåÆ Login ÔåÆ Home Dashboard
```

From the Home Dashboard, you can navigate to:
- ­ƒôï Student Registration
- ­ƒôû Add Book
- ­ƒöä Issue Book
- Ôå®´©Å Return Book

---

## Ô£¿ Features

- ­ƒöÉ **Secure Login** ÔÇö Admin authentication with MySQL-backed credentials
- ­ƒæ¿ÔÇì­ƒÄô **Student Registration** ÔÇö Register students with ID, name, course, branch, and semester
- ­ƒôÜ **Book Management** ÔÇö Add books with ID, name, publisher, price, and publication year
- ­ƒöä **Issue Book** ÔÇö Issue books to students with issue and due dates; auto-logs to `book_issue_log`
- Ôå®´©Å **Return Book** ÔÇö Search by student ID and mark books as returned
- ­ƒÄ¿ **Custom UI** ÔÇö Undecorated frames with background images and animated splash/loading screens

---

## ­ƒøá´©Å Tech Stack

| Layer       | Technology                         |
|-------------|-------------------------------------|
| Language    | Java 17+                            |
| UI Framework| Java Swing (NetBeans GUI Builder)   |
| Layout      | AbsoluteLayout (NetBeans library)   |
| Database    | MySQL 8.0                           |
| JDBC Driver | mysql-connector-j 9.x               |
| Build Tool  | Manual `javac` / NetBeans IDE       |

---

## ­ƒôï Prerequisites

Before running the project, ensure you have the following installed:

1. **Java JDK 17 or higher** ÔÇö [Download](https://www.oracle.com/java/technologies/downloads/)
2. **MySQL Server 8.0** ÔÇö [Download](https://dev.mysql.com/downloads/mysql/)
3. **NetBeans IDE 24** (recommended) ÔÇö [Download](https://netbeans.apache.org/front/main/)
4. **MySQL Connector/J** ÔÇö [Download](https://dev.mysql.com/downloads/connector/j/)

---

## ­ƒùä´©Å Database Setup

### Step 1: Start your MySQL Server

Make sure MySQL is running on port **3306**.

### Step 2: Create the database and tables

Log in to MySQL and run the provided `initialize_db.sql` script:

```bash
mysql -u root -p < initialize_db.sql
```

Or open MySQL Workbench / MySQL Shell and paste the contents of `initialize_db.sql`.

### Step 3: Default Login Credentials

After running the script, use these credentials to log in:

| Field    | Value   |
|----------|---------|
| UserID   | `admin` |
| Password | `admin` |

---

## ­ƒùâ´©Å Database Schema

### `login` ÔÇö Admin credentials
| Column     | Type        |
|------------|-------------|
| userID     | VARCHAR(50) |
| passsword  | VARCHAR(50) |

### `stud1` ÔÇö Student records
| Column   | Type         |
|----------|--------------|
| id       | INT (PK)     |
| name     | VARCHAR(100) |
| course   | VARCHAR(100) |
| branch   | VARCHAR(100) |
| semester | VARCHAR(50)  |

### `book1` ÔÇö Book inventory
| Column    | Type        |
|-----------|-------------|
| id        | VARCHAR(50) |
| name      | VARCHAR(100)|
| publisher | VARCHAR(100)|
| price     | VARCHAR(50) |
| year      | VARCHAR(50) |
| status    | VARCHAR(50) |
| stud1id   | INT         |
| issue     | VARCHAR(50) |
| duedate   | VARCHAR(50) |

### `book_issue_log` ÔÇö Issue/Return history
| Column       | Type         |
|--------------|--------------|
| id           | INT (AI, PK) |
| book_id      | VARCHAR(50)  |
| book_name    | VARCHAR(100) |
| publisher    | VARCHAR(100) |
| price        | VARCHAR(50)  |
| year         | VARCHAR(50)  |
| issue_date   | VARCHAR(50)  |
| due_date     | VARCHAR(50)  |
| student_id   | INT          |
| student_name | VARCHAR(100) |
| course       | VARCHAR(100) |
| branch       | VARCHAR(100) |
| semester     | VARCHAR(50)  |
| status       | VARCHAR(50)  |
| returned     | BOOLEAN      |

---

## ÔÜÖ´©Å Configuration

The database connection is managed in `src/library/management/system/Connect.java`.

```java
con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Anjali123");
```

Update the **password** (`Anjali123`) to match your MySQL root password before running.

---

## ­ƒÜÇ Running the Project

### Option A: Using NetBeans IDE (Recommended)

1. Open **NetBeans IDE 24**
2. Go to **File ÔåÆ Open Project** and select the project folder
3. Add the following libraries to the project classpath:
   - `AbsoluteLayout.jar` (from `netbeans/java/modules/ext/`)
   - `mysql-connector-j-x.x.x.jar`
4. Right-click the project ÔåÆ **Run**

### Option B: Using Command Line

1. **Compile** all source files:

```powershell
$cp = "C:\Program Files\NetBeans-24\netbeans\java\modules\ext\AbsoluteLayout.jar;path\to\mysql-connector-j.jar"
$files = Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -d build\classes -cp $cp $files
```

2. **Copy images** to the build directory:

```powershell
Copy-Item -Path "src\img" -Destination "build\classes\img" -Recurse -Force
```

3. **Run** the application:

```powershell
java -cp "build\classes;C:\Program Files\NetBeans-24\netbeans\java\modules\ext\AbsoluteLayout.jar;path\to\mysql-connector-j.jar" library.management.system.L1
```

---

## ­ƒôü Project Structure

```
Library Management System/
Ôö£ÔöÇÔöÇ src/
Ôöé   Ôö£ÔöÇÔöÇ img/                          # UI images and icons
Ôöé   ÔööÔöÇÔöÇ library/management/system/
Ôöé       Ôö£ÔöÇÔöÇ L1.java                   # Splash screen (entry point)
Ôöé       Ôö£ÔöÇÔöÇ L2.java                   # Loading screen with progress bar
Ôöé       Ôö£ÔöÇÔöÇ login.java                # Login form
Ôöé       Ôö£ÔöÇÔöÇ Home.java                 # Main dashboard
Ôöé       Ôö£ÔöÇÔöÇ StudentRegistration.java  # Register new students
Ôöé       Ôö£ÔöÇÔöÇ Addbook.java              # Add books to inventory
Ôöé       Ôö£ÔöÇÔöÇ Issue.java                # Issue a book to a student
Ôöé       Ôö£ÔöÇÔöÇ ReturnBook.java           # Return a book
Ôöé       ÔööÔöÇÔöÇ Connect.java              # MySQL database connector
Ôö£ÔöÇÔöÇ initialize_db.sql                 # Database initialization script
Ôö£ÔöÇÔöÇ build.xml                         # NetBeans Ant build file
Ôö£ÔöÇÔöÇ manifest.mf
ÔööÔöÇÔöÇ README.md
```

---

## ­ƒöä Application Workflow

```
1. App Starts ÔåÆ Splash Screen (logo displayed briefly)
         Ôåô
2. Loading Screen (progress bar: Connecting DB ÔåÆ Loading Modules ÔåÆ Launching)
         Ôåô
3. Login Screen (Enter UserID & Password)
         Ôåô
4. Home Dashboard
    Ôö£ÔöÇÔöÇ Student Registration ÔåÆ Fill details ÔåÆ Save to stud1 table
    Ôö£ÔöÇÔöÇ Add Book ÔåÆ Fill details ÔåÆ Save to book1 table
    Ôö£ÔöÇÔöÇ Issue Book ÔåÆ Enter Book ID + Student ID ÔåÆ Logged in book_issue_log
    ÔööÔöÇÔöÇ Return Book ÔåÆ Search by Student ID ÔåÆ Mark as Returned
```

---

## ­ƒÉ× Known Issues & Notes

- The `login` table column for password is named `passsword` (three `s`) ÔÇö this is intentional per the existing schema and code.
- The application uses `setUndecorated(true)` on all windows (no title bar); close buttons are custom image buttons.
- Only one book per student is shown in the Return Book search. Multiple books are not currently displayed simultaneously.

---

## ­ƒæñ Author

**Anjii05**  
GitHub: [github.com/Anjii05](https://github.com/Anjii05)

---

## ­ƒôä License

This project is open source and available for educational use.
