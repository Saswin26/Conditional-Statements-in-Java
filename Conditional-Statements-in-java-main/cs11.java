//Q11. Java Program to check whether the first digit of a 3 digit number is odd or even
public class cs11{
    public static void main(String[] args) {
        int n=345;
        int firstDigit=n/100;
        if(firstDigit%2==0){
            System.out.println("First digit "+firstDigit+" is Even");
        }else{
            System.out.println("First digit "+firstDigit+" is Odd");
        }
    }}