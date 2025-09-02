//10. Write a program to find the area of a circle using a final variable for PI.

import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius of circle: ");
        int r=sc.nextInt();
        final double PI = 3.14159;
        System.out.println("Area of circle: " + (PI * r * r));

    }
}
