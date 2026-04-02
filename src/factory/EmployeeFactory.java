package factory;

import exception.InvalidEmployeeException;
import model.Employee;
import model.FullTimeEmployee;
import model.PartTimeEmployee;

import java.util.Date;

public class EmployeeFactory {
    public static Employee createEmployee(String empName, double salary, String department, Date joinDate, String employeeType) throws InvalidEmployeeException {
        if(employeeType.equalsIgnoreCase("FULLTIME")){
            return new FullTimeEmployee(empName, salary, department, joinDate);
        } else if (employeeType.equalsIgnoreCase("PARTTIME")) {
            return new PartTimeEmployee(empName, salary, department, joinDate);
        }
        throw new InvalidEmployeeException("Nhân viên không hợp lệ");
    }
}
