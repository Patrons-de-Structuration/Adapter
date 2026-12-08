public class DocumentPdf implements Document {
    private ComposantPdf outilPdf = new ComposantPdf();

    public int setContenu(String contenu) {
        return outilPdf.pdfFixeContenu(contenu);
    }

    public int dessine() {
        outilPdf.pdfPrepareAffichage();
        outilPdf.pdfRafraichir();
        return outilPdf.pdfTermineAffichage();
    }

    public int imprime() {
        return outilPdf.pdfEnvoieImprimante();
    }
}