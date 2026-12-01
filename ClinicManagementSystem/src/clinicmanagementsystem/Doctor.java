package clinicmanagementsystem;

// Class: Doctor (Subclass يرث من Person ويطبق Payable)
// يمثل الطبيب في العيادة، ومطبق فيه: الوراثة (Inheritance)، وإعادة التعريف (Overriding)، والتحميل الزائد (Overloading)
public class Doctor extends Person implements Payable {
    // حقول خاصة بالطبيب فقط
    private String specialization;
    private double consultationFee;

    // No-arg constructor
    public Doctor() {
        super(); // استدعاء مشيد الـ Parent
        this.specialization = "General";
        this.consultationFee = 100.0;
    }

    // Parameterized constructor (Overloading للمشيدات)
    public Doctor(int id, String name, String phone, int age, String specialization, double consultationFee) {
        super(id, name, phone, age); // تمرير البيانات الأساسية لكلاس Person
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    // Getters and Setters
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    // Overloading: دالة لحساب الكشف بدون خصم (تنفيذ الانترفيس Payable)
    @Override
    public double calculateFee() {
        return this.consultationFee;
    }

    // Overloading: دالة لحساب الكشف مع نسبة خصم للمرضى غير القادرين أو الطلاب
    public double calculateFee(double discountPercent) {
        if (discountPercent > 0 && discountPercent <= 100) {
            double discountAmount = this.consultationFee * (discountPercent / 100.0);
            return this.consultationFee - discountAmount;
        }
        return this.consultationFee;
    }

    // Overriding: تطبيق دالة طباعة الإيصال من الانترفيس Payable
    @Override
    public void printInvoice() {
        System.out.println("----- Consultation Receipt -----");
        System.out.println("Doctor: Dr. " + this.name);
        System.out.println("Specialization: " + this.specialization);
        System.out.println("Consultation Fee: " + this.consultationFee + " EGP");
        System.out.println("--------------------------------");
    }

    // Overriding: إعادة تعريف دالة displayInfo المجردة من كلاس Person
    @Override
    public void displayInfo() {
        System.out.println("[DOCTOR] ID: " + id + " | Dr. " + name + " | Specialization: " + specialization + " | Fee: " + consultationFee + " EGP | Phone: " + phone);
    }

    // Overriding: إعادة تعريف دالة toString
    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Fee: " + consultationFee + " EGP";
    }
}
