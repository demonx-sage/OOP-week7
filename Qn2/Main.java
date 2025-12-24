package Qn2;

public class Main{
    public static void main(String[] args){
        
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();
        
        r1.length = 20;
        r1.breadth = 20;
        
        r2.length = 30;
        r2.breadth = 30;
        
        System.out.println("Length : " + r1.length + "Breadth : " + r1.breadth);
        System.out.println("Length : " + r2.length + "Breadth : " + r2.breadth);
        
        System.out.println("Area of rectangle : " +r1.length*r1.breadth);
        System.out.println("Area of rectangle : " +r2.length*r2.breadth);
    }
}