# 💻 دليل التشغيل في بيئة المعمل (How to Run Guide)

هذا الدليل يوضح لك ولخطيبتك بالخطوات المصورة خطوة بخطوة كيف يتم فتح وتشغيل المشروع في بيئة معمل الكلية (NetBeans 8.2) أو على أي جهاز آخر باستخدام VS Code أو موجّه الأوامر.

---

## 🚀 الطريقة الأولى: الفتح المباشر في NetBeans 8.2 (بنقرة واحدة - One Click Open)

المشروع الآن مهيأ ومبني بالكامل وفق هيكلية **NetBeans 8.2 Ant Project** الرسمية (يحتوي على مجلد `nbproject` ومجلد `src` وحزمة `clinicmanagementsystem` وملف `build.xml`).

1. **افتحي برنامج NetBeans 8.2.**
2. من القائمة العلوية اضغطي:
   `File` ➔ `Open Project...` (أو اختصار `Ctrl + Shift + O`).
3. توجهي إلى المسار:
   `E:\GoGo\Projects\OOP\OOP\`
4. ستلاحظين فوراً أن مجلد **`ClinicManagementSystem`** يظهر وعليه **أيقونة فنجان القهوة الخاصة بمشاريع NetBeans** (رمز المشروع الجاهز).
5. اضغطي عليه ثم اضغطي زر **Open Project**.
6. سيفتح المشروع فوراً في شجرة المشاريع على اليسار:
   ```text
   [Project] ClinicManagementSystem
      ├── Source Packages
      │   └── clinicmanagementsystem
      │       ├── Appointment.java
      │       ├── Clinic.java
      │       ├── Doctor.java
      │       ├── Main.java
      │       ├── MedicalRecord.java
      │       ├── Patient.java
      │       ├── Payable.java
      │       └── Person.java
      └── Libraries
          └── JDK 1.8
   ```
7. **لتشغيل المشروع فوراً:** اضغطي على زر **Run Project** الأخضر في الشريط العلوي (أو اضغطي زر **F6** مباشرة على الكيبورد)، أو كليك يمين على ملف `Main.java` واختاري **Run File** (`Shift + F6`).
8. ستفتح شاشة الكونسول التفاعلية بالأسفل فوراً وبدون أي إعدادات يدوية!

---

## 🛠️ الطريقة الثانية: التشغيل على Visual Studio Code

1. افتحي برنامج **VS Code**.
2. من قائمة `File` اختاري `Open Folder...`.
3. اختاري الفولدر:
   `E:\GoGo\Projects\OOP\OOP\project`
4. افتحي ملف `Main.java`.
5. اضغطي على زر **Run** (أو اضغطي الزر المثلث الأخضر في أعلى اليمين `Run Java`).
6. سيبدأ البرنامج في العمل مباشرة داخل الـ Terminal.

---

## ⚡ الطريقة الثالثة: التشغيل المباشر من Command Prompt (موجّه الأوامر)

إذا أردتِ تشغيل المشروع بدون أي IDE من موجه الأوامر:
1. افتحي الـ Terminal أو PowerShell.
2. اكتبي الأمر:
   ```bash
   cd "E:\GoGo\Projects\OOP\OOP\project"
   ```
3. قومي بعمل Compile لكافة الملفات:
   ```bash
   javac *.java
   ```
4. قومي بتشغيل البرنامج:
   ```bash
   java Main
   ```

---

## ✅ التحقق من سلامة التشغيل

عند تشغيل البرنامج بنجاح، ستظهر لك رسائل إضافة الأطباء والعيادة تلقائياً مع هذه القائمة:
```text
==================================================
   CLINIC MANAGEMENT & APPOINTMENT SYSTEM     
==================================================
1. View Clinic Details & Doctors (Aggregation Demo)
2. View All Patients & Records (Composition Demo)
3. Register New Patient
4. Book an Appointment (Association Demo)
5. Search Patient by ID (Manual Linear Search)
6. Sort Patients by Age (Manual Selection Sort)
7. Sort Doctors by Fee (Manual Selection Sort)
8. Test Polymorphism & Interface (Payable Demo)
9. Exit System
--------------------------------------------------
Enter your choice (1-9):
```
كل الخيارات جاهزة ومحملة ببيانات أولية لتجربة أي ميزة فوراً في ثوانٍ معدودة أمام المعيد أو الدكتورة!
