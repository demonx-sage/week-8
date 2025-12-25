package week8;

public class Main
{
    public static void main(String[] args)
    {
        Calculator calc = new Calculator();
        
        //method invocation or invoking a method
        calc.displayInfo();
        calc.add(10,20); //actual parameters
        calc.getFixedNumber();
        int fixNum = calc.getFixedNumber();
        
        System.out.println("The fixed number is : "+ fixNum);
        
        int multi = calc.multiply(10, 20);
        int multi01 = calc.multiply(30, 40);
        int multi02 = calc.multiply(80, 90);
        
        Calculator.square(10);
        System.out.println("The square number is : "+Calculator.square(10));
        
        Student std = new Student(10);
    }
}