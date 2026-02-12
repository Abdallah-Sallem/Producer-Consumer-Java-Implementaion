
public class Prod extends Thread{
    static int i=0;
    public void run(){
        try {
            Test.nbPlaceVide.acquire();
            Test.S.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        deposer();
        Test.S.release();
        Test.nbElt.release();
    }
    void deposer(){
        //generer un nombre aleatoire
        int x=(int)(Math.random()*100);
        //ajouter l'element
        Test.tampon[i]=x;
        System.out.println("Prod deposé"+x);
        // incrementer l'indice
        i=(i+1)%Test.N ;

        //prob à resoudre
        // ex mutuelle entre prod et coons sur le tampon
        // t==> plein prod en attente
        // t==> vide cons attente


    }
}
