//Q16. Java Program to check whether a number is divisible by both 2 and 5 but not by 8.
public class cs16{
    public static void main(String[] args) {
        int n=20;
        if(n%2==0 && n%5==0 && n%8!=0){
            System.out.println(n+" is divisible by both 2 and 5 but not by 8");
        }else{
            System.out.println(n+" is not divisible by both 2 and 5 but not by 8");
        }
    }}