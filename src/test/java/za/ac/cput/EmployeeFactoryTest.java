package za.ac.cput;

import org.junit.Test;

import static org.junit.Assert.*;

public class EmployeeFactoryTest {

    @Test
    public void testCreateFullTimeEmployee() {
        Employee employee = EmployeeFactory.createEmployee("FullTime","Sabre","sabre@gmail.com","IT");
        assertNotNull(employee);
        assertTrue(employee.isValidEmail());
    }

    @Test
    public void testInvalidEmailOnEmployee() {
        Employee employee = EmployeeFactory.createEmployee("FullTime","Sabre","sabre","IT");
        assertNotNull(employee);
        assertFalse(employee.isValidEmail());
    }

    @Test (expected = IllegalArgumentException.class)
    public void testInvalidEmployeeType(){
        EmployeeFactory.createEmployee("InvalidType","Sabre","sabre@gmail.com","IT");
    }

}
