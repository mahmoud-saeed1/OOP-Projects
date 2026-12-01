# 🏥 مشروع البرمجة كائنية التوجه - نظام إدارة العيادات (Clinic Management System)

> **المادة:** برمجة كائنية التوجه (Object-Oriented Programming - CS206)  
> **البيئة المعتمدة:** NetBeans 8.2 / JDK 8  
> **الدرجة الكاملة المستهدفة:** 20/20 + 2 درجات بونص  

---

## 🗂️ هيكلية المجلد (Directory Structure)

```text
OOP/
│
├── 📁 ClinicManagementSystem/          <-- مشروع NetBeans 8.2 الرسمي المعتمد (افتح هذا المجلد في NetBeans)
│   ├── 📁 nbproject/                   <-- إعدادات وتكوين مشروع NetBeans الرسمي
│   ├── 📁 src/clinicmanagementsystem/  <-- ملفات الجافا الـ 8 للمشروع
│   │   ├── Person.java                 (كلاس أساسي abstract)
│   │   ├── Doctor.java                 (كلاس يرث من Person ويطبق Payable)
│   │   ├── Patient.java                (كلاس يرث من Person ويحتوي سجل طبي)
│   │   ├── MedicalRecord.java          (علاقة تركيب Composition مع المريض)
│   │   ├── Appointment.java            (علاقة ارتباط Association بين الطبيب والمريض)
│   │   ├── Clinic.java                 (علاقة تجميع Aggregation للأطباء والمرضى والبحث والترتيب)
│   │   ├── Payable.java                (واجهة Interface لحساب المستحقات المالية - بونص)
│   │   └── Main.java                   (نقطة الانطلاق والـ 10 سيناريوهات التجريبية الشاملة)
│   └── 📄 build.xml                    <-- ملف Ant للكومبايل التلقائي
│
├── 📁 docs/                            <-- ملفات التوثيق الأكاديمي بصيغة Markdown
│   ├── 01-SYSTEM-ARCHITECTURE.md
│   ├── 02-SYNTAX-AND-CODE-WALKTHROUGH.md
│   ├── 03-VIVA-DEFENSE-PREPARATION.md
│   ├── 04-HOW-TO-RUN.md
│   └── 05-AUDIT-AND-VERIFICATION-REPORT.md
│
├── 📁 pdf/                             <-- ملفات التوثيق بصيغة PDF عالية الدقة
│   ├── 00-OOP-COMPLETE-GUIDE.pdf       <-- الكتاب الشامل الموحد المدمج (21 صفحة)
│   ├── 01-SYSTEM-ARCHITECTURE.pdf
│   ├── 02-SYNTAX-AND-CODE-WALKTHROUGH.pdf
│   ├── 03-VIVA-DEFENSE-PREPARATION.pdf
│   ├── 04-HOW-TO-RUN.pdf
│   ├── 05-AUDIT-AND-VERIFICATION-REPORT.pdf
│   └── README.pdf
│
├── 📁 OOP_Sheets/                      <-- شيتات المعمل الأصلية (شيت 1 إلى 10)
├── 📁 Project_Details/                 <-- متطلبات المشروع الرسمية والتسجيل الصوتي
└── 📄 README.md                        <-- هذا الدليل
```

---

## 📌 نبذة سريعة عن المفاهيم المطبقة بالمشروع
مشروع أكاديمي متكامل يطبق كافة المفاهيم المشروحة في شيتات المعمل والصوت التوجيهي للمُعيد:
- **الوراثة (Inheritance):** كلاس `Doctor` وكلاس `Patient` يرثان من `Person`.
- **الـ Overloading والـ Overriding:** مشيدات متعددة، ودوال `calculateFee` عادية وبخصم، وإعادة تعريف `displayInfo()` و `toString()`.
- **العلاقات الثلاث الكبرى:**
  - **Association:** كلاس `Appointment` يربط الطبيب والمريض.
  - **Aggregation:** كلاس `Clinic` يجمع أطباء مستقلين.
  - **Composition:** كلاس `Patient` يحتوي سجله الطبي `MedicalRecord`.
- **خوارزميات يدوية بدون دوال جاهزة:**
  - **Linear Search:** بحث خطي عن المريض بالـ ID (شيت 2).
  - **Selection Sort:** ترتيب المرضى تصاعدياً حسب السن (شيت 3).
  - **Selection Sort:** ترتيب الأطباء تصاعدياً حسب سعر الكشف.
- **البونص (+2 درجات):** `abstract class Person` و `interface Payable`.

---

## 💻 كيفية فتح وتشغيل المشروع في NetBeans 8.2
1. افتح برنامج **NetBeans IDE 8.2**.
2. من القائمة العلوية اختر `File -> Open Project` (أو اختصار `Ctrl + Shift + O`).
3. توجه للمسار التالي وحدد مجلد:
   ```text
   E:\GoGo\Projects\OOP\ClinicManagementSystem
   ```
   (ستلاحظ ظهور أيقونة فنجان القهوة ☕ بجانب اسم المجلد كدليل على أنه مشروع NetBeans رسمي).
4. اضغط زر **Open Project**.
5. بعد فتح المشروع، اضغط مفتاح **F6** (أو انقر بزر الفأرة الأيمن على المشروع واختر **Run**).
6. ستظهر جميع مخرجات سيناريوهات النظام في نافذة الـ Output بالأسفل بنجاح تام!

---

## 📑 ملفات التوثيق المرفقة (Markdown و PDF)

| الموضوع | ملف الـ Markdown | ملف الـ PDF |
| :--- | :--- | :--- |
| **الكتاب الموحد الشامل (All-in-One)** | — | [00-OOP-COMPLETE-GUIDE.pdf](pdf/00-OOP-COMPLETE-GUIDE.pdf) |
| **المخطط المعماري وتوزيع الدرجات** | [01-SYSTEM-ARCHITECTURE.md](docs/01-SYSTEM-ARCHITECTURE.md) | [01-SYSTEM-ARCHITECTURE.pdf](pdf/01-SYSTEM-ARCHITECTURE.pdf) |
| **شرح السنتكس والأكواد سطر بسطر** | [02-SYNTAX-AND-CODE-WALKTHROUGH.md](docs/02-SYNTAX-AND-CODE-WALKTHROUGH.md) | [02-SYNTAX-AND-CODE-WALKTHROUGH.pdf](pdf/02-SYNTAX-AND-CODE-WALKTHROUGH.pdf) |
| **دليل المناقشة والأسئلة المتوقعة** | [03-VIVA-DEFENSE-PREPARATION.md](docs/03-VIVA-DEFENSE-PREPARATION.md) | [03-VIVA-DEFENSE-PREPARATION.pdf](pdf/03-VIVA-DEFENSE-PREPARATION.pdf) |
| **دليل التشغيل خطوة بخطوة** | [04-HOW-TO-RUN.md](docs/04-HOW-TO-RUN.md) | [04-HOW-TO-RUN.pdf](pdf/04-HOW-TO-RUN.pdf) |
| **تقرير الفحص والاختبارات الآلية** | [05-AUDIT-AND-VERIFICATION-REPORT.md](docs/05-AUDIT-AND-VERIFICATION-REPORT.md) | [05-AUDIT-AND-VERIFICATION-REPORT.pdf](pdf/05-AUDIT-AND-VERIFICATION-REPORT.pdf) |
| **ملخص المشروع** | [README.md](README.md) | [README.pdf](pdf/README.pdf) |
