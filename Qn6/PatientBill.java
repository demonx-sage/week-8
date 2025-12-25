package Qn6;

public class PatientBill{
    public static void main(String[] args){
        Patient p1= new Patient("Harry", 22, 8, 2000);
        Patient p2= new Patient("Kimura", 23, 11, 5000);
        
        //patient 1
        System.out.println("Patient 1");
        p1.displayDetails();
        System.out.println("Total Bill is :" + p1.calculateTotalBill());
        
        //patient 2
        System.out.println("Patient 2");
        p2.displayDetails();
        System.out.println("Total Bill is :" + p2.calculateTotalBill());
        
    }
}