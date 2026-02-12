import java.util.concurrent.Semaphore;

public class Test {
    public static int N = 2;
    public static int[] tampon = new int[N];
    static Semaphore nbElt = new Semaphore(0);
    static Semaphore nbPlaceVide = new Semaphore(N);
    static Semaphore S = new Semaphore(1);
    public static void main(String[] args){
        Prod p = new Prod();
        Prod p2 = new Prod();
        Prod p3 = new Prod();
        Prod p4 = new Prod();
        Cons c = new Cons();
        Cons c2 = new Cons();
        Cons c3 = new Cons();
        Cons c4 = new Cons();

        p.start();
        p2.start();
        p3.start();
        p4.start();

        c.start();
        c2.start();
        c3.start();
        c4.start();
        try{
            p.join();
            p2.join();
            p3.join();
            p4.join();
            c.join();
            c2.join();
            c3.join();
            c4.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}