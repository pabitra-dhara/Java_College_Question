//14. Write a program to use wrapper class methods to convert numbers to binary and hexadecimal.

import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = sc.nextInt();
        String binary = Integer.toBinaryString(num);
        String hexadecimal = Integer.toHexString(num);
        System.out.println("Number:"+num);
        System.out.println("Binary:"+binary);
        System.out.println("Hexadecimal:" +hexadecimal);
    }
}
