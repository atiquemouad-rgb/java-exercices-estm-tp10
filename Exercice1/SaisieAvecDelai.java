package Exercice1;

import java.util.Scanner;
import java.util.concurrent.*;

public class SaisieAvecDelai {
    public static void main(String[] args) throws Exception{
        System.out.println("entrer votre nom");
        Scanner scanner = new Scanner(System.in);
        Callable<String> name = ()-> scanner.nextLine();
        ExecutorService executor  = Executors.newSingleThreadExecutor();
        Future<String> results = executor.submit(name);
        try {
           String nom = results.get(5, TimeUnit.SECONDS);
            System.out.println("Bienvenue "+nom);
        }catch (TimeoutException e){
            System.out.println("temps terminer");
            executor.shutdown();
            System.exit(0);
        }
        executor.shutdown();
    }
}