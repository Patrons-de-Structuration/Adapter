public class Client {
    public static void main(String[] args) {
        // calculer l'aire et le périmètre d'un carré
        Carre carre = new Carre(10);
        System.out.println(carre.Aire());
        System.out.println(carre.perimetre());

        // calculer l'aire et le périmètre d'un rectangle
        AdaptRectangle adRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println(" l'aire du rectangle est:" + adRectangle.Aire());
        System.out.println("le périmètre du rectangle est: " + adRectangle.perimetre());

        // calculer l'aire et le périmètre d'un trapèze
        AdaptTrapeze adTrapeze = new AdaptTrapeze(new Trapeze(10, 6, 4, 5, 5));
        System.out.println(" l'aire du trapèze est:" + adTrapeze.Aire());
        System.out.println("le périmètre du trapèze est: " + adTrapeze.perimetre());
    }
}
