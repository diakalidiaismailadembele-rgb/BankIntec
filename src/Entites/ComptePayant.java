package Entites;

public class ComptePayant extends Compte{
    public ComptePayant(int code, float solde) {
        super(code, solde);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void verser(float mt) {
        super.verser(mt);
    }

    @Override
    public void retirer(float mt) {
        super.retirer(mt);
    }
}
