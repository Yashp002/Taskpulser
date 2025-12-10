# TaskPulse - To-Do List Manager

## Overview
TaskPulse is a Java Swing GUI To-Do List application designed for first-semester Java students to demonstrate Object-Oriented Programming (OOP) concepts. The application allows users to add, view, edit, and delete tasks with features like priority levels, due dates, and completion tracking.

**Note:** This is a desktop application that requires a local Java development environment (IntelliJ IDEA, Eclipse, or VS Code with Java extension). It cannot run in browser-based environments.

## Project Structure
```
src/
├── Task.java           # POJO class representing a single task
└── TaskPulseApp.java   # Main application with GUI and all functionality
```

## Features
- Add new tasks with title, description, priority, and due date
- View all tasks in a scrollable list with card-based UI
- Mark tasks as complete/incomplete with visual feedback
- Edit existing tasks
- Delete tasks with confirmation dialog
- Task counter showing total and completed tasks
- Color-coded priorities (Red=High, Orange=Medium, Green=Low)
- Sample tasks pre-loaded for immediate demonstration

## How to Run (Local Development)

### In IntelliJ IDEA:
1. Open IntelliJ IDEA
2. Create a new Java project or open this folder
3. Navigate to `src/TaskPulseApp.java`
4. Right-click on the file
5. Select **"Run 'TaskPulseApp.main()'"**

### From Command Line:
```bash
cd src
javac Task.java TaskPulseApp.java
java TaskPulseApp
```

## Requirements
- Java JDK 8 or higher
- No external dependencies - uses only standard Java libraries

## OOP Concepts Demonstrated

### Task.java
- **Encapsulation**: Private fields with public getters/setters
- **Constructor**: Initializes Task objects with parameters
- **POJO Pattern**: Simple data container class

### TaskPulseApp.java
- **Object Creation**: Creating Task objects using `new` keyword
- **ArrayList**: Using collections to store objects
- **Method Organization**: Separate methods for each feature
- **Event Handling**: ActionListener for button clicks

## Code Style
- Extensive comments explaining every method and class
- Descriptive variable names (taskTitleField, addTaskButton, etc.)
- Beginner-friendly approach avoiding advanced Java features
- No lambda expressions - uses traditional anonymous classes

## Recent Changes
- Initial creation of TaskPulse application
- Created Task.java with complete encapsulation
- Created TaskPulseApp.java with full GUI implementation
- Added 3 sample tasks for demonstration
