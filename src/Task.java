/*
 * ============================================================================
 * PROJECT: TaskPulse - To-Do List Manager
 * FILE: Task.java
 * DESCRIPTION: This class represents a single task in the To-Do List.
 *              It demonstrates Object-Oriented Programming (OOP) concepts:
 *              - Encapsulation: Private fields with public getters/setters
 *              - Constructor: Used to create new Task objects
 *              - POJO (Plain Old Java Object): Simple data container class
 * 
 * AUTHOR: [Your Name Here]
 * DATE: [Current Date]
 * VERSION: 1.0
 * ============================================================================
 */

// No package declaration needed - can be run from any directory
// Import statements are not needed for this simple POJO class

/**
 * Task Class - Represents a single to-do item in TaskPulse
 * 
 * This class stores all the information about a task:
 * - Unique ID number
 * - Title (what the task is about)
 * - Description (more details about the task)
 * - Priority level (High, Medium, or Low)
 * - Due date (when the task should be completed)
 * - Completion status (done or not done)
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ENCAPSULATION - All fields are private, accessed through public methods
 * 2. CONSTRUCTOR - Special method to create and initialize objects
 * 3. GETTERS - Methods to read private field values
 * 4. SETTERS - Methods to modify private field values
 */
public class Task {
    
    // ========================================================================
    // PRIVATE FIELDS (Encapsulation - cannot be accessed directly from outside)
    // ========================================================================
    
    private int id;              // Unique identifier for each task (1, 2, 3, etc.)
    private String title;        // Short name/title of the task
    private String description;  // Detailed description of what needs to be done
    private String priority;     // Priority level: "High", "Medium", or "Low"
    private String dueDate;      // Due date in DD/MM/YYYY format
    private boolean isCompleted; // True if task is done, False if still pending
    
    // ========================================================================
    // CONSTRUCTOR - Used to create a new Task object
    // ========================================================================
    
    /**
     * Constructor: Creates a new Task with the given details
     * 
     * @param id          Unique number to identify this task
     * @param title       The title/name of the task
     * @param description Detailed description of what needs to be done
     * @param priority    Priority level ("High", "Medium", or "Low")
     * @param dueDate     When the task is due (DD/MM/YYYY format)
     * 
     * Example usage:
     *   Task myTask = new Task(1, "Study Java", "Read chapter 5", "High", "15/12/2024");
     */
    public Task(int id, String title, String description, String priority, String dueDate) {
        // 'this' refers to the current object being created
        // It helps distinguish between parameter names and field names
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isCompleted = false; // New tasks start as not completed
    }
    
    // ========================================================================
    // GETTER METHODS - Used to READ the values of private fields
    // ========================================================================
    
    /**
     * Gets the unique ID of this task
     * @return The task's ID number
     */
    public int getId() {
        return id;
    }
    
    /**
     * Gets the title of this task
     * @return The task's title as a String
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Gets the description of this task
     * @return The task's description as a String
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Gets the priority level of this task
     * @return The priority ("High", "Medium", or "Low")
     */
    public String getPriority() {
        return priority;
    }
    
    /**
     * Gets the due date of this task
     * @return The due date in DD/MM/YYYY format
     */
    public String getDueDate() {
        return dueDate;
    }
    
    /**
     * Checks if this task has been completed
     * @return true if completed, false if still pending
     */
    public boolean isCompleted() {
        return isCompleted;
    }
    
    // ========================================================================
    // SETTER METHODS - Used to MODIFY the values of private fields
    // ========================================================================
    
    /**
     * Sets/updates the ID of this task
     * @param id The new ID number
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Sets/updates the title of this task
     * @param title The new title
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * Sets/updates the description of this task
     * @param description The new description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Sets/updates the priority of this task
     * @param priority The new priority ("High", "Medium", or "Low")
     */
    public void setPriority(String priority) {
        this.priority = priority;
    }
    
    /**
     * Sets/updates the due date of this task
     * @param dueDate The new due date in DD/MM/YYYY format
     */
    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
    
    /**
     * Sets the completion status of this task
     * @param completed true to mark as complete, false for incomplete
     */
    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }
    
    // ========================================================================
    // TOSTRING METHOD - Useful for debugging and printing task info
    // ========================================================================
    
    /**
     * Returns a text representation of the task (useful for debugging)
     * @return A string containing all task details
     */
    @Override
    public String toString() {
        return "Task #" + id + ": " + title + " [" + priority + "] - " + 
               (isCompleted ? "COMPLETED" : "PENDING");
    }
}
