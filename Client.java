package difference;


import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Client extends Personne {

    private ArrayList<Element> panier;

    
    public Client(String nom, int age, String telephone,
                  ArrayList<Element> panier) {

        super(nom, age, telephone);
        this.panier = panier;
    }

    
    public Client(String nom, int age, String telephone) {

        super(nom, age ,telephone);
        this.panier = new ArrayList<Element>();
    }

    
    public ArrayList<Element> getPanier() {
        return panier;
    }

    
    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }
    
    public Element trouverArticle(String reference) {

        for (Element e : panier) {

            if (e.getArticle().getReference().equals(reference)) {
                return e;
            }
        }

        return null;
    }
    public void ajouterAuPanier(Stock stock, String reference, long quantite) {

        Element e = stock.trouverArticle(reference);

        if (e != null && e.getQuantite() >= quantite && quantite > 0) {

            Element exist = trouverArticle(reference);

            if (exist != null) {
                exist.setQuantite(exist.getQuantite() + quantite);
            } else {
                panier.add(new Element(
                    e.getArticle().getId(),
                    e.getArticle().getNom(),
                    e.getArticle().getReference(),
                    e.getArticle().getPrix(),
                    quantite
                ));
            }
        }
    }
    public void mettreAjourQuantite(String reference, long quantite) {

        Element e = trouverArticle(reference);

        if (e != null && quantite > 0) {
            e.setQuantite(quantite);
        }
    }
    public void supprimerArticle(String reference) {

        Element e = trouverArticle(reference);

        if (e != null) {
            panier.remove(e);
        }
    }
    public void annulerCommande() {
    	panier.clear();
    }
    @Override
    public String toString() {

        return super.toString() + "Panier : " + panier;
    }
    public void afficherMonPanier() {
        System.out.println(this.toString());
    }
    
    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }
    public void finaliserCommande(Stock stock) {

        double total = 0;

        for (Element e : panier) {

            Element disponible =
                stock.trouverArticle(e.getArticle().getReference());

            if (disponible == null ||
                disponible.getQuantite() < e.getQuantite()) {

                System.out.println("Stock insuffisant !");
                return;
            }
        }

        for (Element e : panier) {

            total += e.getArticle().getPrix() * e.getQuantite();

            stock.decrementerQuantiteArticle(
                e.getArticle().getReference(),
                e.getQuantite()
            );
        }

        System.out.println("Total de la commande : " + total);

        annulerCommande();
    }

private static int idFacture = 0;

double genererFacture() {
    double total = 0;

    String facture = "Article\tQuantite\tPrix unitaire\n";

    String path = "/home/marwa/eclipse-workspace/TechStore/factures/";
    String file = path + "Facture_" + idFacture + ".txt";

    for (Element e : getPanier()) {

        total += e.getPrixArticle() * e.getQuantite();

        facture += e.calculerReference(nom)  + e.getQuantite()+ "\t\t\t" + e.getPrixArticle() + "\n";
    }

    facture += "\n--------------------------------\n"
            + "\t\tTotal :\t" + total;

    BufferedWriter br;

    try {
        br = new BufferedWriter(new FileWriter(file));
        br.write(facture + "\n\n");
        br.close();

    } catch (IOException e) {
        e.printStackTrace();
    }

    idFacture++;

    return total;
}

    
    
    
}
