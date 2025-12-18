//Q6. Write a Java Program to check whether four sides form a square or rectangle.
public class gb6{
    public static void main(String[] args) {
        int side1=4;
        int side2=4;
        int side3=4;
        int side4=4;
        if(side1==side2 && side2==side3 && side3==side4){
            System.out.println("The sides form a Square");
        }else if(side1==side3 && side2==side4){
            System.out.println("The sides form a Rectangle");
        }else{
            System.out.println("The sides do not form a Square or Rectangle");
        }
    }
}