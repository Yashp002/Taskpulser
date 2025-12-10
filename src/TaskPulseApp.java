/*
 * ============================================================================
 * PROJECT: TaskPulse - To-Do List Manager
 * FILE: TaskPulseApp.java
 * DESCRIPTION: Main application class for the TaskPulse To-Do List Manager.
 *              This is a Java Swing GUI application that allows users to:
 *              - Add new tasks with title, description, priority, and due date
 *              - View all tasks in a scrollable list
 *              - Mark tasks as complete/incomplete
 *              - Edit existing tasks
 *              - Delete tasks with confirmation
 * 
 * HOW TO RUN:
 *   1. Open this project in IntelliJ IDEA
 *   2. Right-click on TaskPulseApp.java
 *   3. Select "Run 'TaskPulseApp.main()'"
 *   
 *   OR from command line:
 *   1. Navigate to the src folder
 *   2. Compile: javac Task.java TaskPulseApp.java
 *   3. Run: java TaskPulseApp
 * 
 * AUTHOR: [Your Name Here]
 * DATE: [Current Date]
 * VERSION: 1.0
 * ============================================================================
 */

// Import statements - these are the libraries we need for the GUI
import javax.swing.*;           // For GUI components (JFrame, JButton, JPanel, etc.)
import javax.swing.border.*;    // For creating borders around components
import java.awt.*;              // For layout managers and colors
import java.awt.event.*;        // For handling button clicks and other events
import java.util.ArrayList;     // For storing our list of tasks

/**
 * TaskPulseApp - Main Application Class
 * 
 * This class creates the main window and handles all the user interactions.
 * It uses Java Swing to create a graphical user interface (GUI).
 * 
 * KEY CONCEPTS USED:
 * - JFrame: The main window of the application
 * - JPanel: Containers to organize components
 * - JButton: Clickable buttons for actions
 * - JScrollPane: Makes content scrollable
 * - ArrayList: Stores all our Task objects
 * - ActionListener: Handles button click events
 */
public class TaskPulseApp extends JFrame {
    
    // ========================================================================
    // CLASS VARIABLES (Fields)
    // ========================================================================
    
    // ArrayList to store all tasks - this is our "database" in memory
    private ArrayList<Task> taskList;
    
    // Counter to generate unique IDs for each task (1, 2, 3, ...)
    private int nextTaskId;
    
    // GUI Components that we need to access from multiple methods
    private JPanel taskListPanel;      // Panel that holds all the task cards
    private JLabel taskCounterLabel;   // Label showing "Total: X | Completed: Y"
    private JScrollPane scrollPane;    // Makes the task list scrollable
    
    // Color constants for consistent styling throughout the app
    // Using hexadecimal color codes converted to Color objects
    private static final Color BLUE_BUTTON = new Color(74, 144, 226);      // #4A90E2
    private static final Color ORANGE_BUTTON = new Color(243, 156, 18);    // #F39C12
    private static final Color RED_BUTTON = new Color(231, 76, 60);        // #E74C3C
    private static final Color GREEN_CHECK = new Color(46, 204, 113);      // #2ECC71
    private static final Color LIGHT_GRAY_BORDER = new Color(220, 220, 220);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    
    // ========================================================================
    // CONSTRUCTOR
    // ========================================================================
    
    /**
     * Constructor: Sets up the main application window
     * This is called when we create a new TaskPulseApp object
     */
    public TaskPulseApp() {
        // Initialize the task list as an empty ArrayList
        taskList = new ArrayList<Task>();
        
        // Start task IDs at 1
        nextTaskId = 1;
        
        // Set up the user interface (creates all the GUI components)
        initializeUI();
        
        // Add some sample tasks so the app isn't empty when it starts
        addSampleTasks();
        
        // Update the display to show the sample tasks
        refreshTaskList();
    }
    
    // ========================================================================
    // INITIALIZE USER INTERFACE
    // ========================================================================
    
