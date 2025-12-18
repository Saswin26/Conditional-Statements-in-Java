//Q2. Java Program to check whether a triangle is right-angled or not
public class gb2{
    public static void main(String[] args) {
        int a=3;
        int b=4;
        int c=5;
        if(a*a + b*b == c*c || b*b + c*c == a*a || c*c + a*a == b*b){
            System.out.println("The triangle is Right-Angled");
        }else{
            System.out.println("The triangle is not Right-Angled");
        }
    }
}