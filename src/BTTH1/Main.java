package BTTH1;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee("Nguyễn Văn A", 10000000);

        EmployeeView view = new EmployeeView();
        view.displayInfo(emp);

        SalaryCalculator calculator = new SalaryCalculator();
        double finalSalary = calculator.calculateSalary(emp);
        System.out.println("Lương thực nhận (sau thưởng 10%): " + String.format("%,.0f", finalSalary));

        EmployeeRepository repo = new EmployeeRepository();
        repo.saveToFile(emp);
    }
}
