import java.util.Scanner;

class SimpleInterest{
    public static void main(String[] args){
        Scanner abc = new Scanner(System.in);
        System.out.println("Enter the principle :");
        int P = abc.nextInt();
        System.out.println("Enter the rate :");
        int R = abc.nextInt();
        System.out.println("Enter the time :");
        int T = abc.nextInt();
        int si =(P*R*T)/100;
        System.out.println("Simple interest is :"+si);
    }
}