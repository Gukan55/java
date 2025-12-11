import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Model class representing a doctor appointment
 */
public class Appointment implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int idCounter = 1;
    
    private int appointmentId;
    private String patientName;
    private String doctorName;
    private LocalDateTime appointmentDateTime;
    private String reason;
    
    // Constructor
    public Appointment(String patientName, String doctorName, LocalDateTime appointmentDateTime, String reason) {
        this.appointmentId = idCounter++;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
    }
    
    // Getters and Setters
    public int getAppointmentId() {
        return appointmentId;
    }
    
    public String getPatientName() {
        return patientName;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public String getDoctorName() {
        return doctorName;
    }
    
    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }
    
    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }
    
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
    
    // Helper method to format date and time
    public String getFormattedDateTime() {
        if (appointmentDateTime != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            return appointmentDateTime.format(formatter);
        }
        return "";
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Patient: %s | Doctor: %s | Date/Time: %s | Reason: %s",
                appointmentId, patientName, doctorName, getFormattedDateTime(), reason);
    }
}
