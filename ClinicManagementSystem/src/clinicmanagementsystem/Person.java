package clinicmanagementsystem;

// Abstract Class: Person (Superclass - أساس مفهوم الوراثة Inheritance والبونص)
// كلاس مجرد يمثل الصفات والبيانات المشتركة بين كل الأشخاص في المنظومة الطبية (أطباء ومرضى)
public abstract class Person {
    // الحقول المحمية لتتمكن الكلاسات الفرعية من الوصول إليها بسهولة
    protected int id;
    protected String name;
    protected String phone;
    protected int age;

    // No-arg constructor (مطلوب حسب مواصفات الشيتات)
    public Person() {
        this.id = 0;
        this.name = "Unknown";
        this.phone = "0000000000";
        this.age = 0;
    }

    // Parameterized constructor (Overloading للمشيدات)
    public Person(int id, String name, String phone, int age) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.age = age;
    }

    // Accessor and Mutator methods (Getters and Setters)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method: تُجبر كل كلاس فرعي (Doctor / Patient) إنه يعيد تعريفها بطريقته
    public abstract void displayInfo();

    // إعادة تعريف دالة toString العامة
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Phone: " + phone;
    }
}
