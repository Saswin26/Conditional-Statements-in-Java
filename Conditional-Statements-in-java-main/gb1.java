//Q1. Java Program to check whether a triangle is equilateral, isosceles, or scalene
public class gb1{
    public static void main(String[] args) {
        int a=5;
        int b=5;
        int c=8;
        if(a==b && b==c){
            System.out.println("The triangle is Equilateral");
    }else if(a==b || b==c || c==a){
            System.out.println("The triangle is Isosceles");
        }else{
            System.out.println("The triangle is Scalene");
        }
    }
}
