package On6;

public class Result{
    
    double sub1Marks;
    double sub2Marks;
    double sub3Marks;
    
    Result(double sub1Marks, double sub2Marks, double sub3Marks){
        this.sub1Marks = sub1Marks;
        this.sub2Marks = sub2Marks;
        this.sub3Marks = sub3Marks;
    }
    
    double calculateTotal(){
        return sub1Marks + sub2Marks + sub3Marks;
    }
    
    double calculatePercentage(){
        return (calculateTotal() / 300) * 100;
    }
    
    void display(){
        System.out.println("Subject 1 : " + sub1Marks);
        System.out.println("Subject 2 : " + sub2Marks);
        System.out.println("Subject 3 : " + sub3Marks);
        System.out.println("Total Marks : " + calculateTotal());
        System.out.println("Percentage : " + calculatePercentage() + "%");
        System.out.println();
    }
}
