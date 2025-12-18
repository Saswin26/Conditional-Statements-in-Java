//Q3. Java Program to check whether a point (x, y) lies in which quadrant
public class gb3{
    public static void main(String[] args) {
        int x=5;
        int y=-3;   
        if(x>0 && y>0){
            System.out.println("The point ("+x+", "+y+") lies in the First Quadrant");
    }else if(x<0 && y>0){
            System.out.println("The point ("+x+", "+y+") lies in the Second Quadrant");
        }else if(x<0 && y<0){
            System.out.println("The point ("+x+", "+y+") lies in the Third Quadrant");
        }else if(x>0 && y<0){
            System.out.println("The point ("+x+", "+y+") lies in the Fourth Quadrant");
        }else if(x==0 && y!=0){
            System.out.println("The point ("+x+", "+y+") lies on the Y-Axis");
        }else if(y==0 && x!=0){
            System.out.println("The point ("+x+", "+y+") lies on the X-Axis");
        }else{
            System.out.println("The point ("+x+", "+y+") is at the Origin");
        }
    }

}