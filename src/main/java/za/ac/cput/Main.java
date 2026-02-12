package za.ac.cput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee = EmployeeFactory.createEmployee("FullTime","","sabre","IT");
        System.out.println("Is the email valid: " + employee.isValidEmail());

    }
}