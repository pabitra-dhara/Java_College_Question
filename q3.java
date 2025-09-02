//3. Write a program to swap two numbers using a third variable.
public class q3 {
    public static void main(String[] args){
        int a=10;
        int b=20;
        System.out.println("Before swapping a="+a+" b="+b);
        int c=a;
        a=b;
        b=c;
        System.out.println("After swapping a="+a+" b="+b);
    }
}
