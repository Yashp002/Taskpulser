import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TaskPulseApp extends JFrame {
    
    private ArrayList<Task> taskList;
    private int nextTaskId;
    private JPanel taskListPanel;
    private JLabel taskCounterLabel;
    private JScrollPane scrollPane;
    private TaskDAO dao;
    private static final Color BLUE_BUTTON = new Color(74, 144, 226);
    private static final Color ORANGE_BUTTON = new Color(243, 156, 18);
    private static final Color RED_BUTTON = new Color(231, 76, 60);
    private static final Color GREEN_CHECK = new Color(46, 204, 113);
    private static final Color LIGHT_GRAY_BORDER = new Color(220, 220, 220);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);

    public TaskPulseApp() {
        dao = new TaskDAO();
        taskList = new ArrayList<Task>();
        dao.createTable();
        nextTaskId = 1;
        initializeUI();
        loadTasksFromDB();
        refreshTaskList();
    }
    
    private void loadTasksFromDB() {
        taskList = dao.loadAllTasks();
        nextTaskId = dao.getMaxId() + 1;
    }
    
    private void initializeUI() {
        setTitle("TaskPulse - To-Do List Manager");
        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(BACKGROUND_COLOR);
        setLayout(new BorderLayout());
        
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("TaskPulse");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(51, 51, 51));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        taskCounterLabel = new JLabel("Total: 0 tasks | Completed: 0 tasks");
        taskCounterLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        taskCounterLabel.setForeground(new Color(128, 128, 128));
        taskCounterLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(taskCounterLabel);
        
        JButton addTaskButton = createStyledButton("Add New Task", BLUE_BUTTON, 140, 40);
        
        addTaskButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddTaskDialog();
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(addTaskButton);
        
        topPanel.add(titlePanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        taskListPanel = new JPanel();
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));
        taskListPanel.setBackground(BACKGROUND_COLOR);
        taskListPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        

        scrollPane = new JScrollPane(taskListPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null); // Remove default border
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling

        add(topPanel, BorderLayout.NORTH);   // Top panel at the top
        add(scrollPane, BorderLayout.CENTER); // Scroll pane in the center
    }
    

    private JButton createStyledButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        

        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        

        button.setPreferredSize(new Dimension(width, height));
        button.setMinimumSize(new Dimension(width, height));
        button.setMaximumSize(new Dimension(width, height));
        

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

        Task task3 = new Task(
            nextTaskId++,
            "Buy Notebooks",
            "Purchase notebooks and stationery for the new semester.",
            "Low",
            "10/12/2024"
        );
        task3.setCompleted(true);
        taskList.add(task3);
    }
    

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
                dao.updateTask(task);
                // Refresh the display to update visual feedback
                refreshTaskList();
            }
        });
        
        // Wrapper panel for checkbox (for better alignment)
        JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        checkboxPanel.setBackground(Color.WHITE);
        checkboxPanel.add(completeCheckbox);
        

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
        

        
        card.add(checkboxPanel, BorderLayout.WEST);
        card.add(detailsPanel, BorderLayout.CENTER);
        card.add(buttonsPanel, BorderLayout.EAST);
        
        return card;
    }
    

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
                dao.saveTask(newTask);
                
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
    

    private void showEditTaskDialog(Task task) {
        // Create a modal dialog
        JDialog dialog = new JDialog(this, "Edit Task", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        

        JLabel titleLabel = new JLabel("Task Title:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField titleField = new JTextField(task.getTitle(), 20);
        titleField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        titleField.setAlignmentX(Component.LEFT_ALIGNMENT);
        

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
        

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get values from the form fields
                String title = titleField.getText().trim();
                String description = descArea.getText().trim();
                String priority = (String) priorityCombo.getSelectedItem();
                String dueDate = dueDateField.getText().trim();
                

                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Please enter a task title.", 
                        "Validation Error", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                

                if (dueDate.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Please enter a due date.", 
                        "Validation Error", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                

                task.setTitle(title);
                task.setDescription(description);
                task.setPriority(priority);
                task.setDueDate(dueDate);
                dao.updateTask(task);
                
                dialog.dispose();
                refreshTaskList();
            }
        });
        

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
    

    private void deleteTask(Task task) {

        int response = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this task?\n\n\"" + task.getTitle() + "\"",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        

        if (response == JOptionPane.YES_OPTION) {
            int taskId = task.getId();
            taskList.remove(task);
            dao.deleteTaskById(taskId);
            refreshTaskList();
        }

    }
    

    public static void main(String[] args) {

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
