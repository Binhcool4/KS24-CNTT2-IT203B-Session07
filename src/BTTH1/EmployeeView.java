package BTTH1;

public class EmployeeView {
    public void displayInfo(Employee emp) {
        System.out.println("THÔNG TIN NHÂN VIÊN");
        System.out.println("Tên: " + emp.getName());
        System.out.println("Lương cơ bản: " + String.format("%,.0f", emp.getBaseSalary()));
    }
}
