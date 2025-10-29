package Plante;

public class Arbre extends Plante {
	private String type_feuillage;
	public final int absorMoyenne=22;
	public String getType_feuillage() {
		return type_feuillage;
	}
	public Arbre(String nom, double hauteur, int age, double prix, String type_feuillage) {
		super(nom, hauteur, age, prix);
		this.type_feuillage = type_feuillage;
	}
	public void description() {
		System.out.println(this.toString()+" Type_feuillage :"+type_feuillage);
	}
	public double absorptionCO2() {
		if(hauteur>5000) {
			return absorMoyenne+3;
		}
		return absorMoyenne;
	}
	
}
