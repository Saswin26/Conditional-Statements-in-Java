//Q17. Java Program to check whether two numbers have the same last digit
public class cs17{
    public static void main(String[] args) {
        int a=123;
        int b=453;
        int lastDigitA=a%10;
        int lastDigitB=b%10;
        if(lastDigitA==lastDigitB){
            System.out.println(a+" and "+b+" have the same last digit "+lastDigitA);
        }else{
            System.out.println(a+" and "+b+" do not have the same last digit");
        }
    }}