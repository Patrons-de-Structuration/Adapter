public class Carre implements Icarre {
    public float cote;

    public Carre(float cote) {
        super();
        this.cote = cote;
    }

    public float Aire() {
        return cote * cote;
    }

    public float perimetre() {
        return cote * 4;
    }
}