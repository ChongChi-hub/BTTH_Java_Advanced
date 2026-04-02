package model;

import java.util.Date;
import java.util.Locale;

public class FullTimeEmployee extends Employee{
    public FullTimeEmployee(String empName, double salary, String department, Date joinDate) {
        super(empName, salary, department, joinDate);
    }

    @Override
    public String toString() {
        return String.format(new Locale("vi", "VN"), "Nhân viên chính thức: (ID: %s | Tên: %s | Lương: %,.0f | Phòng ban: %s)\n", getEmpId(), getEmpName(), getSalary(), getDepartment());
    }
}
