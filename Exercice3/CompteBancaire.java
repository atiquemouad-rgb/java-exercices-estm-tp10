package Exercice3;

public class CompteBancaire {
    private double solde;
    public CompteBancaire(double solde){
        this.solde=solde;
    }

    public synchronized void retire(double montant)  {
        while (montant >solde || montant <0){

            try {
                wait();
            } catch (Exception e) {
                System.out.println("erreur");
            }
        }

        solde-=montant;
    }

    public double getSolde() {
        return solde;
    }

    public synchronized  void deposer(double montant){
        if(montant <0){
            montant =0;
        }
        solde+=montant;
        notifyAll();
    }



}
