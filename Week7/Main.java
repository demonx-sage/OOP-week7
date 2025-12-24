package Week7;

public class Main
{
    public static void main(String[] args)
    {
        //className C4 = new className9();
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        
        s1.collegeID = "np01cp4s";
        s1.Name = "Safal";
        s1.age = 18;
        s1.study();
        
        s2.collegeID = "np01c2s";
        s2.Name = "Ujjen";
        s2.age = 20;
        
        
        s3.collegeID = "np01cp3s";
        s3.Name = "Saish";
        s3.age = 19;
        
        
        System.out.println("Student college ID: " + s1.collegeID + "Student Name : " + s1.Name + "Student Name: " + "Student Age: " + s1.age);
        System.out.println("Student college ID: " + s2.collegeID + "Student Name : " + s2.Name + "Student Name: " + "Student Age: " + s2.age);
        System.out.println("Student college ID: " + s3.collegeID + "Student Name : " + s3.Name + "Student Name: " + "Student Age: " + s3.age);
        
        House h1 = new House();
        h1.Gate();
        h1.HouseOwner = "Safal";
        h1.HouseColor = "Blue";
        h1.HouseLocation = "Handigaun";
        h1.HouseModel = "Traditional";
        h1.HouseNum = 001;
        
        System.out.println("House Owner: " + h1.HouseOwner + "House Color : " + h1.HouseColor + "House Location: " + h1.HouseLocation + "House Model: " + h1.HouseModel + "house Num: " + h1.HouseNum);
    }
}