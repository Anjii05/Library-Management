# 📚 Library Management System

A desktop-based **Library Management System** built with **Java Swing** and **MySQL**, designed to help libraries manage books, students, and book issue/return operations efficiently.

---

## 🖥️ Application Flow

```
Splash Screen (L1) → Loading Screen with Progress Bar (L2) → Login → Home Dashboard
```

From the Home Dashboard, you can navigate to:
- 📋 Student Registration
- 📖 Add Book
- 🔄 Issue Book
- ↩️ Return Book

---

## ✨ Features

- 🔐 **Secure Login** — Admin authentication with MySQL-backed credentials
- 👨‍🎓 **Student Registration** — Register students with ID, name, course, branch, and semester
- 📚 **Book Management** — Add books with ID, name, publisher, price, and publication year
- 🔄 **Issue Book** — Issue books to students with issue and due dates; auto-logs to `book_issue_log`
- ↩️ **Return Book** — Search by student ID and mark books as returned
- 🎨 **Custom UI** — Undecorated frames with background images and animated splash/loading screens

---

## 🛠️ Tech Stack

| Layer       | Technology                         |
|-------------|-------------------------------------|
| Language    | Java 17+                            |
| UI Framework| Java Swing (NetBeans GUI Builder)   |
| Layout      | AbsoluteLayout (NetBeans library)   |
| Database    | MySQL 8.0                           |
| JDBC Driver | mysql-connector-j 9.x               |
| Build Tool  | Manual `javac` / NetBeans IDE       |

---

## 📋 Prerequisites

Before running the project, ensure you have the following installed:

1. **Java JDK 17 or higher** — [Download](https://www.oracle.com/java/technologies/downloads/)
2. **MySQL Server 8.0** — [Download](https://dev.mysql.com/downloads/mysql/)
3. **NetBeans IDE 24** (recommended) — [Download](https://netbeans.apache.org/front/main/)
4. **MySQL Connector/J** — [Download](https://dev.mysql.com/downloads/connector/j/)

---

## 🗄️ Database Setup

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

## 🗃️ Database Schema

### `login` — Admin credentials
| Column     | Type        |
|------------|-------------|
| userID     | VARCHAR(50) |
| passsword  | VARCHAR(50) |

### `stud1` — Student records
| Column   | Type         |
|----------|--------------|
| id       | INT (PK)     |
| name     | VARCHAR(100) |
| course   | VARCHAR(100) |
| branch   | VARCHAR(100) |
| semester | VARCHAR(50)  |

### `book1` — Book inventory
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

### `book_issue_log` — Issue/Return history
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

## ⚙️ Configuration

The database connection is managed in `src/library/management/system/Connect.java`.

```java
con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Anjali123");
```

Update the **password** (`Anjali123`) to match your MySQL root password before running.

---

## 🚀 Running the Project

### Option A: Using NetBeans IDE (Recommended)

1. Open **NetBeans IDE 24**
2. Go to **File → Open Project** and select the project folder
3. Add the following libraries to the project classpath:
   - `AbsoluteLayout.jar` (from `netbeans/java/modules/ext/`)
   - `mysql-connector-j-x.x.x.jar`
4. Right-click the project → **Run**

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

## 📁 Project Structure

```
Library Management System/
├── src/
│   ├── img/                          # UI images and icons
│   └── library/management/system/
│       ├── L1.java                   # Splash screen (entry point)
│       ├── L2.java                   # Loading screen with progress bar
│       ├── login.java                # Login form
│       ├── Home.java                 # Main dashboard
│       ├── StudentRegistration.java  # Register new students
│       ├── Addbook.java              # Add books to inventory
│       ├── Issue.java                # Issue a book to a student
│       ├── ReturnBook.java           # Return a book
│       └── Connect.java              # MySQL database connector
├── initialize_db.sql                 # Database initialization script
├── build.xml                         # NetBeans Ant build file
├── manifest.mf
└── README.md
```

---

## 🔄 Application Workflow

```
1. App Starts → Splash Screen (logo displayed briefly)
         ↓
2. Loading Screen (progress bar: Connecting DB → Loading Modules → Launching)
         ↓
3. Login Screen (Enter UserID & Password)
         ↓
4. Home Dashboard
    ├── Student Registration → Fill details → Save to stud1 table
    ├── Add Book → Fill details → Save to book1 table
    ├── Issue Book → Enter Book ID + Student ID → Logged in book_issue_log
    └── Return Book → Search by Student ID → Mark as Returned
```

---

## 🐞 Known Issues & Notes

- The `login` table column for password is named `passsword` (three `s`) — this is intentional per the existing schema and code.
- The application uses `setUndecorated(true)` on all windows (no title bar); close buttons are custom image buttons.
- Only one book per student is shown in the Return Book search. Multiple books are not currently displayed simultaneously.

---

## 👤 Author

**Anjii05**  
GitHub: [github.com/Anjii05](https://github.com/Anjii05)

---

## 📄 License

This project is open source and available for educational use.
