public class ServeurWeb {
    static void traiter(Document d, String contenu) {
        d.setContenu(contenu);
        d.dessine();
        d.imprime();
    }

    public static void main(String[] args) {
        System.out.println("--- Document HTML ---");
        traiter(new DocumentHtml(), "Facture HTML");

        System.out.println("--- Document PDF ---");
        traiter(new DocumentPdf(), "Bon de livraison PDF");
    }
}