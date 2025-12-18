//Q3.Java Program to check whether the given day number (1–7) is a weekday or weekend
public class switch3 {
    public static void main(String[] args) {
        int day = 6; // Example day number
        String dayType;

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                dayType = "Weekday";
                break;
            case 6:
            case 7:
                dayType = "Weekend";
                break;
            default:
                dayType = "Invalid day number";
                break;
        }

        System.out.println("Day " + day + " is a: " + dayType);
    }
}