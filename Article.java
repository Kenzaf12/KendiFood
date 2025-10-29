public class Article {
    private String id;
    private String libelle;
    private int prixCentimes;
    private int stock;

    public Article(String id, String libelle, int prixCentimes, int stock) {
        if (id == null || id.isEmpty() || libelle == null || libelle.isEmpty() || prixCentimes < 0 || stock < 0)
            throw new IllegalArgumentException("Valeurs invalides pour l'article.");
        this.id = id;
        this.libelle = libelle;
        this.prixCentimes = prixCentimes;
        this.stock = stock;
    }

    public String getId() { return id; }
    public String getLibelle() { return libelle; }
    public int getPrixCentimes() { return prixCentimes; }
    public int getStock() { return stock; }

    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock négatif interdit.");
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-15s | %5d cts | stock=%d", this.id, this.libelle, this.prixCentimes, this.stock);
    }
}
