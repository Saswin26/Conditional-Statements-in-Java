//Q1. Java Program to check whether a year is a leap year or not
public class yb1{
    public static void main(String[] args) {
        int year=2020;
        if((year%4==0 && year%100!=0) || (year%400==0)){
            System.out.println(year+" is a Leap Year");
        }else{
            System.out.println(year+" is not a Leap Year");
        }
    }
}