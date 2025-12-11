import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Main application class for Doctor Appointment Management System
 * Provides a user-friendly interface to manage doctor appointments
 */
public class DoctorAppointmentApp extends JFrame {
    private List<Appointment> appointments;
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    
    // Input fields
    private JTextField patientNameField;
    private JTextField doctorNameField;
    private JTextField dateField;
    private JTextField timeField;
    private JTextField reasonField;
    
    // Status label
    private JLabel statusLabel;
    
    public DoctorAppointmentApp() {
        appointments = new ArrayList<>();
        initializeUI();
        addSampleData();
    }
    
    /**
     * Initialize the user interface
     */
    private void initializeUI() {
        setTitle("Doctor Appointment Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 900);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Create main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Add center area with split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setTopComponent(createTablePanel());
        splitPane.setBottomComponent(createFormPanel());
        splitPane.setDividerLocation(350);
        splitPane.setResizeWeight(0.5);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        // Add status bar
        mainPanel.add(createStatusBar(), BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    /**
     * Create header panel with title and instructions
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Doctor Appointment Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel instructionLabel = new JLabel("Manage your medical appointments efficiently");
        instructionLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        instructionLabel.setForeground(Color.WHITE);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(new Color(70, 130, 180));
        textPanel.add(titleLabel);
        textPanel.add(instructionLabel);
        
        headerPanel.add(textPanel, BorderLayout.WEST);
        return headerPanel;
    }
    
    /**
     * Create table panel to display appointments
     */
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBorder(BorderFactory.createTitledBorder("Scheduled Appointments"));
        
        // Create table with model
        String[] columnNames = {"ID", "Patient Name", "Doctor Name", "Date & Time", "Reason"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        appointmentTable = new JTable(tableModel);
        appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        appointmentTable.setRowHeight(25);
        appointmentTable.setFont(new Font("Arial", Font.PLAIN, 12));
        appointmentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Set column widths
        appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        appointmentTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        appointmentTable.getColumnModel().getColumn(4).setPreferredWidth(300);
        
        // Add scroll pane
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Add delete button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setBackground(new Color(220, 20, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.addActionListener(e -> deleteSelectedAppointment());
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(100, 149, 237));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.addActionListener(e -> refreshTable());
        
        JButton detailsButton = new JButton("View Details");
        detailsButton.setBackground(new Color(34, 139, 34));
        detailsButton.setForeground(Color.WHITE);
        detailsButton.addActionListener(e -> viewAppointmentDetails());
        
        buttonPanel.add(detailsButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);
        
        tablePanel.add(buttonPanel, BorderLayout.SOUTH);
        return tablePanel;
    }
    
    /**
     * Create form panel for adding new appointments
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new BorderLayout(10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Appointment"));
        
        // Create input fields panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Patient Name
        inputPanel.add(new JLabel("Patient Name:"));
        patientNameField = new JTextField();
        patientNameField.setFont(new Font("Arial", Font.PLAIN, 12));
        inputPanel.add(patientNameField);
        
        // Doctor Name
        inputPanel.add(new JLabel("Doctor Name:"));
        doctorNameField = new JTextField();
        doctorNameField.setFont(new Font("Arial", Font.PLAIN, 12));
        inputPanel.add(doctorNameField);
        
        // Date (YYYY-MM-DD format)
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        dateField.setFont(new Font("Arial", Font.PLAIN, 12));
        dateField.setText("2026-01-15");
        inputPanel.add(dateField);
        
        // Time (HH:MM format)
        inputPanel.add(new JLabel("Time (HH:MM):"));
        timeField = new JTextField();
        timeField.setFont(new Font("Arial", Font.PLAIN, 12));
        timeField.setText("10:00");
        inputPanel.add(timeField);
        
        // Reason
        inputPanel.add(new JLabel("Reason for Visit:"));
        reasonField = new JTextField();
        reasonField.setFont(new Font("Arial", Font.PLAIN, 12));
        inputPanel.add(reasonField);
        
        formPanel.add(inputPanel, BorderLayout.CENTER);
        
        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JButton addButton = new JButton("Add Appointment");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.setBackground(new Color(34, 139, 34));
        addButton.setForeground(Color.WHITE);
        addButton.setPreferredSize(new Dimension(150, 40));
        addButton.addActionListener(e -> addAppointment());
        
        JButton clearButton = new JButton("Clear Fields");
        clearButton.setFont(new Font("Arial", Font.BOLD, 12));
        clearButton.setBackground(new Color(100, 100, 100));
        clearButton.setForeground(Color.WHITE);
        clearButton.setPreferredSize(new Dimension(150, 40));
        clearButton.addActionListener(e -> clearFormFields());
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        return formPanel;
    }
    
    /**
     * Create status bar
     */
    private JPanel createStatusBar() {
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        statusPanel.add(statusLabel, BorderLayout.WEST);
        return statusPanel;
    }
    
    /**
     * Add a new appointment
     */
    private void addAppointment() {
        String patientName = patientNameField.getText().trim();
        String doctorName = doctorNameField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String reason = reasonField.getText().trim();
        
        // Validate input
        if (patientName.isEmpty() || doctorName.isEmpty() || date.isEmpty() 
                || time.isEmpty() || reason.isEmpty()) {
            showError("All fields are required. Please fill in all fields.");
            setStatus("Error: All fields required");
            return;
        }
        
        try {
            // Parse date and time
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime appointmentDateTime = LocalDateTime.parse(date + " " + time, formatter);
            
            // Check if appointment is in the future
            if (appointmentDateTime.isBefore(LocalDateTime.now())) {
                showError("Appointment date and time must be in the future.");
                setStatus("Error: Date/time must be in the future");
                return;
            }
            
            // Create and add appointment
            Appointment appointment = new Appointment(patientName, doctorName, appointmentDateTime, reason);
            appointments.add(appointment);
            
            // Refresh table and clear fields
            refreshTable();
            clearFormFields();
            
            showSuccess("Appointment added successfully!");
            setStatus("Appointment added for " + patientName);
            
        } catch (Exception ex) {
            showError("Invalid date or time format. Use YYYY-MM-DD and HH:MM format.");
            setStatus("Error: Invalid date/time format");
        }
    }
    
    /**
     * Delete selected appointment
     */
    private void deleteSelectedAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        
        if (selectedRow < 0) {
            showError("Please select an appointment to delete.");
            setStatus("Error: No appointment selected");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this appointment?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            Appointment appointmentToDelete = appointments.get(selectedRow);
            appointments.remove(selectedRow);
            refreshTable();
            showSuccess("Appointment deleted successfully!");
            setStatus("Appointment deleted");
        }
    }
    
    /**
     * View details of selected appointment
     */
    private void viewAppointmentDetails() {
        int selectedRow = appointmentTable.getSelectedRow();
        
        if (selectedRow < 0) {
            showError("Please select an appointment to view details.");
            setStatus("Error: No appointment selected");
            return;
        }
        
        Appointment appointment = appointments.get(selectedRow);
        String details = "Appointment Details\n\n" +
                "ID: " + appointment.getAppointmentId() + "\n" +
                "Patient Name: " + appointment.getPatientName() + "\n" +
                "Doctor Name: " + appointment.getDoctorName() + "\n" +
                "Date & Time: " + appointment.getFormattedDateTime() + "\n" +
                "Reason: " + appointment.getReason();
        
        JOptionPane.showMessageDialog(
                this,
                details,
                "Appointment Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Refresh the appointment table
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Appointment appointment : appointments) {
            Object[] row = {
                    appointment.getAppointmentId(),
                    appointment.getPatientName(),
                    appointment.getDoctorName(),
                    appointment.getFormattedDateTime(),
                    appointment.getReason()
            };
            tableModel.addRow(row);
        }
        setStatus("Table refreshed - " + appointments.size() + " appointment(s)");
    }
    
    /**
     * Clear form fields
     */
    private void clearFormFields() {
        patientNameField.setText("");
        doctorNameField.setText("");
        dateField.setText("2026-01-15");
        timeField.setText("10:00");
        reasonField.setText("");
    }
    
    /**
     * Show success message
     */
    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Show error message
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
    
    /**
     * Set status message
     */
    private void setStatus(String message) {
        statusLabel.setText(message);
    }
    
    /**
     * Add sample data for demonstration
     */
    private void addSampleData() {
        appointments.add(new Appointment(
                "John Smith",
                "Dr. Sarah Johnson",
                LocalDateTime.parse("2026-01-10 14:30", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                "Annual checkup"
        ));
        
        appointments.add(new Appointment(
                "Jane Doe",
                "Dr. Michael Chen",
                LocalDateTime.parse("2026-01-12 10:00", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                "Dental cleaning"
        ));
        
        appointments.add(new Appointment(
                "Robert Wilson",
                "Dr. Emily Brown",
                LocalDateTime.parse("2026-01-15 09:15", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                "Blood pressure check"
        ));
        
        appointments.add(new Appointment(
                "Maria Garcia",
                "Dr. James Taylor",
                LocalDateTime.parse("2026-01-18 15:45", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                "Eye examination"
        ));
        
        refreshTable();
        setStatus("Ready - " + appointments.size() + " sample appointment(s) loaded");
    }
    
    /**
     * Main method to start the application
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(DoctorAppointmentApp::new);
    }
}
