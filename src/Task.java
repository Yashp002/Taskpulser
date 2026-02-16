public class Task {
    
    
    private int id;
    private String title;
    private String description;
    private String priority;
    private String dueDate;
    private boolean isCompleted;
    
    public Task(int id, String title, String description, String priority, String dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }
    
    
    public int getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getPriority() {
        return priority;
    }
    
    public String getDueDate() {
        return dueDate;
    }
    
    public boolean isCompleted() {
        return isCompleted;
    }
    
    
    public void setId(int id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setPriority(String priority) {
        this.priority = priority;
    }
    
    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
    
    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }
    
    @Override
    public String toString() {
        return "Task #" + id + ": " + title + " [" + priority + "] - " + 
               (isCompleted ? "COMPLETED" : "PENDING");
    }
}
