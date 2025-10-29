package Plante;

public class Plante {
	protected String nom;
	protected double hauteur;
	protected int age;
	protected double prix;
	public Plante(String nom, double hauteur, int age, double prix) {
		super();
		this.nom = nom;
		this.hauteur = hauteur;
		this.age = age;
		this.prix = prix;
	}
	@Override
	public String toString() {
		return "Nom:" + nom + " Hauteur : " + hauteur + " Age :" + age + " Prix :" + prix ;
	}
	public void description() {
		System.out.println(this.toString());
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	

}
