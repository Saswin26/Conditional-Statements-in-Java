//Q5. Java Program to check whether three sides form a valid triangle
public class gb5{
    public static void main(String[] args) {
        int side1=3;
        int side2=4;
        int side3=5;
        if(side1 + side2 > side3 && side2 + side3 > side1 && side3 + side1 > side2){
            System.out.println("The sides form a valid triangle");
        }else{
            System.out.println("The sides do not form a valid triangle");
        }
    }
}