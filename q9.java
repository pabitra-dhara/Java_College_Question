//9. Write a program to demonstrate autoboxing and unboxing.
public class q9 {
    public static void main(String[] args) {
        int a = 5;
        Integer b= a;  
        System.out.println("Autoboxing:" + b);

        Integer c = 20;
        int d = c;  
        System.out.println("Unboxing:" + d);
    }
}
