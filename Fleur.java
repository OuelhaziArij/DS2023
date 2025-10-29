package Plante;

public class Fleur extends Plante{
	private String couleur;
	private int moisF;
	public Fleur(String nom,double hauteur,int age,double prix,String c,int m) {
		super(nom,hauteur,age,prix);
		couleur=c;
		moisF=m;
	}
	public void description() {
		System.out.println(this.toString()+" Couleur : "+couleur);
	}
	public void fleurir() {
		if(moisF==4 || moisF==5 || moisF==6) {
			System.out.println("La fleur est en fleurs");
		}
		else {
			System.out.println("La fleur n'est pas en fleurs");
		}
	}
	public String getCouleur() {
		return couleur;
	}


}
