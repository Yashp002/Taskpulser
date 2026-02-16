# TaskPulse - To-Do List Manager

Hey! This is my Java Swing To-Do List app I built for my college project. It's got a GUI and everything actually works - you can add tasks, edit them, mark them complete, and it saves everything to a database so nothing gets lost when you close the app.

## What this thing does

Basically it's a task manager with a nice UI:
- Add tasks with title, description, priority (High/Medium/Low), and due date
- All your tasks show up as cards in a scrollable list
- Click the checkbox to mark tasks complete (they get a strikethrough and turn gray)
- Edit or delete tasks anytime
- Priority colors: Red = High, Orange = Medium, Green = Low
- Shows a counter of total tasks vs completed ones at the top
- **Everything saves to an SQLite database** - so when you reopen the app, your tasks are still there!

## What you need to run this

- Java JDK 8 or higher (I used JDK 25)
- An IDE - IntelliJ IDEA is what I used, but Eclipse or VS Code should work too
- **SQLite JDBC Driver** - this is important, see setup below

## How to actually run this thing

### Step 1: Get the SQLite Driver (IMPORTANT)

Before anything works, you need to download these JAR files and add them to your project:

1. **sqlite-jdbc-3.46.0.0.jar** - Download from: https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.0.0/sqlite-jdbc-3.46.0.0.jar
2. **slf4j-api-2.0.16.jar** - Download from: https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.16/slf4j-api-2.0.16.jar
3. **slf4j-simple-2.0.16.jar** - Download from: https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/2.0.16/slf4j-simple-2.0.16.jar

**Adding to IntelliJ:**
- Open Project Structure (Ctrl+Alt+Shift+S or File > Project Structure)
- Go to Modules > Dependencies
- Click the + button and select "JARs or Directories..."
- Select all 3 JAR files you downloaded
- Click OK, Apply, OK

### Step 2: Run the App

**Using IntelliJ (easiest way):**
1. Open the project folder in IntelliJ
2. Wait for it to load everything
3. Go to `src/TaskPulseApp.java`
4. Right-click and select "Run 'TaskPulseApp.main()'"
5. The app should open!

**Using Command Line:**
```bash
cd src
javac -cp ".;sqlite-jdbc-3.46.0.0.jar;slf4j-api-2.0.16.jar;slf4j-simple-2.0.16.jar" *.java
java -cp ".;sqlite-jdbc-3.46.0.0.jar;slf4j-api-2.0.16.jar;slf4j-simple-2.0.16.jar" TaskPulseApp
```
(Note: On Linux/Mac use `:` instead of `;` in the classpath)

## Project Files

```
TaskPulse/
├── src/
│   ├── Task.java              # Simple class that holds task data
│   ├── TaskDAO.java           # Database stuff - connects to SQLite
│   └── TaskPulseApp.java      # Main app with all the GUI code
├── taskpulse.db               # This gets created when you first run it
└── README.md                  # You're reading this right now
```

## How the code works (if you're curious)

### Task.java
Just a simple data class (POJO) with private fields, getters, setters, and a constructor. Nothing fancy.

### TaskDAO.java
This handles all the database operations:
- `createTable()` - makes the tasks table if it doesn't exist
- `saveTask()` - inserts a new task into the database
- `updateTask()` - updates an existing task when you edit it
- `deleteTaskById()` - removes a task
- `loadAllTasks()` - grabs all tasks when the app starts
- `getMaxId()` - gets the highest ID so new tasks get unique IDs

Uses JDBC with PreparedStatement to prevent SQL injection (yeah I learned about that).

### TaskPulseApp.java
The main GUI class. It's got like 600+ lines but it's organized:
- Constructor sets everything up and loads tasks from DB
- `initializeUI()` builds the window and all the panels
- `createTaskCard()` makes those nice looking task cards you see
- `showAddTaskDialog()` and `showEditTaskDialog()` handle the popup windows
- Event listeners for all the buttons and checkboxes

## OOP Concepts Used

- **Encapsulation** - All fields private, public getters/setters
- **Constructors** - Used to create Task objects
- **Collections** - ArrayList to hold tasks in memory
- **Event Handling** - ActionListeners for buttons
- **JDBC** - Database connection and SQL operations
- **Try-with-resources** - For proper database connection closing

## Problems I ran into

1. **"No suitable driver found" error** - Forgot to add the SQLite JAR to classpath
2. **SLF4J errors** - The newer SQLite driver needs logging libraries
3. **Database not persisting** - Was using relative path, fixed to use proper path
4. **Tasks not loading on restart** - Wasn't calling loadAllTasks() properly in constructor

All fixed now though!

## Future stuff I might add

- Search/filter tasks
- Categories or tags for tasks
- Export to CSV or something
- Maybe a dark mode?
- Better date validation (right now it just accepts any text)

## About this project

Built this for my first semester Java course. It's supposed to demonstrate OOP concepts while being actually useful. The database part was extra - just wanted to make it persist data properly.

Feel free to use this for learning or whatever. Just don't submit it as your own homework if you're in the same course lol.

---

**Note:** This is a desktop app. You need Java installed locally - won't run in a browser or online IDE.
