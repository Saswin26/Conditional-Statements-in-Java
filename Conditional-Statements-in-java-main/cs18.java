//Q18. Java Program to check whether a number is a single-digit, two-digit, or three-digit number
public class cs18{
    public static void main(String[] args) {
        int n=256;
        if(n>=0 && n<=9){
            System.out.println(n+" is a single-digit number");
        }else if(n>=10 && n<=99){
            System.out.println(n+" is a two-digit number");
        }else if(n>=100 && n<=999){
            System.out.println(n+" is a three-digit number");
        }else{
            System.out.println(n+" is not a single-digit, two-digit, or three-digit number");
        }
    }}