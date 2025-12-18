//Q19. Java Program to check whether the product of two numbers is positive or negative
public class cs19{
    public static void main(String[] args) {
        int a=-4;
        int b=5;
        int product=a*b;
        if(product>0){
            System.out.println("The product of "+a+" and "+b+" is Positive");
        }else if(product<0){
            System.out.println("The product of "+a+" and "+b+" is Negative");
        }else{
            System.out.println("The product is Zero");
        }
    }}