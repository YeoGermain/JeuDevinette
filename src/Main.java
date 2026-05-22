import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Initialisation des variables du jeu
        int nombre = (int)(Math.random() * 100) + 1;
        int choix;
        int i = 10;
        boolean gagner = false;

        // Scanner pour récupérer les saisies utilisateur
        Scanner scanner = new Scanner(System.in);

        // générer le nombre aléatoire
        System.out.println("Je pense à un nombre entre 1 et 100.\nEssayez de le deviner");

        // Boucle principale du jeu :
        // continue tant que le joueur possède des tentatives
        do {

            System.out.println(i + " chances restantes.");

            try {

                // Lecture de la proposition du joueur
                System.out.print("Entrez un nombre : ");
                choix = scanner.nextInt();

                // Vérification de la proposition
                if (choix < nombre) {

                    System.out.println("Nombre proposé plus grand");
                    i--;

                } else if (choix > nombre) {

                    System.out.println("Nombre proposé plus petit");
                    i--;

                } else {

                    // Le joueur a trouvé le bon nombre
                    System.out.println("Bravo ! Vous avez gagné !");
                    gagner = true;
                    break;
                }
                // Gestion des erreurs de saisie
            } catch (Exception exception) {
                System.out.println("Mauvaise saisie! Réessayez!");

                // Nettoyage du buffer du scanner
                scanner.nextLine();

            }

        } while (i > 0);

        // Affichage du message de défaite
        if (!gagner) {

            System.out.println("Chances épuisées.");
            System.out.println("Le nombre était : " + nombre);

        }


    }
}