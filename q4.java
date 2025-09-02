//4. Write a program to swap two numbers without using a third variable.
public class q4 {
    public static void main(String[] args){
        int a=10;
        int b=-20;
        System.out.println("Before swapping a="+a+" b="+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping a="+a+" b="+b);
    }
}
