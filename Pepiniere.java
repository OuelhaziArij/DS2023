package Plante;

public class Pepiniere {
	private Plante[] inventaire;
	private final int MAX_PLANTES=1000;
	private int nombreDePlantes;
	public Pepiniere() {
		this.nombreDePlantes=0;
		inventaire=new Plante[MAX_PLANTES];
	}
	public void ajoutPlante(Plante plante) {
		if(nombreDePlantes<MAX_PLANTES) {
			inventaire[nombreDePlantes]=plante;
			nombreDePlantes++;
		}
		else {
			System.out.println("Le tableau complet");
		}
	}
	public void afficherInventaire() {
		for(int i=0;i<nombreDePlantes;i++) {
			if(inventaire[i] instanceof Fleur) {
				Fleur f=(Fleur)inventaire[i];
				f.description();
				f.fleurir();
			}
			else {
				inventaire[i].description();
			}
		}
	}
	public double totalAbsorptionTotaleCO2() {
		double s=0;
		for(int i=0;i<nombreDePlantes;i++) {
			if(inventaire[i] instanceof Arbre) {
				Arbre a=(Arbre)inventaire[i];
				s=s+a.absorptionCO2();
			}
		
	}
		return s;

	}
	public int compterArbresCaduques(){
		int s=0;
		for(int i=0;i<nombreDePlantes;i++) {
			if(inventaire[i] instanceof Arbre) {
				Arbre a=(Arbre)inventaire[i];
				if(a.getType_feuillage().equals("Caduque")) {
					s++;
				}
			}
			
		
	}
		return s;
	}
	public static void main (String[]args){
		System.out.println("     Pépinière GREEN HANDS");
		Pepiniere pépinière = new Pepiniere();
		Fleur rose=new Fleur(null,30,12,15.99,"Rouge",2);
		Fleur tulipe=new Fleur("Tulipe",20,8,12.99,"Jaune",4);
		Arbre chene=new Arbre("Chene",200,60,89.99,"Caduque");
		Arbre sapin=new Arbre("Sapin",150,30,59.99,"Persistant");
		rose.setNom("Rose");
		System.out.println("la"+rose.getNom()+"a le couleur"+rose.getCouleur());
		pépinière.ajoutPlante(rose);
		pépinière.ajoutPlante(tulipe);
		pépinière.ajoutPlante(chene);
		pépinière.ajoutPlante(sapin);
		pépinière.afficherInventaire();
		System.out.println("Total Absorption CO2    "+pépinière.totalAbsorptionTotaleCO2());
		System.out.println("Nombre d'arbres Caduques dans la pépinière:"+pépinière.compterArbresCaduques());
		}
}