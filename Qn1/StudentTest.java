package Qn1;

public class StudentTest
{
    public static void main(String[] args)
    {
        Student st1 = new Student("Safal", 101, "Handigaun", 1000000, "Inslington College");
        st1.displayInfo();
        
        st1.setName("Sagar");
        st1.setId(102);
        st1.setAddress("Dolkha");
        st1.setPhoneNumber(2000000);
        st1.setCollegeName("Islington College");
        
        st1.displayInfo();
    }
}