package Qn2;

public class EmployeeTest{
    public static void main(String[] args){
        Employee emp = new Employee(50000);
        
        System.out.println("Basic Salary of the employee is:" + emp.getBasicSalary());
        System.out.println("Gross Salary of the employee is:" + emp.calculateGrossSalary());
    }
}