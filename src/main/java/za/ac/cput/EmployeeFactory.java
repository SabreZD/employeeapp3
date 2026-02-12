package za.ac.cput;

public class EmployeeFactory {

    public static Employee createEmployee(String type, String name, String email, String department){
        switch (type){
            case "FullTime":
                return new Employee(name, email,department,"FullTime");
            case "PartTime":
                return new Employee(name, email,department,"PartTime");
            default:
                throw  new IllegalArgumentException("Invalid Employee type");
        }
    }
}
