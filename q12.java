//12. Write a program to demonstrate type promotion in arithmetic operations.
public class q12 {
    public static void main(String[] args) {
        byte a=10;
        short b=20;
        int c=30;
        long d=40L;
        float e=50.5f;
        double f=60.75;
        int result1=a+b; 
        System.out.println("byte+short="+result1);  
        long result2=c-d;
        System.out.println("int-long="+result2);
        float result3=d+e;
        System.out.println("long+float="+result3);
        double result4=e*f;
        System.out.println("float*double="+result4);
        double result5=f/c;
        System.out.println("double/int="+result5); 
    }
}
