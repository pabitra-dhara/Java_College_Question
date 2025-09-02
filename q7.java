//7. Write a program to print default values of instance variables in a class.
class instanceVar {
    int a;
    float b;
    String c;
    double d;
    char e;
    boolean f;
}
public class q7 {
    public static void main(String[] args) {
        instanceVar obj=new instanceVar();
        System.out.println("Default value of all instance variables:");
        System.out.println("Integer:"+obj.a);
        System.out.println("Float:"+obj.b);
        System.out.println("String:"+obj.c);
        System.out.println("Double:"+obj.d);
        System.out.println("Character:"+obj.e);
        System.out.println("Boolean:"+obj.f);
    }
}
