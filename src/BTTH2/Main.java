package BTTH2;

public class Main {
    public static void main(String[] args) {
        PayrollSystem payroll = new PayrollSystem();

        Employee an = new Employee("An", 10000000);
        payroll.processSalary(an, new RegularSalary());

        Employee binh = new Employee("Bình", 8000000);
        binh.setSales(50000000);
        binh.setCommissionRate(0.1);
        payroll.processSalary(binh, new CommissionSalary());

        Employee chau = new Employee("Châu", 15000000);
        chau.setAllowance(5000000);
        payroll.processSalary(chau, new ManagerSalary());

        Employee dung = new Employee("Dũng", 3000000);
        payroll.processSalary(dung, new InternSalary());
    }
}
