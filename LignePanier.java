public class LignePanier {
    private Article article;
    private int quantite;

    public LignePanier(Article article, int quantite) {
        if (article == null || quantite <= 0)
            throw new IllegalArgumentException("Ligne panier invalide.");
        this.article = article;
        this.quantite = quantite;
    }

    public Article getArticle() { return article; }
    public int getQuantite() { return quantite; }

    public void ajouterQuantite(int qte) {
        this.quantite += qte;
    }

    public int sousTotal() {
        return quantite * article.getPrixCentimes();
    }

    @Override
    public String toString() {
        return String.format("%-8s x%d => %d cts", article.getId(), quantite, sousTotal());
    }
}
