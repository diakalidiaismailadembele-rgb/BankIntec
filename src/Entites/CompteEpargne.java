package Entites;

import java.util.Date;

public class CompteEpargne extends Compte{
    private float taux;

    public CompteEpargne(int code, float solde) {
        super(code, solde);
        this.taux = taux;
    }


    public void CalculInteret(float Interet){
        Interet= solde * taux/360;
        solde+=Interet;
    }
    public String toString(){
        return ("Compte Epargne"+super.toString()+"Interet="+taux);
    }
}
