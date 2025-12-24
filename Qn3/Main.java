package Qn3;

public class Main{
    public static void main(String[] args){
        
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();
        
        e1.AttributeID = "ss40";
        e1.Name = "Safal";
        e1.Salary = 50000;
        
        e2.AttributeID = "ss50";
        e2.Name = "Saish";
        e2.Salary = 60000;

        e3.AttributeID = "ss60";
        e3.Name = "Ujjen";
        e3.Salary = 55000;

        Employee highest = e2;
        
        if(e2.Salary > e1.Salary){
            System.out.println("AttributeID : " + e2.AttributeID + "Name : " + e2.Name + "Salary : " + e2.Salary);
        }
        else{
            System.out.println("This salary is not the highest.");
        }
    }
}