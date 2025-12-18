//Q12. Java Program to check whether the last digit of a number is odd or even
public class cs12{
    public static void main(String[] args) {
        int n=567;
        int lastDigit=n%10;
        if(lastDigit%2==0){
            System.out.println("Last digit "+lastDigit+" is Even");
        }else{
            System.out.println("Last digit "+lastDigit+" is Odd");
        }
    }}