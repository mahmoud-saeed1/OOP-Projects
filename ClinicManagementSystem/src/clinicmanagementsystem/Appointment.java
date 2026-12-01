package clinicmanagementsystem;

// Class: Appointment (Association Relationship - علاقة مشاركة وارتباط)
// يربط بين كائن الطبيب (Doctor) وكائن المريض (Patient) لحجز ميعاد كشف في العيادة
public class Appointment {
    private int appointmentId;
    private Patient patient; // مرجع لكائن المريض (Association)
    private Doctor doctor;   // مرجع لكائن الطبيب (Association)
    private String appointmentDate;
    private double fee;
    private boolean isConfirmed;

    // No-arg constructor
    public Appointment() {
        this.appointmentId = 0;
        this.patient = null;
        this.doctor = null;
        this.appointmentDate = "N/A";
        this.fee = 0.0;
        this.isConfirmed = false;
    }

    // Parameterized constructor (Overloading)
    public Appointment(int appointmentId, Patient patient, Doctor doctor, String appointmentDate) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        // حساب الرسوم المبدئية من كشف الطبيب
        if (doctor != null) {
            this.fee = doctor.calculateFee();
        } else {
            this.fee = 0.0;
        }
        this.isConfirmed = true;
    }

    // Parameterized constructor with discount (Overloading)
    public Appointment(int appointmentId, Patient patient, Doctor doctor, String appointmentDate, double discountPercent) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        if (doctor != null) {
            this.fee = doctor.calculateFee(discountPercent);
        } else {
            this.fee = 0.0;
        }
        this.isConfirmed = true;
    }

    // Getters and Setters
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }

    // دالة لعرض تفاصيل حجز الموعد كاملاً
    public void showAppointmentDetails() {
        System.out.println("==================================================");
        System.out.println("Booking Ref #" + appointmentId + " | Date: " + appointmentDate);
        if (patient != null) {
            System.out.println("Patient: " + patient.getName() + " (ID: " + patient.getId() + ")");
        }
        if (doctor != null) {
            System.out.println("Doctor: Dr. " + doctor.getName() + " [" + doctor.getSpecialization() + "]");
        }
        System.out.println("Total Amount: " + fee + " EGP | Status: " + (isConfirmed ? "Confirmed" : "Pending"));
        System.out.println("==================================================");
    }

    @Override
    public String toString() {
        return "Appt #" + appointmentId + " on " + appointmentDate + " [Patient: " + 
               (patient != null ? patient.getName() : "None") + ", Doctor: Dr. " + 
               (doctor != null ? doctor.getName() : "None") + ", Fee: " + fee + " EGP]";
    }
}
