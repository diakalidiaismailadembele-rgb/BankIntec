package Entites;

public class CompteSimple extends Compte{
    private float decouvert;


    public CompteSimple(int code, float solde) {
        super(code, solde);
        this.decouvert = decouvert;
    }
    public void verser(float mt) {
        super.verser(mt);
    }

    public void retirer(float mt) {
        super.retirer(mt);
    }

    public String toString() {
        return super.toString();
    }
}
