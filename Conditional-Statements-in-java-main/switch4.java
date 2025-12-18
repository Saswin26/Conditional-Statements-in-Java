//Q4.Write a Java Program using switch case to print the season based on month number(Winter, Spring, Summer, Autumn).
public class switch4 {
    public static void main(String[] args) {
        int month = 4; // Example month number
        String season;

        switch (month) {
            case 12:
            case 1:
            case 2:
                season = "Winter";
                break;
            case 3:
            case 4:
            case 5:
                season = "Spring";
                break;
            case 6:
            case 7:
            case 8:
                season = "Summer";
                break;
            case 9:
            case 10:
            case 11:
                season = "Autumn";
                break;
            default:
                season = "Invalid month number";
                break;
        }

        System.out.println("Month " + month + " is in the: " + season);
    }
}