package BTTH2;

public class ManagerSalary implements SalaryStrategy {
    @Override
    public double calculate(Employee emp) {
        return emp.getBaseSalary() + emp.getAllowance();
    }
}
