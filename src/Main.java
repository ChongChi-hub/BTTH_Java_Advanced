import exception.InvalidEmployeeException;
import factory.EmployeeFactory;
import model.Employee;
import service.EmployeeBusiness;
import strategy.FullTimeSalary;
import strategy.PartTimeSalary;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        EmployeeBusiness business = EmployeeBusiness.getInstance();
        do {
            showMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 0 -> System.out.println("Tạm biệt");
                case 1 -> addNewEmployee(business);
                case 2 -> business.displayAllEmployees();
                case 3 -> calculateRealitySalary(business);
                case 4 -> findEmployeesBySalary(business);
                case 5 -> filterByDepartment(business);
                case 6 -> increaseSalaryEmployee(business);
                case 7 -> removeEmployeesSmallerSalaryThanTarget(business);
                case 8 -> business.staticalByDepartment();
                case 9 -> business.sortEmployeeListIncreaseBySalary();
                default -> System.out.println("Lựa chọn không hợp lệ");
            }
        }while(choice != 0);
    }

    public static void addNewEmployee(EmployeeBusiness business){
        System.out.print("Nhập loại nhân viên (FULLTIME/PARTTIME): ");
        String type = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập mức lương (Cơ bản hoặc Theo giờ): ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Nhập phòng ban (IT/HR/Sales): ");
        String department = scanner.nextLine();

        try {
            Employee newEmp = EmployeeFactory.createEmployee(name, salary, department, new Date(), type);

            if (type.equalsIgnoreCase("FULLTIME")) {
                newEmp.setSalaryStrategy(new FullTimeSalary());
            } else {
                newEmp.setSalaryStrategy(new PartTimeSalary());
            }

            business.addEmployee(newEmp);
            System.out.println("Thêm nhân viên thành công!");
        } catch (InvalidEmployeeException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public static void calculateRealitySalary(EmployeeBusiness business){
        System.out.print("Nhập mã nhân viên cần tính lương: ");
        String empId = scanner.nextLine();
        System.out.println("Nhập số giờ làm (cho PartTime) hoặc Tiền thưởng (cho FullTime có thưởng): ");
        double inputParams = scanner.nextDouble();

    }

    public static void findEmployeesBySalary(EmployeeBusiness business){
        System.out.print("Nhập mức lương tối thiểu cần tìm: ");
        double target = scanner.nextDouble();
        scanner.nextLine();
        business.findEmployeesBySalary(target);
    }

    public static void filterByDepartment(EmployeeBusiness business){
        System.out.print("Nhập tên phòng ban (IT/HR/Sales): ");
        String filterDept = scanner.nextLine();
        business.filterByDepartment(filterDept);
    }

    public static void increaseSalaryEmployee(EmployeeBusiness business){
        String empId = scanner.nextLine();
        System.out.print("Nhập số % muốn tăng: ");
        int percent = scanner.nextInt();
        scanner.nextLine();
        business.increaseSalaryByPercent(empId, percent);
    }

    public static void removeEmployeesSmallerSalaryThanTarget(EmployeeBusiness business){
        System.out.print("Nhập mức lương tối thiểu cần xóa: ");
        double target = scanner.nextDouble();
        scanner.nextLine();
        business.removeEmployeesSmallerSalaryThanTarget(target);
    }

    public static void staticalByDepartment(EmployeeBusiness business){
        System.out.print("Nhập tên phòng ban (IT/HR/Sales): ");
        String filterDept = scanner.nextLine();
        business.staticalByDepartment();
    }

    public static void showMenu(){
        System.out.println("\n===== HỆ THỐNG QUẢN LÝ NHÂN VIÊN =====");
        System.out.println("1. Thêm nhân viên mới (Factory Pattern)");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("3. Tính lương thực lãnh (Strategy Pattern)");
        System.out.println("4. Tìm nhân viên lương > X");
        System.out.println("5. Lọc theo phòng ban");
        System.out.println("6. Tăng lương theo %");
        System.out.println("7. Xóa nhân viên lương < X");
        System.out.println("8. Thống kê theo phòng ban");
        System.out.println("9. Sắp xếp tăng dần theo lương");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng (0-7): ");
    }
}
