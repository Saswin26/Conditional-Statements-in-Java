//Q3. Java Program to check whether a character is alphabet or not
public class cb3{
    public static void main(String[] args) {
        char ch='G';
        if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')){
            System.out.println(ch+" is an Alphabet");
        }else{
            System.out.println(ch+" is not an Alphabet");
        }
    }}