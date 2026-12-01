package clinicmanagementsystem;

// Class: MedicalRecord (Part of Composition - جزء لا يتجزأ من المريض)
// السجل الطبي لا يمكن أن يتواجد بمفرده في النظام دون مريض يملكه، مما يمثل علاقة الـ Composition بدقة
public class MedicalRecord {
    private String bloodGroup;
    private String diagnosis;
    private String recordDate;

    // No-arg constructor
    public MedicalRecord() {
        this.bloodGroup = "Unknown";
        this.diagnosis = "Routine Checkup";
        this.recordDate = "2026-11-30";
    }

    // Parameterized constructor
    public MedicalRecord(String bloodGroup, String diagnosis, String recordDate) {
        this.bloodGroup = bloodGroup;
        this.diagnosis = diagnosis;
        this.recordDate = recordDate;
    }

    // Getters and Setters
    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(String recordDate) {
        this.recordDate = recordDate;
    }

    // دالة لعرض تفاصيل السجل الطبي
    public void showRecord() {
        System.out.println("   * [Medical File] Blood Group: " + bloodGroup + " | Diagnosis: " + diagnosis + " | Date: " + recordDate);
    }

    @Override
    public String toString() {
        return "Blood: " + bloodGroup + ", Diagnosis: " + diagnosis + ", Date: " + recordDate;
    }
}
