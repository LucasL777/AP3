package model;

abstract public class COMPTE {

    protected String numero;
    protected float solde;
    protected String devise;
    protected CLIENT titulaire;

    public COMPTE(String numero, float solde, String devise, CLIENT titulaire) {
        this.numero = numero;
        this.solde = solde;
        this.devise = devise;
        this.titulaire = titulaire;
    }

    /* =========================
       GETTERS / SETTERS
       ========================= */
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public CLIENT getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(CLIENT titulaire) {
        this.titulaire = titulaire;
    }

    /* =========================
       MÉTHODES MÉTIER
       ========================= */
    public void debiter(float montant) {
        solde -= montant;
    }

    public void crediter(float montant) {
        solde += montant;
    }

    public String decrire() {
        return "n° : " + numero + " - solde : " + solde + " " + devise;
    }

    /* =========================
       AJOUTS POUR JAVA FX
       ========================= */

    // Affichage du titulaire dans la TableView
    public String getClientNomComplet() {
        if (titulaire == null) return "";
        return titulaire.getNom() + " " + titulaire.getPrenom();
    }

    // Permet d'afficher le type (COURANT / EPARGNE)
    public abstract String getTypeCompte();
}
