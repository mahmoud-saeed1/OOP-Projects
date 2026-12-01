# 🔍 شرح السنتكس والأكواد سطر بسطر (Syntax & Code Walkthrough)

دليلك الشامل لفهم كل سطر كود داخل المشروع ولماذا تم اختياره بهذه الطريقة، حتى تكون واثقاً ومستعداً تماماً أثناء مراجعة الكود مع الدكتورة أو المعيد.

---

## 1. كلاس `Person.java` (الكلاس الأب والـ Abstract Class)

### أ. لماذا وضعنا كلمة `abstract`؟
```java
public abstract class Person {
```
- **السبب:** وضعنا `abstract` لكي نمنع أي شخص من إنشاء كائن عام ومبهم اسمه "شخص" (`new Person()`) لأن أي شخص في العيادة هو إما طبيب `Doctor` أو مريض `Patient`.
- **درجات البونص:** هذا المتطلب يحقق شرط البونص الإضافي (درجتان) المنصوص عليه في معايير المشروع.

### ب. لماذا استخدمنا محدد الوصول `protected` للمتغيرات؟
```java
protected int id;
protected String name;
protected String phone;
protected int age;
```
- **السبب:** استخدمنا `protected` بدلاً من `private` لكي تتمكن الكلاسات التي ترث منه (`Doctor` و `Patient`) من قراءة وتعديل هذه المتغيرات مباشرة داخلها دون الحاجة لاستدعاء getters/setters في كل سطر، وفي نفس الوقت تظل محمية ومغلقة عن أي كلاس خارجي غريب.

### ج. ما هي الدالة المجردة (Abstract Method)؟
```java
public abstract void displayInfo();
```
- **السبب:** هي دالة بدون جسم `{ }` (تنتهي بفاصلة منقوطة `;`). الهدف منها هو إجبار كل كلاس فرعي على كتابة طريقته الخاصة في عرض بياناته. الطبيب سيعرض تخصصه ورسوم كشفه، بينما المريض سيعرض شكواه وسجله الطبي.

---

## 2. كلاس `Doctor.java` (الوراثة والـ Overloading والـ Overriding)

### أ. كيف تم تطبيق الوراثة (Inheritance)؟
```java
public class Doctor extends Person implements Payable {
```
- الكلمة المحجوزة `extends` تعني أن الطبيب أخذ كل صفات الأب `Person` (الاسم، والـ ID، ورقم الهاتف، والعمر).
- الكلمة المحجوزة `implements` تعني أن الطبيب يلتزم بتطبيق الدوال المكتوبة في الانترفيس `Payable`.

### ب. استدعاء مشيد الأب بواسطة `super()`:
```java
public Doctor(int id, String name, String phone, int age, String specialization, double consultationFee) {
    super(id, name, phone, age); // استدعاء مشيد Person
    this.specialization = specialization;
    this.consultationFee = consultationFee;
}
```
- دالة `super(...)` وظيفتها تمرير المتغيرات العامة لمشيد الكلاس الأب لتهيئتها أولاً، ثم يقوم مشيد `Doctor` بتهيئة المتغيرات الخاصة به فقط (`specialization`, `consultationFee`).

### ج. التحميل الزائد (Method Overloading):
لاحظ وجود نسختين من نفس الدالة بنفس الاسم لكن باختلاف المعاملات (Parameters):
```java
// النسخة 1: بدون باراميترز (تحسب الكشف الكامل)
public double calculateFee() {
    return this.consultationFee;
}

// النسخة 2: تأخذ نسبة خصم وتطرحها من السعر
public double calculateFee(double discountPercent) {
    if (discountPercent > 0 && discountPercent <= 100) {
        double discountAmount = this.consultationFee * (discountPercent / 100.0);
        return this.consultationFee - discountAmount;
    }
    return this.consultationFee;
}
```

### د. إعادة التعريف (Method Overriding):
```java
@Override
public void displayInfo() {
    System.out.println("[DOCTOR] ID: " + id + " | Dr. " + name + ...);
}
```
- كتبنا `@Override` لأننا قمنا بإعادة كتابة الدالة المجردة الموروثة من كلاس `Person` لتطبع خصائص الطبيب بأسلوبه الخاص.

---

## 3. كلاس `Patient.java` و `MedicalRecord.java` (علاقة الـ Composition)

