package Exercice3;

public class Banque {
    public static void main(String[] args) throws Exception {

        CompteBancaire compte = new CompteBancaire(0);

        Thread deposit =new Thread(()->{
            compte.deposer(400);
            compte.deposer(600);
            compte.deposer(200);
            compte.deposer(100);
        },"depot");

        Thread retire =new Thread(()->{
            compte.retire(200);
            compte.retire(1000);
        },"retire");

        deposit.start();
        deposit.join();
        retire.start();;
        retire.join();;
        System.out.println("solde attendue 100");
        System.out.println("solde final : "+compte.getSolde());


    }
}
