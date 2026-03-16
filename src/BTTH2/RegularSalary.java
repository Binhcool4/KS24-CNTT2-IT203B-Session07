package BTTH2;

public class RegularSalary implements SalaryStrategy {
    @Override
    public double calculate(Employee emp) {
        return emp.getBaseSalary();
    }
}
