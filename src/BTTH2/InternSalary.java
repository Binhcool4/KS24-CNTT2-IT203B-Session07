package BTTH2;

class InternSalary implements SalaryStrategy {
    @Override
    public double calculate(Employee emp) {
        return emp.getBaseSalary() * 0.8;
    }
}
