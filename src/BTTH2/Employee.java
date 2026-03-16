package BTTH2;

public class Employee {
    private String name;
    private double baseSalary;
    private double sales = 0;
    private double commissionRate = 0;
    private double allowance = 0;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }
    public double getSales() { return sales; }
    public void setSales(double sales) { this.sales = sales; }
    public double getCommissionRate() { return commissionRate; }
    public void setCommissionRate(double commissionRate) { this.commissionRate = commissionRate; }
    public double getAllowance() { return allowance; }
    public void setAllowance(double allowance) { this.allowance = allowance; }
}
