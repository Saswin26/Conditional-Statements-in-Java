//Q3.Java Program to check whether the first two digits and last two digits of a year are equal.
public class yb3{
    public static void main(String[] args) {
        int year=2022;
        int firstTwoDigits=year/100;
        int lastTwoDigits=year%100;
        if(firstTwoDigits==lastTwoDigits){
            System.out.println(year+" has equal first two digits and last two digits");
        }else{
            System.out.println(year+" does not have equal first two digits and last two digits");
        }
    }
}