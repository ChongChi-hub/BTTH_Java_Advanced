package exception;

public class InvalidEmployeeException extends RuntimeException { // Ngoại lệ cho các lỗi validate employee
    public InvalidEmployeeException(String message) {
        super(message);
    }
}
