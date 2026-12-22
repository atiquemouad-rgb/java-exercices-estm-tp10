package Exercice2;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class ListePartagees {
    public static void main(String[] args) throws Exception {
        ArrayList<Integer> numberArr=new ArrayList<>();
        Vector<Integer> numberVect =  new Vector<>();
        remplire(numberVect);
        remplire(numberArr);
        System.out.println("Array list "+numberArr.size());
        System.out.println("Vector "+ numberVect.size());
    }

    public static void remplire(List<Integer> list) throws Exception {
        Thread tr1 = new Thread(()->{
            for(int i =1;i<=1000;i++){
                list.add(i);
            }
        },"tr1");
        Thread tr2 = new Thread(()->{
            for(int i =1;i<=1000;i++){
                list.add(i);
            }
        },"tr2");
        tr1.start();
        /*tr1.join();*/
        tr1.join();

        tr2.start();
        tr2.join();


    }

}
