//Q20.Java Program to check whether the ASCII value of a character is even or odd.
public class cs20{
    public static void main(String[] args) {
        char ch='A';
        int asciiValue=(int)ch;
        if(asciiValue%2==0){
            System.out.println("ASCII value of '"+ch+"' which is "+asciiValue+" is Even");
        }else{
            System.out.println("ASCII value of '"+ch+"' which is "+asciiValue+" is Odd");
        }
    }}