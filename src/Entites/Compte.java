package Entites;

import java.util.Date;

public class Compte {
    public int code;
    protected float solde;
    public   int nbComptes;
    public Date createdDte;
    public Date uptadedDte;






    public Compte(int code, int nbComptes, float solde, Date createdDte, Date uptadedDte) {
        this.code = code;
        this.nbComptes = nbComptes;
        this.solde = solde;
        this.createdDte = createdDte;
        this.uptadedDte = uptadedDte;
    }

    public Compte(int code, float solde) {
        this.code = code;
        this.solde = solde;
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


    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public int getNbComptes() {
        return nbComptes;
    }

    public void setNbComptes(int nbComptes) {
        this.nbComptes = nbComptes;
    }

    public Date getCreatedDte() {
        return createdDte;
    }

    public void setCreatedDte(Date createdDte) {
        this.createdDte = createdDte;
    }

    public Date getUptadedDte() {
        return uptadedDte;
    }

    public void setUptadedDte(Date uptadedDte) {
        this.uptadedDte = uptadedDte;
    }
}