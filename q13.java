//13. Write a program to show the difference between static and instance variables.
public class q13 {
    static int a=10;
    int b=20;
   public static void main(String[] args) {
    a=30;
    System.out.println("Static variables can be accessed directly:"+a);
    q13 obj=new q13();
    obj.b=40;
    System.out.println("Non-static variables can be accessed using object reference:"+obj.b);
   } 
}
