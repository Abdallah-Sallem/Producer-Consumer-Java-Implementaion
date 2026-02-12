public class Cons extends Thread {
    static int out = 0;

    public void run() {
        try {
            Test.nbElt.acquire();
            Test.S.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        prelever();
        Test.S.release();
        Test.nbPlaceVide.release();
    }

    void prelever() {
        int y = Test.tampon[out];
        System.out.println("con à prelve"+y);
        out = (out + 1) % Test.N;


    }
}
