package Entites;

public class Agence {
    private int code;
    public int Numero_Agence;
    private String Nom;
    private String adresse;
    private String Contact;
    private String email;
    private int Nombre_De_Personne;

    public Agence(int code, int numero_Agence, String nom, String adresse, String contact, String email, int nombre_De_Personne) {
        this.code = code;
        this.Numero_Agence = numero_Agence;
        Nom = nom;
        this.adresse = adresse;
        Contact = contact;
        this.email = email;
        Nombre_De_Personne = nombre_De_Personne;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public int getNumero_Agence() {
        return Numero_Agence;
    }

    public void setNumero_Agence(int numero_Agence) {
        this.Numero_Agence = numero_Agence;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getContact() {
        return Contact;
    }

    public void setContact(String contact) {
        Contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNombre_De_Personne() {
        return Nombre_De_Personne;
    }

    public void setNombre_De_Personne(int nombre_De_Personne) {
        Nombre_De_Personne = nombre_De_Personne;
    }
}
