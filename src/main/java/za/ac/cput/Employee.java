package za.ac.cput;


public class Employee {
    private String name;
    private String email;
    private String department;
    private String employeeType;

    public Employee(String name, String email, String department, String employeeType) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.employeeType = employeeType;
    }

    public boolean isValidEmail(){
        return Helper.isValidEmail(this.email);
    }
}
