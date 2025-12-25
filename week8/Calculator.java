package week8;

public class Calculator
{
    //Instance method
    // void return type + no parameters
    public void displayInfo()
    {
        System.out.println("Welcome to calculator app.");
    }
    
    //void return type + parameters
    public void add(int a, int b) //formal parameters
    {
        System.out.println("The sum of two numbers are : "+(a+b));
    }
    
    //method overloading
    public void add(double a, double b)
    {
        System.out.println("The sum of two decimal numbers are : "+ (a+b));
    }
    //method overloading 
    public void add(int a, int b,int c)
    {
        System.out.println("The sum of three numbers are : "+ (a+b+c));
    }
    
    //return type + no parameters
    public int getFixedNumber()
    {
        return 20;
    }
    
    //return type + parameters
    public int multiply(int a, int b)
    {
        return a*b;
    }
    
    //retyrn type + int
    public static int square(int a)
    {
        return a*a;
    }
}