package clinicmanagementsystem;

// Main.java: نقطة الانطلاق الرئيسية لتشغيل المشروع (Main Class / Console Menu)
// يحتوي على المنظومة التفاعلية الكاملة والخوارزميات اليدوية (Searching & Sorting)
// متوافق تماماً مع NetBeans 8.2 و JDK 8 بدون أي إضافات معقدة

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // مصفوفات الكائنات لتخزين البيانات أثناء تشغيل البرنامج
    private static Clinic myClinic;
    private static ArrayList<Patient> patientList = new ArrayList<Patient>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // تجهيز بيانات تجريبية مبدئية (Sample Data) لتسهيل الاختبار الفوري أثناء المناقشة
        initializeSampleData();

        int choice = 0;

        // الحلقة التكرارية لعرض القائمة الرئيسية (Console Menu)
        do {
            System.out.println("\n==================================================");
            System.out.println("   CLINIC MANAGEMENT & APPOINTMENT SYSTEM     ");
            System.out.println("==================================================");
            System.out.println("1. View Clinic Details & Doctors (Aggregation Demo)");
            System.out.println("2. View All Patients & Records (Composition Demo)");
            System.out.println("3. Register New Patient");
            System.out.println("4. Book an Appointment (Association Demo)");
            System.out.println("5. Search Patient by ID (Manual Linear Search)");
            System.out.println("6. Sort Patients by Age (Manual Selection Sort)");
            System.out.println("7. Sort Doctors by Fee (Manual Selection Sort)");
            System.out.println("8. Test Polymorphism & Interface (Payable Demo)");
            System.out.println("9. Exit System");
            System.out.println("--------------------------------------------------");
            System.out.print("Enter your choice (1-9): ");

            // قراءة اختيار المستخدم والتحقق من صحة المدخلات
            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine(); // تفريغ سطر الإدخال
            } else {
                System.out.println(">> Invalid input! Please enter a valid number.");
                input.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    // عرض بيانات العيادة والأطباء (تطبيق الـ Aggregation)
                    System.out.println("\n--- [1] CLINIC & REGISTERED DOCTORS ---");
                    myClinic.showClinicDetails();
                    break;

                case 2:
                    // عرض بيانات المرضى وسجلاتهم الطبية (تطبيق الـ Composition)
                    System.out.println("\n--- [2] ALL REGISTERED PATIENTS ---");
                    if (patientList.isEmpty()) {
                        System.out.println(">> No patients found in the system.");
                    } else {
                        for (int i = 0; i < patientList.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            patientList.get(i).displayInfo();
                        }
                    }
                    break;

                case 3:
                    // تسجيل مريض جديد من خلال شاشة الكونسول
                    System.out.println("\n--- [3] REGISTER NEW PATIENT ---");
                    System.out.print("Enter Patient ID (e.g. 105): ");
                    int newId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String newPhone = input.nextLine();

                    System.out.print("Enter Age: ");
                    int newAge = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Primary Ailment / Symptoms: ");
                    String newAilment = input.nextLine();

                    System.out.print("Enter Blood Group (e.g. A+, O-, B+): ");
                    String newBlood = input.nextLine();

                    System.out.print("Enter Initial Diagnosis: ");
                    String newDiag = input.nextLine();

                    // إنشاء مريض جديد مع سجله الطبي (تطبيق Composition)
                    Patient newPatient = new Patient(newId, newName, newPhone, newAge, newAilment, newBlood, newDiag, "2026-11-30");
                    patientList.add(newPatient);
                    System.out.println(">> Patient " + newName + " added successfully with ID: " + newId);
                    break;

                case 4:
                    // حجز موعد كشف وربط المريض بالطبيب (تطبيق الـ Association)
                    System.out.println("\n--- [4] BOOK AN APPOINTMENT ---");
                    System.out.print("Enter Patient ID: ");
                    int pId = input.nextInt();
                    input.nextLine();

                    // البحث عن المريض أولاً
                    int patientIndex = linearSearchPatient(patientList, pId);
                    if (patientIndex == -1) {
                        System.out.println(">> Patient not found! Please register the patient first.");
                        break;
                    }
                    Patient selectedPatient = patientList.get(patientIndex);

                    // اختيار الطبيب المتاح
                    ArrayList<Doctor> docs = myClinic.getDoctors();
                    System.out.println("Available Doctors:");
                    for (int i = 0; i < docs.size(); i++) {
                        System.out.println((i + 1) + ". Dr. " + docs.get(i).getName() + " [" + docs.get(i).getSpecialization() + "] - Fee: " + docs.get(i).getConsultationFee() + " EGP");
                    }
                    System.out.print("Select Doctor number (1-" + docs.size() + "): ");
                    int docChoice = input.nextInt();
                    input.nextLine();

                    if (docChoice < 1 || docChoice > docs.size()) {
                        System.out.println(">> Invalid doctor selection.");
                        break;
                    }
                    Doctor selectedDoctor = docs.get(docChoice - 1);

                    System.out.print("Enter Appointment Date (e.g. 2026-12-05): ");
                    String appDate = input.nextLine();

                    System.out.print("Apply Student/Elderly Discount % (Enter 0 for none): ");
                    double discount = input.nextDouble();
                    input.nextLine();

                    // توليد رقم حجز عشوائي
                    int appRef = 2000 + myClinic.getAppointments().size() + 1;
                    Appointment newApp = new Appointment(appRef, selectedPatient, selectedDoctor, appDate, discount);
                    myClinic.scheduleAppointment(newApp);

                    System.out.println("\n>> Appointment Booked Successfully!");
                    newApp.showAppointmentDetails();
                    break;

                case 5:
                    // خوارزمية البحث الخطي اليدوية (Linear Search)
                    System.out.println("\n--- [5] MANUAL LINEAR SEARCH (Sheet 2) ---");
                    System.out.print("Enter Patient ID to search for: ");
                    int searchId = input.nextInt();
                    input.nextLine();

                    int foundIdx = linearSearchPatient(patientList, searchId);
                    if (foundIdx != -1) {
                        System.out.println(">> [SUCCESS] Patient found at position (Index " + foundIdx + "):");
                        patientList.get(foundIdx).displayInfo();
                    } else {
                        System.out.println(">> [NOT FOUND] No patient matches ID: " + searchId);
                    }
                    break;

                case 6:
                    // خوارزمية الترتيب اليدوية (Selection Sort للمرضى حسب العمر)
                    System.out.println("\n--- [6] MANUAL SELECTION SORT: PATIENTS BY AGE (Sheet 3) ---");
                    System.out.println("Patients list BEFORE sorting:");
                    for (int i = 0; i < patientList.size(); i++) {
                        System.out.println("  - " + patientList.get(i).getName() + " (Age: " + patientList.get(i).getAge() + ")");
                    }

                    // استدعاء خوارزمية الترتيب اليدوية
                    selectionSortPatientsByAge(patientList);

                    System.out.println("\nPatients list AFTER ascending Selection Sort by Age:");
                    for (int i = 0; i < patientList.size(); i++) {
                        System.out.println("  - " + patientList.get(i).getName() + " (Age: " + patientList.get(i).getAge() + ")");
                    }
                    break;

                case 7:
                    // خوارزمية الترتيب اليدوية (Selection Sort للأطباء حسب سعر الكشف)
                    System.out.println("\n--- [7] MANUAL SELECTION SORT: DOCTORS BY CONSULTATION FEE ---");
                    ArrayList<Doctor> clinicDocs = myClinic.getDoctors();
                    System.out.println("Doctors list BEFORE sorting:");
                    for (int i = 0; i < clinicDocs.size(); i++) {
                        System.out.println("  - Dr. " + clinicDocs.get(i).getName() + " | Fee: " + clinicDocs.get(i).getConsultationFee() + " EGP");
                    }

                    // استدعاء الترتيب اليدوي
                    selectionSortDoctorsByFee(clinicDocs);

                    System.out.println("\nDoctors list AFTER ascending Selection Sort by Fee:");
                    for (int i = 0; i < clinicDocs.size(); i++) {
                        System.out.println("  - Dr. " + clinicDocs.get(i).getName() + " | Fee: " + clinicDocs.get(i).getConsultationFee() + " EGP");
                    }
                    break;

                case 8:
                    // اختبار مبادئ الـ Polymorphism والانترفيس Payable (Bonus)
                    System.out.println("\n--- [8] POLYMORPHISM & INTERFACE DEMO ---");
                    System.out.println("Demonstrating Interface Payable on Doctor objects:");
                    for (int i = 0; i < myClinic.getDoctors().size(); i++) {
                        Payable p = myClinic.getDoctors().get(i); // Polymorphic reference
                        p.printInvoice();
                    }
                    break;

                case 9:
                    System.out.println("\n>> Thank you for using Clinic Management System. Goodbye!");
                    break;

                default:
                    System.out.println(">> Please enter a valid option between 1 and 9.");
            }

        } while (choice != 9);

        input.close();
    }

    // =========================================================================
    // خوارزميات العملي المطلوبة يدوياً في الامتحان والتقييم (Searching & Sorting)
    // =========================================================================

    /**
     * خوارزمية البحث الخطي اليدوية (Linear Search) - مأخوذة مباشرة من شيت 2
     * تبحث عن كائن المريض بواسطة الـ ID وترجع رقم المكان (index) أو -1 إن لم يوجد
     */
    public static int linearSearchPatient(ArrayList<Patient> list, int targetId) {
        // حلقة تكرار بسيطة تلف على كل عناصر المصفوفة سطر بسطر
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == targetId) {
                return i; // وجدنا العنصر ونعيد رقم موقعه
            }
        }
        return -1; // العنصر غير موجود في المصفوفة
    }

    /**
     * خوارزمية الترتيب اليدوية (Selection Sort) للمرضى حسب العمر - مأخوذة مباشرة من شيت 3
     * تبحث عن أصغر عمر وتبدله مع العنصر في الموضع الحالي
     */
    public static void selectionSortPatientsByAge(ArrayList<Patient> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            // نفترض أن العنصر الحالي هو الأصغر
            int minIndex = i;

            // نلف على باقي المصفوفة للبحث عن أصغر عنصر فعلي
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getAge() < list.get(minIndex).getAge()) {
                    minIndex = j; // تحديث موقع أصغر عنصر
                }
            }

            // عملية التبديل (Swap) باستخدام متغير وسيط مؤقت temp
            if (minIndex != i) {
                Patient temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }

    /**
     * خوارزمية الترتيب اليدوية (Selection Sort) للأطباء حسب رسوم الكشف تصاعدياً
     */
    public static void selectionSortDoctorsByFee(ArrayList<Doctor> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getConsultationFee() < list.get(minIndex).getConsultationFee()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Doctor temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }

    /**
     * دالة لتجهيز بيانات أولية واقعية داخل النظام لتشغيل واختبار البرنامج بدون إدخال يدوي طويل
     */
    private static void initializeSampleData() {
        // إنشاء العيادة الطبية (Aggregation)
        myClinic = new Clinic("El-Amal Specialized Healthcare Center", "15 Nasr Road, Nasr City, Cairo");

        // إنشاء 3 أطباء بتخصصات ورسوم مختلفة
        Doctor d1 = new Doctor(1, "Ahmed Mostafa", "01011223344", 45, "Cardiology", 350.0);
        Doctor d2 = new Doctor(2, "Mona El-Sayed", "01122334455", 38, "Pediatrics", 250.0);
        Doctor d3 = new Doctor(3, "Tarek Hassan", "01233445566", 50, "Orthopedics", 400.0);

        // إضافة الأطباء للعيادة (تطبيق Aggregation)
        myClinic.addDoctor(d1);
        myClinic.addDoctor(d2);
        myClinic.addDoctor(d3);

        // إنشاء 4 مرضى مع سجلاتهم الطبية (تطبيق Composition)
        Patient p1 = new Patient(101, "Youssef Ibrahim", "01099887766", 28, "Chest Pain", "A+", "Mild Angina", "2026-11-20");
        Patient p2 = new Patient(102, "Sara Mohamed", "01188776655", 19, "Severe Migraine", "O+", "Tension Headache", "2026-11-22");
        Patient p3 = new Patient(103, "Omar Khaled", "01277665544", 52, "Knee Joint Pain", "B+", "Early Osteoarthritis", "2026-11-25");
        Patient p4 = new Patient(104, "Mariam Ali", "01566554433", 8, "Seasonal Allergy", "AB+", "Allergic Rhinitis", "2026-11-28");

        patientList.add(p1);
        patientList.add(p2);
        patientList.add(p3);
        patientList.add(p4);

        // حجز موعدين مسبقين (تطبيق Association)
        Appointment app1 = new Appointment(1001, p1, d1, "2026-12-01");
        Appointment app2 = new Appointment(1002, p3, d3, "2026-12-02", 10.0); // مع خصم 10%

        myClinic.scheduleAppointment(app1);
        myClinic.scheduleAppointment(app2);
    }
}
