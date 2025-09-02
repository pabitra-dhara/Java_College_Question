//18. Write a program to demonstrate numeric overflow in Java.
public class q18 {
    public static void main(String[] args) {
        int a=Integer.MAX_VALUE;
        System.out.println("Max int value:"+a);
        int b=a+1;
        System.out.println("After overflow:"+b);
        byte c=Byte.MAX_VALUE;
        System.out.println("\nMax byte value:"+c);
        byte d=(byte)(c+1);
        System.out.println("After overflow:"+d);
        long e=Long.MAX_VALUE;
        System.out.println("\nMax long value:"+e);
        long f=e+1;
        System.out.println("After overflow:"+f);
    }
}
