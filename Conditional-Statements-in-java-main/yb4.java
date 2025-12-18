//Q4.Java Program to check whether two given years have the same last digit.
public class yb4{
    public static void main(String[] args) {
        int year1=2021;
        int year2=1991;
        if(year1%10==year2%10){
            System.out.println(year1+" and "+year2+" have the same last digit");
        }else{
            System.out.println(year1+" and "+year2+" do not have the same last digit");
        }
    }
}