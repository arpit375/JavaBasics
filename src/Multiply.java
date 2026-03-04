import java.util.Scanner;

public class Multiply {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        double a,b,  mul;
        System.out.println("Enter 2 numbers for multiplication");
        a = sc.nextDouble();
        b = sc.nextDouble();
        mul = a * b;
        System.out.println(a+" and "+b+" multiplication equals "+mul);
    }
}
