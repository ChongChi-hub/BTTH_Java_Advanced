package model;

import exception.InvalidEmployeeException;
import strategy.SalaryStrategy;

import java.util.Date;
import java.util.Locale;

public abstract class Employee {
    private static int nextId = 1;
    private String empId;
    private String empName;
    private double salary;
    private String department;
    Date joinDate;

    protected SalaryStrategy salaryStrategy;

    public Employee(String empName, double salary, String department, Date joinDate) {
        validateEmployeeData(empName, salary, department);

        this.empId = String.format("NV%03d", nextId++);
        this.empName = empName;
        this.salary = salary;
        this.department = department;
        this.joinDate = joinDate;
    }

    // Hàm hỗ trợ validate
    public void validateEmployeeData(String empName, double salary, String department) throws InvalidEmployeeException{
        if(empName == null || empName.isBlank()){
            throw new InvalidEmployeeException("Tên nhân viên không được để trống");
        }
        if (salary <= 0){
            throw new InvalidEmployeeException("Lương nhân viên phải lớn hơn 0!");
        }
        if(!department.equals("IT") && !department.equals("HR") && !department.equals("Sales")){
            throw new InvalidEmployeeException("Phòng ban không hợp lệ");
        }
    }

    //Strategy pattern
    public void setSalaryStrategy(SalaryStrategy strategy){
        this.salaryStrategy = strategy;
    }

    //Tính lương dựa trên strategy đã chọn
    public double getFinalSalary(double input){
        if(salaryStrategy == null){
            return salary;
        }

        return salaryStrategy.calculateSalary(salary, input);
    }

    //Getter
    public String getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    //Setter
    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public abstract String toString();
}
