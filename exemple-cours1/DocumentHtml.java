public class DocumentHtml implements Document {
    private String contenu;

    public int setContenu(String contenu) {
        this.contenu = contenu;
        System.out.println("HTML : contenu fixé = " + contenu);
        return 0;
    }

    public int dessine() {
        System.out.println("HTML : dessin du document");
        return 0;
    }

    public int imprime() {
        System.out.println("HTML : impression directe");
        return 0;
    }
}