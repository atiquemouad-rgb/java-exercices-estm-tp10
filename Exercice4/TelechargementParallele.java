package Exercice4;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public class TelechargementParallele {
    public static void main(String[] args)
            throws IOException, InterruptedException, ExecutionException {

        // 1. Ouvrir le fichier binaire et récupérer sa taille
        File fichierSource = new File("source.pdf"); // À remplacer par votre fichier (image, PDF...)
        File fichierDest = new File("reconstruit.pdf");

        if (!fichierSource.exists()) {
            System.out.println("Fichier source introuvable : " + fichierSource.getPath());
            return;
        }

        long tailleFichier = fichierSource.length();
        int nbSegments = 4;
        System.out.println("Taille du fichier : " + tailleFichier + " octets, " + nbSegments + " segments");

        // 2 & 3. Calcul de la taille de base et création du pool de N threads
        long tailleSegment = tailleFichier / nbSegments;
        ExecutorService pool = Executors.newFixedThreadPool(nbSegments);
        List<Future<byte[]>> futures = new ArrayList<>();

        try {
            // 4. Découper en segments et soumettre les tâches Callable<byte[]>
            for (int i = 0; i < nbSegments; i++) {
                long debut = i * tailleSegment;
                long fin = (i == nbSegments - 1) ? tailleFichier - 1 : debut + tailleSegment - 1;
                int longueur = (int) (fin - debut + 1);

                System.out.println("Segment " + i + " : octets " + debut + " à " + fin);

                Callable<byte[]> tache = () -> {
                    try (RandomAccessFile raf = new RandomAccessFile(fichierSource, "r")) {
                        raf.seek(debut);
                        byte[] segment = new byte[longueur];
                        raf.readFully(segment);
                        return segment;
                    }
                };

                futures.add(pool.submit(tache));
            }

            // 5. Récupérer les segments dans l'ordre et écrire le fichier reconstruit
            try (FileOutputStream fos = new FileOutputStream(fichierDest)) {
                for (Future<byte[]> future : futures) {
                    byte[] segment = future.get();
                    fos.write(segment);
                }
            }
        } finally {
            pool.shutdown();
        }

        // 6. Vérifier octet par octet que les deux fichiers sont identiques
        byte[] octetsSource = Files.readAllBytes(fichierSource.toPath());
        byte[] octetsDest = Files.readAllBytes(fichierDest.toPath());
        boolean identique = Arrays.equals(octetsSource, octetsDest);

        System.out.println("Fichier reconstruit identique à la source : " + identique);
    }

}
