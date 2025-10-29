public class Panier {
    private LignePanier[] lignes;
    private int taille;

    public Panier() {
        lignes = new LignePanier[5];
        taille = 0;
    }

    private void agrandir() {
        LignePanier[] nouveau = new LignePanier[lignes.length + 5];
        System.arraycopy(lignes, 0, nouveau, 0, lignes.length);
        lignes = nouveau;
    }

    public void ajouterAuPanier(Article article, int qte) {
        if (qte <= 0) throw new IllegalArgumentException("Quantité invalide.");
        if (qte > article.getStock())
            throw new IllegalArgumentException("Stock insuffisant pour l’article " + article.getId());

        for (int i = 0; i < taille; i++) {
            if (lignes[i].getArticle().getId().equals(article.getId())) {
                lignes[i].ajouterQuantite(qte);
                article.setStock(article.getStock() - qte);
                return;
            }
        }

        if (taille == lignes.length) agrandir();
        lignes[taille++] = new LignePanier(article, qte);
        article.setStock(article.getStock() - qte);
    }

    public boolean supprimerDuPanier(String id) {
        for (int i = 0; i < taille; i++) {
            if (lignes[i].getArticle().getId().equals(id)) {
                lignes[i].getArticle().setStock(lignes[i].getArticle().getStock() + lignes[i].getQuantite());
                for (int j = i; j < taille - 1; j++) lignes[j] = lignes[j + 1];
                lignes[--taille] = null;
                return true;
            }
        }
        return false;
    }

    public int totalBrut() {
        int total = 0;
        for (int i = 0; i < taille; i++) total += lignes[i].sousTotal();
        return total;
    }

    public void afficherPanier() {
        System.out.println("\n[PANIER]");
        for (int i = 0; i < taille; i++) System.out.println(lignes[i]);
        System.out.println("Total brut : " + totalBrut() + " cts");
    }

    public String genererRecu(String code, int reduction) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== REÇU KendiFood =====\n");
        for (int i = 0; i < taille; i++) {
            sb.append(lignes[i].getArticle().getId())
              .append(" x").append(lignes[i].getQuantite())
              .append(" -> ").append(lignes[i].sousTotal()).append(" cts\n");
        }
        int brut = totalBrut();
        sb.append("Total brut : ").append(brut).append(" cts\n");
        if (code != null) {
            int net = brut - (brut * reduction / 100);
            sb.append("Code appliqué : ").append(code)
              .append(" (-").append(reduction).append("%)\n")
              .append("Total à payer : ").append(net).append(" cts\n");
        }
        return sb.toString();
    }
}
