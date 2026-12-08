public class ComposantPdf {
    public int pdfFixeContenu(String contenu) {
        System.out.println("PDF : fixe contenu = " + contenu);
        return 0;
    }

    public int pdfPrepareAffichage() {
        System.out.println("PDF : prépare affichage");
        return 0;
    }

    public int pdfRafraichir() {
        System.out.println("PDF : rafraîchit");
        return 0;
    }

    public int pdfTermineAffichage() {
        System.out.println("PDF : termine affichage");
        return 0;
    }

    public int pdfEnvoieImprimante() {
        System.out.println("PDF : envoie à l'imprimante");
        return 0;
    }
}