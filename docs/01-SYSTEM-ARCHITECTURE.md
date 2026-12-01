# 🏥 معماريّة وهيكلية نظام إدارة العيادة (System Architecture)

> **المادة:** برمجة كائنية التوجه (Object-Oriented Programming - CS206)  
> **البيئة المعتمدة:** NetBeans 8.2 / JDK 8  
> **الدرجة المستهدفة:** 20/20 + 2 درجات بونص (Full Mark + Bonus)  

---

## 📌 1. نظرة عامة على المشروع (Project Overview)

تم تصميم وتطوير **نظام إدارة العيادة وحجوزات المرضى (Clinic Management & Appointment System)** كبرنامج كونسول متكامل بلغة جافا، يطبق كافة مبادئ الـ OOP المطلوبة في شيتات المعمل والسكاشن، بدون أي تعقيد برمجي غير مبرر، ليعكس أسلوب طالب جامعي متمكن وفاهم لأدق تفاصيل المنهج.

---

## 📊 2. جدول مطابقة متطلبات الكلية وتوزيع الدرجات

| م | متطلب المشروع (من الـ Rubric الرسمي) | مكان التطبيق في المشروع | الدرجة المستحقة |
|---|---|---|---|
| **1** | **6 كلاسات على الأقل (At least 6 classes)** | تم بناء 8 كلاسات وانترفيس: `Person`, `Doctor`, `Patient`, `MedicalRecord`, `Appointment`, `Clinic`, `Payable`, `Main` | **3 / 3** |
| **2** | **الوراثة (Inheritance)** | كلاس `Doctor` وكلاس `Patient` يرثان من `Person` باستخدام كلمة `extends` واستدعاء `super()` | **2 / 2** |
| **3** | **Overloading & Overriding** | - Overloading: مشيدات متعددة ودوال `calculateFee()` بباراميترز مختلفة.<br>- Overriding: إعادة تعريف `displayInfo()`, `toString()`, `printInvoice()` | **2 / 2** |
| **4** | **العلاقات (Association, Aggregation, Composition)** | - **Association:** كلاس `Appointment` يربط الطبيب والمريض.<br>- **Aggregation:** كلاس `Clinic` يجمع أطباء مستقلين.<br>- **Composition:** كلاس `Patient` يحتوي سجله الطبي `MedicalRecord`. | **3 / 3** |
| **5** | **كلاس التشغيل (Main Class)** | كلاس `Main.java` مع منيو كونسول تفاعلي وبيانات أولية لتجربة كل الخصائص | **1 / 1** |
| **6** | **خوارزمية البحث (Manual Searching)** | خوارزمية **Linear Search** مكتوبة يدوياً بدون أي دوال جاهزة (شيت 2) | **1 / 1** |
| **7** | **خوارزمية الترتيب (Manual Sorting)** | خوارزمية **Selection Sort** مكتوبة يدوياً بحلقات تكرار وتبديل (شيت 3) | **1 / 1** |
| **8** | **المناقشة والشفوي (Discussion & Viva)** | تغطية شاملة في ملف `03-VIVA-DEFENSE-PREPARATION.md` | **7 / 7** |
| **⭐** | **كلاس مجرد أو انترفيس (Bonus)** | - كلاس مجرد: `abstract class Person`<br>- انترفيس: `interface Payable` | **+2 بونص** |
| **المجموع** | **الدرجة الكاملة مع البونص** | **100% متطابق مع متطلبات المعمل والدكتورة** | **22 / 20** |

---

## 🧩 3. تفاصيل الكلاسات ومسؤولياتها (Class Breakdown)

1. **`Payable.java` (Interface - Bonus):**
   - واجهة برمجية تمثل أي كائن في المنظومة يتم إصدار فاتورة أو إيصال دفع له.
   - الدوال: `calculateFee()`, `printInvoice()`.

2. **`Person.java` (Abstract Class - Superclass & Bonus):**
   - الكلاس الأب المجرد لجميع الأشخاص داخل المنظومة الطبية.
   - الخصائص: `id`, `name`, `phone`, `age`.
   - دالة مجردة إجبارية: `public abstract void displayInfo();`.

3. **`Doctor.java` (Subclass of Person & Implements Payable):**
   - يمثل الطبيب، يرث من `Person` ويطبق `Payable`.
   - الخصائص الإضافية: `specialization`, `consultationFee`.
   - الدوال: `calculateFee()` (بدون خصم)، `calculateFee(double discount)` (مع خصم)، `printInvoice()`, `displayInfo()`.

4. **`MedicalRecord.java` (Component Class):**
   - يمثل السجل الطبي والتشخيص وزمرة الدم، ويمثل الجزء الداخلي في علاقة الـ Composition مع المريض.
   - الخصائص: `bloodGroup`, `diagnosis`, `recordDate`.

5. **`Patient.java` (Subclass of Person - Composition Holder):**
   - يمثل المريض، يرث من `Person`.
   - الخصائص الإضافية: `ailment`, وكائن داخلي `medicalRecord` ينشأ ويدار كلياً داخل المريض.

6. **`Appointment.java` (Association Class):**
   - يمثل موعد الكشف والحجز الطبي.
   - يربط كائن `Patient` مع كائن `Doctor` في تاريخ محدد وبقيمة كشف محددة.

7. **`Clinic.java` (Aggregation Class):**
   - يمثل العيادة الطبية.
   - يحتوي على مصفوفة أطباء `ArrayList<Doctor>` (الأطباء مستقلون عن العيادة)، ومصفوفة حجوزات `ArrayList<Appointment>`.

8. **`Main.java` (Controller & Presentation):**
   - يحتوي على دالة `main` والقائمة النصية، وبيانات واقعية جاهزة للتجربة، وتنفيذ خوارزميات الـ Linear Search والـ Selection Sort.

---

## 📐 4. مخطط العلاقات بين الكلاسات (Class Diagram)

```mermaid
classDiagram
    direction TB

    class Payable {
        <<interface>>
        +calculateFee() double
        +printInvoice() void
    }

    class Person {
        <<abstract>>
        #id: int
        #name: String
        #phone: String
        #age: int
        +displayInfo()* void
        +toString() String
    }

    class Doctor {
        -specialization: String
        -consultationFee: double
        +calculateFee() double
        +calculateFee(discount: double) double
        +printInvoice() void
        +displayInfo() void
    }

    class Patient {
        -ailment: String
        -medicalRecord: MedicalRecord
        +updateMedicalDiagnosis(diag, date) void
        +displayInfo() void
    }

    class MedicalRecord {
        -bloodGroup: String
        -diagnosis: String
        -recordDate: String
        +showRecord() void
    }

    class Appointment {
        -appointmentId: int
        -patient: Patient
        -doctor: Doctor
        -appointmentDate: String
        -fee: double
        +showAppointmentDetails() void
    }

    class Clinic {
        -clinicName: String
        -location: String
        -doctors: ArrayList~Doctor~
        -appointments: ArrayList~Appointment~
        +addDoctor(Doctor) void
        +removeDoctor(int) boolean
        +scheduleAppointment(Appointment) void
        +showClinicDetails() void
    }

    Person <|-- Doctor : Inheritance
    Person <|-- Patient : Inheritance
    Payable <|.. Doctor : Implements
    Patient *-- MedicalRecord : Composition (1 to 1)
    Appointment o-- Patient : Association
    Appointment o-- Doctor : Association
    Clinic o-- Doctor : Aggregation (1 to Many)
    Clinic *-- Appointment : Contains
```
