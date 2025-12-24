package Qn4;

public class Main{
    public static void main(String[] args){
        
        Laptop l1 = new Laptop("Hp", 8, 30000);
        Laptop l2 = new Laptop("Lenovo", 24, 50000);
        Laptop l3 = new Laptop("Acer", 4, 70000);
        if(l1.RAM > 8){
            System.out.println(l1.Brand);
        }
        if(l2.RAM > 8){
            System.out.println(l2.Brand);
        }
        if(l3.RAM > 8){
            System.out.println(l3.Brand);
        }
    }
}