import java.util.Scanner;

class RectangleArea{
    public static void main(String[] args){
        Scanner abc = new Scanner(System.in);
        System.out.println("Enter the length of the Rectangle :");
        int L = abc.nextInt();
        System.out.println("Enter the width of the Rectangle :");
        int W = abc.nextInt();
        int area = L*W;
        System.out.println("Area of the Rectangle is :"+area);
    }
}