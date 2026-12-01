package clinicmanagementsystem;

// Interface: Payable (Bonus Requirement - عليها درجتين بونص)
// هذا الانترفيس يمثل أي كائن داخل العيادة يتم حساب مقابل مالي له وطباعة إيصال
public interface Payable {
    // دالة لحساب القيمة المالية (بدون جسم دالة)
    double calculateFee();
    
    // دالة لطباعة إيصال الدفع
    void printInvoice();
}
