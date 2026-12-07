package difference;

public class Administrateur extends Personne {

	private Stock stock;

	public Administrateur(String nom, int age, String telephone) {
		super(nom, age, telephone);
		this.stock = new Stock();
	}

	public Administrateur(String nom, int age, String telephone, Stock stock) {
		super(nom, age, telephone);
		this.stock = stock;
	}

	public Stock getStock() {
		return stock;
	}

	public void setStock(Stock stock) {
		this.stock = stock;
	}

	public void ajouterArticle(Element e, long quantite) {
		stock.ajouterArticle(e, quantite);
	}

	public void ajouterArticle(int id, String nom, String reference, double prix, long quantite) {
		stock.ajouterArticle(id, nom, reference, prix, quantite);
	}

	public void modifierArticle(int id, String reference, String nom, double prix, long quantite) {
		stock.modifierArticle(id, reference, nom, prix, quantite);
	}

	public void supprimerArticle(String reference) {
		stock.supprimerArticle(reference);
	}

	public void afficherStock() {
		System.out.println(stock);
	}

	@Override
	public String toString() {
		return super.toString() + "Stock : " + stock;
	}

}
