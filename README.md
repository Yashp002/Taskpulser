# TaskPulse - To-Do List Manager

A Java Swing GUI application demonstrating OOP concepts for first-semester Java students.

![Java](https://img.shields.io/badge/Java-8%2B-orange)
![Swing](https://img.shields.io/badge/GUI-Swing-blue)
![License](https://img.shields.io/badge/License-Educational-green)

## Description

TaskPulse is a beginner-friendly To-Do List application built with Java Swing. It demonstrates key Object-Oriented Programming concepts including:

- **Encapsulation** - Private fields with getters/setters
- **Object Creation** - Using constructors and the `new` keyword
- **Collections** - ArrayList for data storage
- **Event Handling** - ActionListener for user interactions

## Features

- Add tasks with title, description, priority, and due date
- View all tasks in a scrollable, card-based list
- Mark tasks as complete (with strikethrough visual)
- Edit existing tasks
- Delete tasks with confirmation
- Color-coded priority levels (High=Red, Medium=Orange, Low=Green)
- Task counter showing total and completed counts

## Screenshots

When you run the application, you'll see:
- An 800x600 pixel window titled "TaskPulse - To-Do List Manager"
- A header with the app title and "Add New Task" button
- Task cards displaying all task information
- Edit and Delete buttons on each task

## Requirements

- **Java JDK 8 or higher** - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
- **IDE (Recommended)**: IntelliJ IDEA, Eclipse, or VS Code with Java extension

## How to Run

### Option 1: Using IntelliJ IDEA (Recommended)

1. Download this project
2. Open IntelliJ IDEA
3. Select **File > Open** and navigate to the project folder
4. Wait for the project to load
5. Navigate to `src/TaskPulseApp.java`
6. Right-click on the file
7. Select **Run 'TaskPulseApp.main()'**

### Option 2: Using Command Line

```bash
# Navigate to the src folder
cd src

# Compile both Java files
javac Task.java TaskPulseApp.java

# Run the application
java TaskPulseApp
```

### Option 3: Using Eclipse

1. Open Eclipse
2. Create a new Java Project
3. Copy the `src` folder contents into your project's src folder
4. Right-click `TaskPulseApp.java` > Run As > Java Application

## Project Structure

```
TaskPulse/
├── src/
│   ├── Task.java           # Task data class (POJO)
│   └── TaskPulseApp.java   # Main application class
├── README.md               # This file
└── replit.md               # Project documentation
```

## Class Overview

### Task.java
A simple POJO (Plain Old Java Object) that stores task data:
- `id` - Unique identifier
- `title` - Task name
- `description` - Detailed description
- `priority` - High/Medium/Low
- `dueDate` - Due date in DD/MM/YYYY format
- `isCompleted` - Completion status

### TaskPulseApp.java
Main application class containing:
- GUI setup and layout
- Add, Edit, Delete functionality
- Task display and refresh logic
- Event handling for all user interactions

## Code Highlights

### Beginner-Friendly Features
- **No lambda expressions** - Uses traditional anonymous classes
- **Clear variable names** - Easy to understand
- **Extensive comments** - Every method and class explained
- **Simple layouts** - BorderLayout and BoxLayout only

### OOP Demonstration
```java
// Encapsulation example from Task.java
private String title;  // Private field

public String getTitle() {  // Public getter
    return title;
}

public void setTitle(String title) {  // Public setter
    this.title = title;
}
```

## Customization Ideas

If you want to extend this project:
1. Add file persistence to save/load tasks
2. Implement task sorting by priority or due date
3. Add search/filter functionality
4. Include task categories or tags
5. Add data validation for date format

## License

This project is for educational purposes. Feel free to use and modify for learning.

---

**Note**: This is a desktop GUI application. It must be run locally with Java installed - it cannot run in browser-based environments.
