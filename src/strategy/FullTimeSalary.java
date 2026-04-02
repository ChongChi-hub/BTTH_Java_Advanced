package strategy;

public class FullTimeSalary implements SalaryStrategy{
    @Override
    public double calculateSalary(double salary, double input) {
        return salary + 0;
    }
}
