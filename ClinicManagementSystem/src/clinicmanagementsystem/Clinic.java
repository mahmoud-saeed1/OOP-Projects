package clinicmanagementsystem;

// Class: Clinic (Aggregation Relationship - علاقة تجميع وتكوين مستقل)
// العيادة تحتوي على قائمة أطباء (Doctors). الأطباء كائنات مستقلة بذاتها، ويمكن إضافتهم وحذفهم دون تدمير كائن الطبيب
import java.util.ArrayList;

public class Clinic {
    private String clinicName;
    private String location;
    // Aggregation: العيادة تحتوي على مصفوفة أطباء، لكن الطبيب مستقل عن العيادة
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

    // No-arg constructor
    public Clinic() {
        this.clinicName = "El-Amal Medical Center";
        this.location = "Nasr City, Cairo";
        this.doctors = new ArrayList<Doctor>();
        this.appointments = new ArrayList<Appointment>();
    }

    // Parameterized constructor
    public Clinic(String clinicName, String location) {
        this.clinicName = clinicName;
        this.location = location;
        this.doctors = new ArrayList<Doctor>();
        this.appointments = new ArrayList<Appointment>();
    }

    // Getters and Setters
    public String getClinicName() {
        return clinicName;
    }

    public void setClinicName(String clinicName) {
        this.clinicName = clinicName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors;
    }

    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    // Aggregation Method: إضافة طبيب للعيادة (تجميع كائن موجود مسبقاً)
    public void addDoctor(Doctor doctor) {
        if (doctor != null) {
            this.doctors.add(doctor);
            System.out.println(">> Dr. " + doctor.getName() + " joined " + this.clinicName);
        }
    }

    // Aggregation Method: إزالة طبيب من العيادة (بدون حذف الطبيب نفسه من الذاكرة)
    public boolean removeDoctor(int doctorId) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId() == doctorId) {
                Doctor removedDoc = doctors.remove(i);
                System.out.println(">> Dr. " + removedDoc.getName() + " was removed from " + this.clinicName);
                return true;
            }
        }
        System.out.println(">> Doctor with ID " + doctorId + " not found in the clinic.");
        return false;
    }

    // تسجيل موعد كشف جديد
    public void scheduleAppointment(Appointment appointment) {
        if (appointment != null) {
            this.appointments.add(appointment);
            System.out.println(">> Appointment booked successfully in the system.");
        }
    }

    // عرض بيانات العيادة والأطباء المسجلين فيها
    public void showClinicDetails() {
        System.out.println("==================================================");
        System.out.println("Clinic: " + clinicName + " | Location: " + location);
        System.out.println("Available Doctors (" + doctors.size() + "):");
        for (int i = 0; i < doctors.size(); i++) {
            System.out.print("  " + (i + 1) + ". ");
            doctors.get(i).displayInfo();
        }
        System.out.println("Total Booked Appointments: " + appointments.size());
        System.out.println("==================================================");
    }
}
