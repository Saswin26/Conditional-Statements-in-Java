//Q5.Java Program to find whether the given number is 3 digit number or not
public class cs5{
    public static void main(String[]args){
        int n=256;
        if(n<1000 && n>99){
            System.out.println(n+" is 3 didgit");

        }else{
            System.out.println(n+" is not 3 didgit");
        }
    }
}