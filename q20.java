//20. Write a program to declare a volatile variable and explain its use in multithreading.
public class q20 {
    private static volatile boolean flag=false;
    
    public static void main(String[] args) throws InterruptedException{
        Thread writerThread=new Thread(()->{
            try {
                Thread.sleep(2000);
                flag = true;
                System.out.println("Flag set to true by writer thread.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        
        Thread readerThread=new Thread(()->{
            while(!flag) {
            }
            System.out.println("Flag is now true! Reader thread can stop.");
        });
        
        writerThread.start();
        readerThread.start();
        
        writerThread.join();
        readerThread.join();
    }
}
