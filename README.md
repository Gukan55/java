# Doctor Appointment Management System

A fully functional Java Swing desktop application for managing doctor appointments with a clean, intuitive interface.

## Features

✅ **Add Appointments** - Schedule new appointments with patient details, doctor name, date/time, and visit reason
✅ **View Appointments** - Display all scheduled appointments in an organized table format
✅ **Delete Appointments** - Remove appointments with confirmation dialog
✅ **View Details** - Click to see complete appointment information
✅ **Input Validation** - Ensures all required fields are filled and dates are valid
✅ **Status Bar** - Real-time feedback on user actions
✅ **Sample Data** - Pre-loaded with 4 sample appointments for demonstration
✅ **Intuitive UI** - Clean layout with logical grouping and professional styling

## Application Structure

### Core Classes

**Appointment.java**
- Model class representing a single appointment
- Fields: appointmentId, patientName, doctorName, appointmentDateTime, reason
- Methods: Getters/setters, formatted date/time display

**DoctorAppointmentApp.java**
- Main application class extending JFrame
- Handles all UI components and user interactions
- Manages appointment data in-memory using ArrayList
- Features split panel layout for table and form

## Requirements

- **Java Development Kit (JDK)** 8 or higher
- **No external dependencies** - Uses only core Java Swing libraries

## Installation & Setup

### Option 1: Compile and Run Manually

1. Navigate to the `src` directory:
   ```
   cd src
   ```

2. Compile the Java files:
   ```
   javac Appointment.java DoctorAppointmentApp.java
   ```

3. Run the application:
   ```
   java DoctorAppointmentApp
   ```

### Option 2: Use the Batch Script (Windows)

Simply double-click `run.bat` to automatically compile and run the application.

### Option 3: Use the Batch Script (Linux/Mac)

Run `run.sh` to automatically compile and run the application.

## Usage Guide

### Adding an Appointment

1. Fill in all required fields in the form:
   - **Patient Name**: Name of the patient
   - **Doctor Name**: Name of the doctor
   - **Date**: Format YYYY-MM-DD (e.g., 2025-12-25)
   - **Time**: Format HH:MM in 24-hour format (e.g., 14:30)
   - **Reason for Visit**: Brief description of the appointment reason

2. Click **"Add Appointment"** button
3. The appointment will appear in the table above
4. A confirmation message will be displayed

### Viewing Appointments

- All appointments are displayed in the table in the upper section
- Columns show: ID, Patient Name, Doctor Name, Date & Time, and Reason
- Click on any appointment row to select it

### Viewing Details

1. Select an appointment from the table
2. Click **"View Details"** button
3. A dialog box will display complete appointment information

### Deleting Appointments

1. Select an appointment from the table
2. Click **"Delete Selected"** button
3. Confirm the deletion in the popup dialog
4. The appointment will be removed from the list

### Other Features

- **Refresh**: Click to refresh the appointment table
- **Clear Fields**: Click to clear the form input fields
- **Status Bar**: Shows the current status and action feedback

## Date and Time Format

- **Date Format**: YYYY-MM-DD (e.g., 2025-12-25)
  - Year (4 digits), Month (2 digits), Day (2 digits)
- **Time Format**: HH:MM (e.g., 14:30)
  - Hour (2 digits, 24-hour format), Minutes (2 digits)

### Valid Examples:
- Date: 2025-12-25, Time: 14:30 → December 25, 2025 at 2:30 PM
- Date: 2026-01-01, Time: 09:00 → January 1, 2026 at 9:00 AM

## Input Validation

The application validates:
- ✓ All fields must be filled before saving
- ✓ Date format must be YYYY-MM-DD
- ✓ Time format must be HH:MM
- ✓ Appointment date/time must be in the future
- ✓ Requires confirmation before deletion

## Sample Appointments

The application comes pre-loaded with 4 sample appointments:
1. John Smith with Dr. Sarah Johnson - December 10, 2025, 2:30 PM (Annual checkup)
2. Jane Doe with Dr. Michael Chen - December 12, 2025, 10:00 AM (Dental cleaning)
3. Robert Wilson with Dr. Emily Brown - December 15, 2025, 9:15 AM (Blood pressure check)
4. Maria Garcia with Dr. James Taylor - December 18, 2025, 3:45 PM (Eye examination)

## UI Components

### Top Section
- **Header Panel**: Application title and description with professional blue background
- **Table View**: Displays all appointments with sortable columns and scrollbar

### Middle Section
- **Form Panel**: Input fields for creating new appointments with labeled inputs
- **Action Buttons**: 
  - Add Appointment (Green)
  - Clear Fields (Gray)
  - Delete Selected (Red)
  - View Details (Green)
  - Refresh (Blue)

### Bottom Section
- **Status Bar**: Real-time status updates and feedback messages

## Data Storage

- Appointments are stored in-memory using an `ArrayList<Appointment>`
- Data persists during the application session
- Closing the application will lose all data (no database persistence)

## Color Scheme

- **Header**: Steel Blue (#4682B4)
- **Add Button**: Forest Green (#228B22)
- **Delete Button**: Crimson (#DC143C)
- **Refresh Button**: Cornflower Blue (#6495ED)
- **Clear Button**: Gray (#646464)

## Error Handling

The application provides clear error messages for:
- Missing or empty fields
- Invalid date/time format
- Appointments in the past
- No appointment selected for deletion/details
- Other validation errors

## Future Enhancement Ideas

- Persistent data storage (database or file-based)
- Appointment editing functionality
- Appointment search and filtering
- Email reminders for upcoming appointments
- Doctor availability calendar view
- Patient medical history integration
- Export appointments to PDF or Excel

## License

This is a standalone educational application. Feel free to modify and distribute as needed.

## Support

For issues or questions:
1. Verify Java is installed: `java -version`
2. Ensure you're in the correct directory before running commands
3. Use the correct date and time formats (YYYY-MM-DD and HH:MM)
4. Check the status bar for error messages

---

**Enjoy managing your doctor appointments efficiently!**
