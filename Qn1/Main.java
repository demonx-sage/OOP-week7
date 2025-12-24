package Qn1;

public class Main{
    public static void main(String[] args){
        
        Book b1 = new Book();
        Book b2 = new Book();
        
        b1.Title = "Seto Bagh";
        b1.Author = "Safal";
        b1.BookPrice = 200.00;
        
        b2.Title = "Jhola";
        b2.Author = "Jonas";
        b2.BookPrice = 250.00;
        
        System.out.println("Title : " + b1.Title + "Author : " +b1.Author + "Book Price : " +b1.BookPrice);
        System.out.println("Title : " + b2.Title + "Author : " +b2.Author + "Book Price : " +b2.BookPrice);
    }
}