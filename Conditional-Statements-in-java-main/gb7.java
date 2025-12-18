//Q7. Java Program to calculate the distance between two points (x1,y1) and (x2,y2).
public class gb7{
    public static void main(String[] args) {
        int x1=2, y1=3, x2=5, y2=7;
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("The distance between the points (" + x1 + "," + y1 + ") and (" + x2 + "," + y2 + ") is: " + distance);
    }
}
