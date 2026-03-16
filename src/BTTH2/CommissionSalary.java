package BTTH2;

public class CommissionSalary implements SalaryStrategy {
    @Override
    public double calculate(Employee emp) {
        return emp.getBaseSalary() + (emp.getSales() * emp.getCommissionRate());
    }
}
