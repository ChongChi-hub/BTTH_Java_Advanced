package service;

import model.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeBusiness {
    private static EmployeeBusiness instance;
    private List<Employee> employees;

    private EmployeeBusiness() {
        employees = new ArrayList<>();
    }

    public static EmployeeBusiness getInstance(){
        if(instance == null){
            instance = new EmployeeBusiness();
        }

        return instance;
    }

    //Câu 3. Thêm nhân viên
    public void addEmployee(Employee employee){
        employees.add(employee);
    }

    //Câu 4. Hiển thị danh sách
    public void displayAllEmployees(){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }

        employees.forEach(System.out::println);
    }

    //Câu 5. Tìm nhân viên lương > X
    public void findEmployeesBySalary(double targetSalary){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }

        if(targetSalary <= 0){
            System.out.println("Lương phải lớn hơn 0 !!!");
            return;
        }

        System.out.printf(new Locale("vi", "VN") , "\nDanh sách nhân viên có lương > %,.0f\n", targetSalary);
        employees.stream().filter(employee -> employee.getSalary() > targetSalary).forEach(System.out::println);
    }

    //Câu 6. Lọc theo phòng ban
    public void filterByDepartment(String targetDepartment){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }

        if(!targetDepartment.equals("IT") && !targetDepartment.equals("HR") && !targetDepartment.equals("Sales")) {
            System.out.println("Phòng ban không hợp lệ");
            return;
        }

        employees.stream().filter(employee -> employee.getDepartment().equals(targetDepartment)).forEach(System.out::println);
    }

    //Câu 7. Tăng lương theo % - Áp dụng Lambda
    public void increaseSalaryByPercent(String targetEmployeeId, int increasedPercent){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }

        if (targetEmployeeId == null || targetEmployeeId.isBlank()){
            System.out.println("Vui lòng không bỏ trống id nhân viên");
            return;
        }

        if(increasedPercent < 0){
            System.out.println("Phần trăm phải lớn hơn 0");
            return;
        }

        employees.stream()
                .filter(emp -> emp.getEmpId().equals(targetEmployeeId))
                .forEach(emp -> {
                    double calculatePercent = 1 + (increasedPercent / 100.0);
                    emp.setSalary(emp.getSalary() * calculatePercent);
                    System.out.println("Đã tăng lương thành công!");
                });
    }

    //Câu 8. Xóa nhân viên lương < X
    public void removeEmployeesSmallerSalaryThanTarget(double targetRemoveSalary){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }
        if(targetRemoveSalary < 0){
            System.out.println("Vui lòng nhập lương lớn hơn 0");
            return;
        }

        boolean removeStatus = employees.removeIf(employee -> Double.compare(employee.getSalary(), targetRemoveSalary) < 0);
        if (removeStatus){
            System.out.printf(new Locale("vi", "VN"), "Xóa thành công các nhân viên có lương < %,.0f", targetRemoveSalary);
        }
        else {
            System.out.printf(new Locale("vi", "VN"), "Không có nhân viên nào có lương < %,.0f", targetRemoveSalary);
        }
    }

    //Câu 9. Sắp xếp theo lương tăng dần
    public void sortEmployeeListIncreaseBySalary(){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }
        System.out.println("Đã sắp xếp thành công");
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
    }

    //Câu 10. Thống kê theo phòng ban
    public void staticalByDepartment(){
        if(isEmptyEmployeeList()){
            System.out.println("Hiện không có nhân viên nào !!!");
            return;
        }

        Map<String, List<Employee>> collectedMap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList()));

        System.out.println("\n Danh sách thống kê nhân viên theo phòng ban \n");
        collectedMap.forEach((department, employeeList) -> System.out.println(department + ": " + employeeList));
    }

    // Hàm tiện ích (Utils)
    private boolean isEmptyEmployeeList(){
        return employees == null || employees.isEmpty();
    }
}
