//Q8.Java Program to find whether the last digit of given number is divisible by 3
public class cs8{
    public static void main(String[] args) {
        int n=123;
        int lastDigit=n%10;
        if(lastDigit%3==0){
            System.out.println("Last digit "+lastDigit+" is divisible by 3");
        }else{
            System.out.println("Last digit "+lastDigit+" is not divisible by 3");
        }
    }
}