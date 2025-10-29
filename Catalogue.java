public class Catalogue {
    private Article[] articles;
    private int taille;

    public Catalogue() {
        this.articles = new Article[10];
        this.taille = 0;
    }

    public void ajouterArticle(Article a) {
        if (taille == articles.length) agrandirCatalogue();
        articles[taille++] = a;
    }

    public int trouverIndexParId(String id) {
        for (int i = 0; i < taille; i++) {
            if (articles[i].getId().equals(id)) return i;
        }
        return -1;
    }

    public Article trouverParId(String id) {
        int index = trouverIndexParId(id);
        return index == -1 ? null : articles[index];
    }

    private void agrandirCatalogue() {
        Article[] nouveau = new Article[articles.length + 5];
        System.arraycopy(articles, 0, nouveau, 0, articles.length);
        articles = nouveau;
    }

    public void afficherCatalogue() {
        System.out.println("\n[CATALOGUE]");
        for (int i = 0; i < taille; i++) System.out.println(articles[i]);
    }
}
