import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();
        Panier panier = new Panier();

        catalogue.ajouterArticle(new Article("KIT_BOL1", "Bol végétarien", 5990, 12));
        catalogue.ajouterArticle(new Article("TOMATE3", "Tomates x3", 990, 40));

        Scanner sc = new Scanner(System.in);
        String choix;
        do {
            System.out.println("\n--- MENU KendiFood ---");
            System.out.println("1. Afficher catalogue");
            System.out.println("2. Ajouter au panier");
            System.out.println("3. Supprimer du panier");
            System.out.println("4. Afficher panier");
            System.out.println("5. Appliquer code promo");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextLine();

            try {
                switch (choix) {
                    case "1" -> catalogue.afficherCatalogue();
                    case "2" -> {
                        System.out.print("ID article : ");
                        String id = sc.nextLine();
                        System.out.print("Quantité : ");
                        int qte = Integer.parseInt(sc.nextLine());
                        Article art = catalogue.trouverParId(id);
                        if (art == null) System.out.println("Article introuvable !");
                        else panier.ajouterAuPanier(art, qte);
                    }
                    case "3" -> {
                        System.out.print("ID article à supprimer : ");
                        String id = sc.nextLine();
                        if (!panier.supprimerDuPanier(id))
                            System.out.println("Article non trouvé dans le panier.");
                    }
                    case "4" -> panier.afficherPanier();
                    case "5" -> {
                        System.out.print("Code promo : ");
                        String code = sc.nextLine();
                        int reduction = switch (code) {
                            case "KENDI10" -> 10;
                            case "KENDI20" -> 20;
                            default -> {
                                System.out.println("Code inconnu !");
                                yield 0;
                            }
                        };
                        if (reduction > 0)
                            System.out.println(panier.genererRecu(code, reduction));
                    }
                }
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        } while (!choix.equals("0"));
    }
}
