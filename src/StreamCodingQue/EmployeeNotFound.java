package StreamCodingQue;

public class EmployeeNotFound extends RuntimeException{
    public EmployeeNotFound(String notFound) {
        super(notFound);
    }
}
