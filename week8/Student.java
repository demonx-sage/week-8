package week8;

public class Student
{
    String name;
    int id;
    
    public Student(int id)
    {
        this.id = id;
    }
    
    public Student(String name)
    {
        this.name = name;
    }
    
    public Student(String name, int id)
    {
        this.id = id;
        this.name = name;
    }
}