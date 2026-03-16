package BTTH2;

public class PayrollSystem {
    public void processSalary(Employee emp, SalaryStrategy strategy) {
        double salary = strategy.calculate(emp);
        System.out.println("Nhân viên: " + emp.getName() + ", Lương: " + String.format("%,.0f", salary));
    }
}
