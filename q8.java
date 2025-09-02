//8. Write a program to demonstrate implicit and explicit type casting.
public class q8 {
    static void implicitCasting() {
        int a=10;
        long b=a;
        float c=a;
        System.out.println("Integer Value:"+a);
        System.out.println("Long Value form Integer:"+b);
        System.out.println("Float Value form Double:"+c);
    }
    static void explicitCasting() {
        double a=10.5;
        long b=(long)a;
        int c=(int)b;
        System.out.println("Double Value:"+a);
        System.out.println("Long Value form Double:"+b);
        System.out.println("Integer Value form Long:"+c);
    }
    public static void main(String[] args) {
        implicitCasting();
        explicitCasting();
    }
}