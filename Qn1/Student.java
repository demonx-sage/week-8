package Qn1;

public class Student
{
    //attributes
    private String name;
    private int id;
    private String address;
    private long phoneNumber;
    private static String collegeName = "Islington College";
    
    //constructors
    public Student(String name, int id, String address, long phoneNumber, String collegeName)
    {
        this.name = name;
        this.id = id;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.collegeName = collegeName;
    }
    
    //setters and getters methods
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setId(int id)
    {
        this.id = id;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public void setAddress(String address)
    {
        this.address = address;
    }
    
    public String getAddress()
    {
        return this.address;
    }
    
    public void setPhoneNumber(long phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }
    
    public long getPhoneNumber()
    {
        return this.phoneNumber;
    }
    
    public void setCollegeName(String collegeName)
    {
        this.collegeName = collegeName;
    }
    
    public String getCollegeName()
    {
        return collegeName;
    }
    
    //display information
    
    public void displayInfo()
    {
        System.out.println("Name of the student is :"+this.name);
        System.out.println("Id of the student is :"+this.id);
        System.out.println("Address of the student is :"+this.address);
        System.out.println("Phone Number of the student is :"+this.phoneNumber);
        System.out.println("College name of the student is :"+this.collegeName);
    }
}