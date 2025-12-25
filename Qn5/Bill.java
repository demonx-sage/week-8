package Qn5;

public class Bill{
    public static void main(String[] args)
    {   
    ElectricityBill elec = new ElectricityBill("Jonas", 120);
    
    System.out.println("Consumer Name is :" + elec.getConsumerName());
    System.out.println("Units Consumed is :" + elec.getUnits());
    System.out.println("Total Bill Amount is :" + elec.calculateBill());
    } 
}