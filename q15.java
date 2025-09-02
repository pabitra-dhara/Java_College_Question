//15. Write a program to show memory allocation difference between primitive and reference variables.
public class q15 {
    public static int modifyPrimitive(int num) {
        num=60;
        return num;
    }
    public static void modifyReference(int[] arr) {
        arr[0]=100;
    }
    public static void main(String[] args) {
        int a=25;
        int b=modifyPrimitive(a);
        int[] arr1={50,55,89};
        modifyReference(arr1);
        System.out.println("Primitive variables:a"+a+",b="+b);
        System.out.println("Reference variables:arr1[0]="+arr1[0]);
    }

}