### ما هو الدليل البرمجي القاطع على أن العلاقة هنا هي Composition وليست علاقة أخرى؟
```java
public class Patient extends Person {
    private String ailment;
    private MedicalRecord medicalRecord; // المتغير الذي يمثل الجزء من الكل

    public Patient(int id, String name, String phone, int age, String ailment, String bloodGroup, String diagnosis, String date) {
        super(id, name, phone, age);
        this.ailment = ailment;
        // هنا تم إنشاء كائن السجل الطبي بالداخل مباشرة (Lifecycle Bound)
        this.medicalRecord = new MedicalRecord(bloodGroup, diagnosis, date);
    }
```
- **الشرح الأكاديمي:** في الـ Composition، الكائن التابع (`MedicalRecord`) يتم إنشاؤه داخل مشيد الكائن الأساسي (`Patient`)، ولا يمكن للسجل الطبي أن يعيش في النظام بمفرده بدون مريض يتبعه. إذا تم حذف المريض يتم التخلص من سجله الطبي تلقائياً.

---

## 4. كلاس `Clinic.java` (علاقة الـ Aggregation)

### ما هو الفرق بينها وبين الـ Composition في الكود؟
```java
public class Clinic {
    private ArrayList<Doctor> doctors; // العيادة تجمع أطباء

    // دالة لإضافة طبيب موجود بالفعل
    public void addDoctor(Doctor doctor) {
        if (doctor != null) {
            this.doctors.add(doctor);
        }
    }

    // دالة لإزالة طبيب من العيادة دون تدمير الطبيب نفسه
    public boolean removeDoctor(int doctorId) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId() == doctorId) {
                doctors.remove(i);
                return true;
            }
        }
        return false;
    }
```
- **الشرح الأكاديمي:** الأطباء يتم إنشاؤهم خارج العيادة، ثم يتم تمريرهم للعيادة عبر `addDoctor(doctor)`. وإذا ترك الطبيب العيادة عبر `removeDoctor()`، يظل كائن الطبيب موجوداً في الذاكرة ويمكنه العمل في عيادة أخرى. هذه هي علاقة الـ Has-A المستقلة (Aggregation) مثل مثال الشخص والسيارة في شيت 10.

---

## 5. كلاس `Appointment.java` (علاقة الـ Association)

```java
public class Appointment {
    private Patient patient; // مريض مستقل
    private Doctor doctor;   // طبيب مستقل
```
- **الشرح:** المريض موجود بمفرده، والطبيب موجود بمفرده. كلاس `Appointment` يمثل نقطة التقاء وارتباط بينهما فقط (Use-A / Association).

---

## 6. خوارزميات العملي في `Main.java` (شيت 2 وشيت 3)

### أ. خوارزمية البحث الخطي اليدوية (Linear Search):
```java
public static int linearSearchPatient(ArrayList<Patient> list, int targetId) {
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i).getId() == targetId) {
            return i; // وجدنا المريض في الموقع i
        }
    }
    return -1; // المريض غير موجود في المصفوفة
}
```
- **كيف تعمل؟** نستخدم حلقة تكرار واحدة `for` تلف على عناصر المصفوفة بالترتيب من أول عنصر (Index 0) لآخر عنصر. تقارن الـ ID بالرقم المطلوب. إذا طابقته تعيد رقم الاندكس فوراً، وإن انتهت الحلقة دون تطابق تعيد `-1`.

### ب. خوارزمية الترتيب اليدوية (Selection Sort):
```java
public static void selectionSortPatientsByAge(ArrayList<Patient> list) {
    int n = list.size();
    for (int i = 0; i < n - 1; i++) {
        int minIndex = i; // نفترض أن أصغر عنصر موجود في الموضع i

        // نبحث عن أصغر قيمة في الجزء المتبقي من المصفوفة
        for (int j = i + 1; j < n; j++) {
            if (list.get(j).getAge() < list.get(minIndex).getAge()) {
                minIndex = j; // تحديث موضع أصغر عنصر
            }
        }

        // عملية التبديل (Swap) باستخدام متغير مؤقت temp
        if (minIndex != i) {
            Patient temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }
    }
}
```
- **كيف تعمل؟**
  1. اللوب الخارجي `i` يحدد المكان الذي نريد وضع أصغر عنصر فيه.
  2. اللوب الداخلي `j` يلف على بقية العناصر ليجد أصغر عمر فعلي.
  3. بعد انتهاء اللوب الداخلي، إذا كان أصغر عنصر ليس في الموضع `i`، نقوم بعملية الـ **Swap** باستخدام المتغير المؤقت `temp`.
  4. هذا الكود هو التطبيق النظري والعملي الكامل لخوارزمية Selection Sort المأخوذة من شيت 3.
