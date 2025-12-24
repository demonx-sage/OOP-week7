package Qn5;

public class Mobile{
    
    String Brand;
    int Price;
    
    Mobile(String Brand, int Price){
        this.Brand = Brand;
        this.Price = Price;
    }
    
    void isAffordable(){
        if(Price < 20000){
            System.out.println(Brand + "is affordable");
        }
        else{
            System.out.println(Brand + "is not affordable");
        }
    }
}