    /**
     * initializeUI - Creates and arranges all the GUI components
     * 
     * This method sets up:
     * - The main window (JFrame) properties
     * - The top panel with title and Add button
     * - The center area with scrollable task list
     */
    private void initializeUI() {
        // ====================================================================
        // MAIN WINDOW SETUP
        // ====================================================================
        
        // Set the title that appears in the window's title bar
        setTitle("TaskPulse - To-Do List Manager");
        
        // Set the window size (width x height in pixels)
        setSize(800, 600);
        
        // Prevent user from resizing the window
        setResizable(false);
        
        // Center the window on the screen when it opens
        setLocationRelativeTo(null);
        
        // Close the application when the X button is clicked
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Set the background color of the main window
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Use BorderLayout - divides window into NORTH, CENTER, SOUTH, EAST, WEST
        setLayout(new BorderLayout());
        
        // ====================================================================
        // TOP PANEL (Header with title, button, and counter)
        // ====================================================================
        
        // Create a panel for the top section
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20)); // padding
        
        // --- Left side: Title and counter ---
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS)); // Stack vertically
        titlePanel.setBackground(Color.WHITE);
        
        // Application title label
        JLabel titleLabel = new JLabel("TaskPulse");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28)); // Large bold font
        titleLabel.setForeground(new Color(51, 51, 51)); // Dark gray text
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Task counter label (will be updated by updateTaskCounter method)
        taskCounterLabel = new JLabel("Total: 0 tasks | Completed: 0 tasks");
        taskCounterLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        taskCounterLabel.setForeground(new Color(128, 128, 128)); // Gray text
        taskCounterLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Add title and counter to the title panel
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5)); // 5 pixel gap
        titlePanel.add(taskCounterLabel);
        
        // --- Right side: Add New Task button ---
        JButton addTaskButton = createStyledButton("Add New Task", BLUE_BUTTON, 140, 40);
        
        // Add action listener to handle button clicks
        // When clicked, it will call the showAddTaskDialog method
        addTaskButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddTaskDialog();
            }
        });
        
        // Create a wrapper panel for the button (for proper alignment)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(addTaskButton);
        
        // Add components to the top panel
        topPanel.add(titlePanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        // ====================================================================
        // CENTER AREA (Scrollable task list)
        // ====================================================================
        
        // Create the panel that will hold all task cards
        taskListPanel = new JPanel();
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS)); // Stack cards vertically
        taskListPanel.setBackground(BACKGROUND_COLOR);
        taskListPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // padding
        
        // Wrap the task list panel in a scroll pane (makes it scrollable)
        scrollPane = new JScrollPane(taskListPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null); // Remove default border
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling
        
        // ====================================================================
        // ADD PANELS TO MAIN WINDOW
        // ====================================================================
        
        add(topPanel, BorderLayout.NORTH);   // Top panel at the top
        add(scrollPane, BorderLayout.CENTER); // Scroll pane in the center
    }
    
    // ========================================================================
    // CREATE STYLED BUTTON - Helper method to create consistent buttons
    // ========================================================================
    
    /**
     * createStyledButton - Creates a button with custom styling
     * 
     * @param text      The text to display on the button
     * @param bgColor   The background color of the button
     * @param width     The preferred width in pixels
     * @param height    The preferred height in pixels
     * @return          A styled JButton ready to use
     */
    private JButton createStyledButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        
        // Set the button's appearance
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE); // White text
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false); // Remove focus border
        button.setBorderPainted(false); // Remove button border
        button.setOpaque(true); // Make background visible
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Show hand cursor on hover
        
        // Set the size
        button.setPreferredSize(new Dimension(width, height));
        button.setMinimumSize(new Dimension(width, height));
        button.setMaximumSize(new Dimension(width, height));
        
        // Add hover effect - darken the button when mouse is over it
        final Color originalColor = bgColor;
        final Color hoverColor = bgColor.darker();
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(originalColor);
            }
        });
        
        return button;
    }
    
    // ========================================================================
    // ADD SAMPLE TASKS - Pre-populate with example tasks
    // ========================================================================
    
    /**
     * addSampleTasks - Adds some example tasks so the app isn't empty
     * This makes it easy to demonstrate the application immediately
     */
    private void addSampleTasks() {
        // Sample Task 1: High priority
        Task task1 = new Task(
            nextTaskId++,                    // Unique ID (1)
            "Complete Java Project",          // Title
            "Finish the TaskPulse to-do list application for college submission.", // Description
            "High",                           // Priority
            "15/12/2024"                      // Due date
        );
        taskList.add(task1);
        
        // Sample Task 2: Medium priority
        Task task2 = new Task(
            nextTaskId++,                    // Unique ID (2)
            "Study for Exam",                 // Title
            "Review chapters 5-8 for the upcoming Java programming exam.", // Description
            "Medium",                         // Priority
            "20/12/2024"                      // Due date
        );
        taskList.add(task2);
        
        // Sample Task 3: Low priority, already completed
        Task task3 = new Task(
            nextTaskId++,                    // Unique ID (3)
            "Buy Notebooks",                  // Title
            "Purchase notebooks and stationery for the new semester.", // Description
            "Low",                            // Priority
            "10/12/2024"                      // Due date
        );
        task3.setCompleted(true); // Mark this one as already done
        taskList.add(task3);
    }
    
    // ========================================================================
    // REFRESH TASK LIST - Update the display with current tasks
    // ========================================================================
    
    /**
     * refreshTaskList - Rebuilds the task list display
     * 
     * This method:
     * 1. Clears all existing task cards from the panel
     * 2. Creates new cards for each task in the ArrayList
     * 3. Shows newest tasks at the top
     * 4. Updates the task counter
     * 5. Shows a message if there are no tasks
     */
    private void refreshTaskList() {
        // Remove all existing components from the task list panel
        taskListPanel.removeAll();
        
        // Check if there are any tasks to display
        if (taskList.isEmpty()) {
            // Show a message when there are no tasks
            JLabel emptyLabel = new JLabel("No tasks yet. Click 'Add New Task' to begin!");
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            emptyLabel.setForeground(Color.GRAY);
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            // Add some vertical spacing
            taskListPanel.add(Box.createVerticalGlue());
            taskListPanel.add(emptyLabel);
            taskListPanel.add(Box.createVerticalGlue());
        } else {
            // Loop through tasks in REVERSE order (newest first)
            // We start from the end of the list and go backwards
            for (int i = taskList.size() - 1; i >= 0; i--) {
                Task task = taskList.get(i);
                
                // Create a card panel for this task
                JPanel taskCard = createTaskCard(task);
                
                // Add the card to the task list panel
                taskListPanel.add(taskCard);
                
                // Add a small gap between cards (5 pixels)
                taskListPanel.add(Box.createVerticalStrut(10));
            }
        }
        
        // Update the task counter at the top
        updateTaskCounter();
        
        // Refresh the display to show changes
        taskListPanel.revalidate();
        taskListPanel.repaint();
        
        // Scroll to the top to show newest task
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                scrollPane.getVerticalScrollBar().setValue(0);
            }
        });
    }
    
    // ========================================================================
    // CREATE TASK CARD - Creates a visual card for a single task
    // ========================================================================
    
    /**
     * createTaskCard - Creates a card/panel to display a single task
     * 
     * @param task The Task object to display
     * @return A JPanel containing the formatted task display
     */
    private JPanel createTaskCard(Task task) {
        // Create the main card panel with BorderLayout
        JPanel card = new JPanel(new BorderLayout(10, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(LIGHT_GRAY_BORDER, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10) // Inner padding
        ));
        
        // Set maximum size to prevent cards from stretching too wide
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        card.setPreferredSize(new Dimension(720, 100));
        
        // ====================================================================
        // LEFT SIDE: Checkbox for marking complete
        // ====================================================================
        
        JCheckBox completeCheckbox = new JCheckBox();
        completeCheckbox.setSelected(task.isCompleted());
        completeCheckbox.setBackground(Color.WHITE);
        completeCheckbox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add listener to handle when checkbox is clicked
        completeCheckbox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Toggle the task's completion status
                task.setCompleted(completeCheckbox.isSelected());
                // Refresh the display to update visual feedback
                refreshTaskList();
            }
        });
        
        // Wrapper panel for checkbox (for better alignment)
        JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        checkboxPanel.setBackground(Color.WHITE);
        checkboxPanel.add(completeCheckbox);
        
        // ====================================================================
        // CENTER: Task details (title, description, priority, due date)
        // ====================================================================
        
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(Color.WHITE);
        
        // --- Task Title ---
        JLabel titleLabel = new JLabel(task.getTitle());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        // If task is completed, use gray color and add "(Completed)" indicator
        if (task.isCompleted()) {
            titleLabel.setForeground(Color.GRAY);
            // Add HTML strikethrough effect
            titleLabel.setText("<html><strike>" + task.getTitle() + "</strike> (Completed)</html>");
        } else {
            titleLabel.setForeground(new Color(51, 51, 51));
        }
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Task Description ---
        JLabel descLabel = new JLabel(task.getDescription());
        descLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descLabel.setForeground(task.isCompleted() ? Color.GRAY : new Color(100, 100, 100));
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Priority and Due Date Row ---
        JPanel metaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        metaPanel.setBackground(Color.WHITE);
        metaPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Priority label with color coding
        JLabel priorityLabel = new JLabel(task.getPriority());
        priorityLabel.setFont(new Font("Arial", Font.BOLD, 11));
        priorityLabel.setForeground(Color.WHITE);
        priorityLabel.setOpaque(true);
        priorityLabel.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        
        // Set background color based on priority level
        if (task.getPriority().equals("High")) {
            priorityLabel.setBackground(RED_BUTTON);
        } else if (task.getPriority().equals("Medium")) {
            priorityLabel.setBackground(ORANGE_BUTTON);
        } else {
            priorityLabel.setBackground(GREEN_CHECK);
        }
        
        // Due date label
        JLabel dueDateLabel = new JLabel("Due: " + task.getDueDate());
        dueDateLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        dueDateLabel.setForeground(new Color(100, 100, 100));
        
        metaPanel.add(priorityLabel);
        metaPanel.add(dueDateLabel);
        
        // Add all detail components to the details panel
        detailsPanel.add(titleLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(descLabel);
        detailsPanel.add(Box.createVerticalStrut(5));
        detailsPanel.add(metaPanel);
        
        // ====================================================================
        // RIGHT SIDE: Edit and Delete buttons
        // ====================================================================
        
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        buttonsPanel.setBackground(Color.WHITE);
        
        // Edit button (orange)
        JButton editButton = createStyledButton("Edit", ORANGE_BUTTON, 70, 30);
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showEditTaskDialog(task);
            }
        });
        
        // Delete button (red)
        JButton deleteButton = createStyledButton("Delete", RED_BUTTON, 70, 30);
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteTask(task);
            }
        });
        
        buttonsPanel.add(editButton);
        buttonsPanel.add(Box.createVerticalStrut(5));
        buttonsPanel.add(deleteButton);
        
        // ====================================================================
        // ASSEMBLE THE CARD
        // ====================================================================
        
        card.add(checkboxPanel, BorderLayout.WEST);
        card.add(detailsPanel, BorderLayout.CENTER);
        card.add(buttonsPanel, BorderLayout.EAST);
        
        return card;
    }
    
    // ========================================================================
    // UPDATE TASK COUNTER - Updates the "Total: X | Completed: Y" display
    // ========================================================================
    
    /**
     * updateTaskCounter - Updates the counter showing total and completed tasks
     */
    private void updateTaskCounter() {
        int totalTasks = taskList.size();
        int completedTasks = 0;
        
        // Count how many tasks are completed
        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).isCompleted()) {
                completedTasks++;
            }
        }
        
        // Update the label text
        taskCounterLabel.setText("Total: " + totalTasks + " tasks | Completed: " + completedTasks + " tasks");
    }
    
    // ========================================================================
    // SHOW ADD TASK DIALOG - Opens a popup to add a new task
    // ========================================================================
    
    /**
     * showAddTaskDialog - Shows a dialog window for adding a new task
     * 
     * The dialog contains:
     * - Text field for task title
     * - Text area for task description
     * - Dropdown for priority selection
     * - Text field for due date
     * - Save and Cancel buttons
     */
    private void showAddTaskDialog() {
        // Create a modal dialog (blocks interaction with main window)
        JDialog dialog = new JDialog(this, "Add New Task", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this); // Center on main window
        dialog.setResizable(false);
        
        // Create the content panel with padding
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        
        // --- Title Field ---
        JLabel titleLabel = new JLabel("Task Title:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField titleField = new JTextField(20);
        titleField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        titleField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Description Field ---
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(new Font("Arial", Font.BOLD, 12));
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextArea descArea = new JTextArea(3, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScrollPane = new JScrollPane(descArea);
        descScrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        descScrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Priority Dropdown ---
        JLabel priorityLabel = new JLabel("Priority:");
        priorityLabel.setFont(new Font("Arial", Font.BOLD, 12));
        priorityLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        String[] priorities = {"High", "Medium", "Low"};
        JComboBox<String> priorityCombo = new JComboBox<String>(priorities);
        priorityCombo.setSelectedIndex(1); // Default to Medium
        priorityCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        priorityCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Due Date Field ---
        JLabel dueDateLabel = new JLabel("Due Date (DD/MM/YYYY):");
        dueDateLabel.setFont(new Font("Arial", Font.BOLD, 12));
        dueDateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField dueDateField = new JTextField(10);
        dueDateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        dueDateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Buttons Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton saveButton = createStyledButton("Save", BLUE_BUTTON, 80, 35);
        JButton cancelButton = createStyledButton("Cancel", Color.GRAY, 80, 35);
        
        // Save button action - creates a new task
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get values from the form fields
                String title = titleField.getText().trim();
                String description = descArea.getText().trim();
                String priority = (String) priorityCombo.getSelectedItem();
                String dueDate = dueDateField.getText().trim();
                
                // Validate that title is not empty
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Please enter a task title.", 
                        "Validation Error", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                // Validate that due date is not empty
                if (dueDate.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Please enter a due date.", 
                        "Validation Error", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                // Create new task and add to list
                Task newTask = new Task(nextTaskId++, title, description, priority, dueDate);
                taskList.add(newTask);
                
                // Close dialog and refresh the list
                dialog.dispose();
                refreshTaskList();
            }
        });
        
        // Cancel button action - just closes the dialog
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        
        // Add all components to the content panel
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(titleField);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(descLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(descScrollPane);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(priorityLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(priorityCombo);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(dueDateLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(dueDateField);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(buttonPanel);
        
        // Add content panel to dialog and show it
        dialog.add(contentPanel);
        dialog.setVisible(true);
    }
    
    // ========================================================================
    // SHOW EDIT TASK DIALOG - Opens a popup to edit an existing task
    // ========================================================================
    
    /**
     * showEditTaskDialog - Shows a dialog window for editing an existing task
     * 
     * @param task The task to edit (pre-fills the form with existing data)
     */
    private void showEditTaskDialog(Task task) {
        // Create a modal dialog
        JDialog dialog = new JDialog(this, "Edit Task", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        
        // Create the content panel with padding
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        
        // --- Title Field (pre-filled) ---
        JLabel titleLabel = new JLabel("Task Title:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField titleField = new JTextField(task.getTitle(), 20);
        titleField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        titleField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Description Field (pre-filled) ---
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(new Font("Arial", Font.BOLD, 12));
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextArea descArea = new JTextArea(task.getDescription(), 3, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScrollPane = new JScrollPane(descArea);
        descScrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        descScrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Priority Dropdown (pre-selected) ---
        JLabel priorityLabel = new JLabel("Priority:");
        priorityLabel.setFont(new Font("Arial", Font.BOLD, 12));
        priorityLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        String[] priorities = {"High", "Medium", "Low"};
        JComboBox<String> priorityCombo = new JComboBox<String>(priorities);
        priorityCombo.setSelectedItem(task.getPriority()); // Select current priority
        priorityCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        priorityCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Due Date Field (pre-filled) ---
        JLabel dueDateLabel = new JLabel("Due Date (DD/MM/YYYY):");
        dueDateLabel.setFont(new Font("Arial", Font.BOLD, 12));
        dueDateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField dueDateField = new JTextField(task.getDueDate(), 10);
        dueDateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        dueDateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // --- Buttons Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton saveButton = createStyledButton("Save", BLUE_BUTTON, 80, 35);
        JButton cancelButton = createStyledButton("Cancel", Color.GRAY, 80, 35);
        
        // Save button action - updates the existing task
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get values from the form fields
                String title = titleField.getText().trim();
                String description = descArea.getText().trim();
                String priority = (String) priorityCombo.getSelectedItem();
                String dueDate = dueDateField.getText().trim();
                
                // Validate that title is not empty
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Please enter a task title.", 
                        "Validation Error", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                // Validate that due date is not empty
                if (dueDate.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Please enter a due date.", 
                        "Validation Error", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                // Update the task with new values using setter methods
                task.setTitle(title);
                task.setDescription(description);
                task.setPriority(priority);
                task.setDueDate(dueDate);
                
                // Close dialog and refresh the list
                dialog.dispose();
                refreshTaskList();
            }
        });
        
        // Cancel button action - just closes the dialog
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        
        // Add all components to the content panel
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(titleField);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(descLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(descScrollPane);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(priorityLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(priorityCombo);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(dueDateLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(dueDateField);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(buttonPanel);
        
        // Add content panel to dialog and show it
        dialog.add(contentPanel);
        dialog.setVisible(true);
    }
    
    // ========================================================================
    // DELETE TASK - Removes a task after confirmation
    // ========================================================================
    
    /**
     * deleteTask - Shows a confirmation dialog and deletes the task if confirmed
     * 
     * @param task The task to delete
     */
    private void deleteTask(Task task) {
        // Show a confirmation dialog
        int response = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this task?\n\n\"" + task.getTitle() + "\"",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        // If user clicked "Yes", delete the task
        if (response == JOptionPane.YES_OPTION) {
            taskList.remove(task);
            refreshTaskList();
        }
        // If user clicked "No", do nothing (dialog just closes)
    }
    
    // ========================================================================
    // MAIN METHOD - Entry point of the application
    // ========================================================================
    
    /**
     * main - The starting point of the application
     * 
     * This method:
     * 1. Creates a new TaskPulseApp window
     * 2. Makes it visible on the screen
     * 
     * To run this application:
     * - In IntelliJ: Right-click this file and select "Run 'TaskPulseApp.main()'"
     * - Command line: javac Task.java TaskPulseApp.java && java TaskPulseApp
     * 
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        // Use SwingUtilities.invokeLater to ensure GUI is created on the
        // Event Dispatch Thread (EDT) - this is a best practice for Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create the application window
                TaskPulseApp app = new TaskPulseApp();
                
                // Make the window visible
                app.setVisible(true);
            }
        });
    }
}
