package clinicmanagementsystem;

// Class: Patient (Subclass يرث من Person ويمثل علاقة الـ Composition)
// المريض يرث الخصائص العامة من Person، ويحتوي داخله على كائن MedicalRecord (علاقة احتواء Composition)
public class Patient extends Person {
    private String ailment;           // الشكوى أو المرض الرئيسي
    private MedicalRecord medicalRecord; // Composition: يتم إنشاء وإدارة السجل الطبي مباشرة مع المريض

    // No-arg constructor
    public Patient() {
        super();
        this.ailment = "General Malaise";
        this.medicalRecord = new MedicalRecord(); // إنشاء الكائن الداخلي فوراً
    }

    // Parameterized constructor 1: بدون تفاصيل السجل الطبي
    public Patient(int id, String name, String phone, int age, String ailment) {
        super(id, name, phone, age);
        this.ailment = ailment;
        this.medicalRecord = new MedicalRecord("O+", "Preliminary Consultation", "2026-11-30");
    }

    // Parameterized constructor 2 (Overloading): مع تفاصيل السجل الطبي كاملة (Composition واضح)
    public Patient(int id, String name, String phone, int age, String ailment, String bloodGroup, String diagnosis, String date) {
        super(id, name, phone, age);
        this.ailment = ailment;
        // Composition: المريض ينشئ سجله الطبي داخلياً ومرتبط به طوال دورة حياته
        this.medicalRecord = new MedicalRecord(bloodGroup, diagnosis, date);
    }

    // Getters and Setters
    public String getAilment() {
        return ailment;
    }

    public void setAilment(String ailment) {
        this.ailment = ailment;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    // دالة لتعديل التشخيص في السجل الطبي الداخلي
    public void updateMedicalDiagnosis(String newDiagnosis, String date) {
        if (this.medicalRecord != null) {
            this.medicalRecord.setDiagnosis(newDiagnosis);
            this.medicalRecord.setRecordDate(date);
        }
    }

    // Overriding: تطبيق دالة عرض بيانات المريض وسجله الطبي
    @Override
    public void displayInfo() {
        System.out.println("[PATIENT] ID: " + id + " | " + name + " | Age: " + age + " | Main Ailment: " + ailment + " | Phone: " + phone);
        if (this.medicalRecord != null) {
            this.medicalRecord.showRecord();
        }
    }

    // Overriding: إعادة تعريف دالة toString
    @Override
    public String toString() {
        return super.toString() + ", Ailment: " + ailment + " [" + medicalRecord.toString() + "]";
    }
}
