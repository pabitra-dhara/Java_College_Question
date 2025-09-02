//19. Write a program to check if a long value can be stored in a float variable and display the result.
public class q19 {
    public static void main(String[] args) {
        long a=9223372036854775807L;
        float b=(float)a;
        if(a==(long)b){
            System.out.println("The long value can be safely stored in a float.");
        }else{
            System.out.println("The long value cannot be safely stored in a float.");
        }
        System.out.println("Original long value:"+a);
        System.out.println("Converted float value:"+b);
    }
}
