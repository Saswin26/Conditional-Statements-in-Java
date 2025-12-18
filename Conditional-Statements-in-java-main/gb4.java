//Q4. Java Program to check whether the sum of three angles forms a valid triangle.
public class gb4{
    public static void main(String[] args) {
        int angle1=60;
        int angle2=60;
        int angle3=60;
        if(angle1 + angle2 + angle3 == 180){
            System.out.println("The angles form a valid triangle");
        }else{
            System.out.println("The angles do not form a valid triangle");
        }
    }
}