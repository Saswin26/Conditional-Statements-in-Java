//Q9.Java Program to check odd or even using bitwise operator
public class cs9{
    public static void main(String[] args) {
        int n=29;
        if((n & 1)==0){
            System.out.println(n+" is Even");
        }else{
            System.out.println(n+" is Odd");
        }
    }}