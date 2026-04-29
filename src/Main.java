import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Génération  d'un nombre aléatoire entre 1 et 100
        int Nombre_a_deviner = (int) (Math.random() * 100) + 1;

        //Scanner pour lire les entrées utilisateur
        Scanner scanner = new Scanner(System.in);

        // Nombre d'essais maximum
        int essai_max = 10;
        int essai = 0;
        boolean reussite = false;

        System.out.println("Bienvenue dans le jeu du nombre à deviner !");
        System.out.println("J'ai choisi un nombre entre 1 et 100.");
        System.out.println("Tu as " + essai_max + " essais pour le trouver.");

        // Boucle des essais
        while (essai < essai_max && !reussite) {
            System.out.print("Essai n°" + (essai + 1) + " : ");
            int deviner = scanner.nextInt();
            essai++;

            if (deviner == Nombre_a_deviner) {
                reussite = true;
                System.out.println("🎉 Bravo ! Tu as trouvé le nombre " + Nombre_a_deviner + " en " + essai + " essais !");
            } else if (deviner < Nombre_a_deviner) {
                System.out.println("📈 C'est plus grand !");
            } else {
                System.out.println("📉 C'est plus petit !");
            }
        }

        //l'utilisateur n'a pas gagné
        if (!reussite) {
            System.out.println("😞 Dommage ! Tu as utilisé tes " + essai_max + " essais.");
            System.out.println("Le nombre à deviner était : " + Nombre_a_deviner);
        }

        scanner.close();
    }
}