package Entité;

import java.util.Date;

public class Compte {
    private Date CreatedDate;
    private Date updatedDate;
    private int code;
    private float solde;
    private int nbComptes;
    public static class compte {
        private int code;
        protected float solde;
        private static int nbComptes;
        public compte( ){
            ++nbComptes;
            code
                    =nbComptes;
            this.solde=0;
        }
        public void verser(float mt){
            solde+=mt;
        }
        public void retirer(float mt){
            if(mt<solde) solde-=mt;
        }
        public String toString(){
            return("Code="
                    +code
                    +" Solde="
                    +solde);
        }
    }
}
