public class Trapeze {
    private float Gbase;
    private float Pbase;
    private float Hauteur;
    private float cote1;
    private float cote2;

    public Trapeze(float Gbase, float Pbase, float Hauteur, float cote1, float cote2) {
        this.Gbase = Gbase;
        this.Pbase = Pbase;
        this.Hauteur = Hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float Aire() {
        return (Gbase + Pbase) * Hauteur / 2;
    }

    public float perimetre() {
        return Gbase + Pbase + cote1 + cote2;
    }
}