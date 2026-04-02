package strategy;

public class PartTimeSalary implements SalaryStrategy{
    @Override
    public double calculateSalary(double salary, double input) {
        return salary * input;
    }
}
