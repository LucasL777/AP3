package model;

public class COURANT extends COMPTE{
	private int CB;
	private int decouvert;
	
	@Override
	public String getTypeCompte() {
	    return "COURANT";
	}

	public COURANT(String numero, float solde, String devise, CLIENT titulaire, int cB, int decouvert) {
		super(numero, solde, devise, titulaire);
		CB = cB;
		this.decouvert = decouvert;
	}
	public int getCB() {
		return CB;
	}
	public void setCB(int cB) {
		CB = cB;
	}
	public int getDecouvert() {
		return decouvert;
	}
	public void setDecouvert(int decouvert) {
		this.decouvert = decouvert;
	}
	public void debiter(float montant)
	{
		if (super.solde-montant < -decouvert)
		{
			System.out.println("erreur decouvert max atteind");
		}
		else
		{
			super.solde=super.solde-montant;
		}
	}
}
