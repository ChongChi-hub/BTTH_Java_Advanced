package model;

import java.util.Date;
import java.util.Locale;

public class PartTimeEmployee extends Employee{
    public PartTimeEmployee(String empName, double salary, String department, Date joinDate) {
        super(empName, salary, department, joinDate);
    }

    @Override
    public String toString() {
        return String.format(new Locale("vi", "VN"), "Nhân viên bán thời gian: (ID: %s | Tên: %s | Lương: %,.0f | Phòng ban: %s)\n", getEmpId(), getEmpName(), getSalary(), getDepartment());
    }
}
