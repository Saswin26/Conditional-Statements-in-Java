//Q2. Java Program to check whether a given character is uppercase, lowercase, digit, or special symbol
public class cb2{
    public static void main(String[] args) {
        char ch='@';
        if(ch>='A' && ch<='Z'){
            System.out.println(ch+" is an Uppercase letter");
        }else if(ch>='a' && ch<='z'){
            System.out.println(ch+" is a Lowercase letter");
        }else if(ch>='0' && ch<='9'){
            System.out.println(ch+" is a Digit");
        }else{
            System.out.println(ch+" is a Special Symbol");
        }
    }}