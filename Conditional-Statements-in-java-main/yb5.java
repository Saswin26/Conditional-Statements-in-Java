//Q5.Write a Java Program to check whether a given year and month combination is valid and print the number of days in that month (consider leap years for February).
public class yb5{
    public static void main(String[] args) {
        int year=2020;
        int month=2;
        int daysInMonth;
        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        switch(month){
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                daysInMonth = 31;
                break;
            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;
            case 2:
                daysInMonth = isLeapYear ? 29 : 28;
                break;
            default:
                System.out.println("Invalid month");
                return;
        }
        System.out.println("Year: " + year + ", Month: " + month + " has " + daysInMonth + " days.");
    }
}