package Qn6;

public class PatBill{
    public static void main(String[] args){
        Patient p1= new Patient("liam", 25, 12, 1500);
        Patient p2= new Patient("kiyan", 22, 7, 2000);
    
        //patient 1
        System.out.println("Patient 1");
        p1.displayDetails();
        System.out.println("Total Bill: " + p1.calculateTotalBill());
        //patient 2
        System.out.println("\nPatient 2");
        p2.displayDetails();
        System.out.println("Total Bill: " + p2.calculateTotalBill());
        
    }
}