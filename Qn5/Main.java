package Qn5;

public class Main{
    public static void main(String[] args){
        
        Mobile m1 = new Mobile("Nokia", 10000);
        Mobile m2 = new Mobile("Samsung", 50000);
        Mobile m3 = new Mobile("Apple", 100000);

        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
    }
}