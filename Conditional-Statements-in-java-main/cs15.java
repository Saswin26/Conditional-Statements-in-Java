//Q15. Java Program to check whether a number is divisible by either 3 or 7
public class cs15{
    public static void main(String[] args) {
        int n=14;
        if(n%3==0 || n%7==0){
            System.out.println(n+" is divisible by either 3 or 7");
        }else{
            System.out.println(n+" is not divisible by either 3 or 7");
        }
    }}