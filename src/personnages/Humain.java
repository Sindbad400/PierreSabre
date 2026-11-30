package personnages;

public class Humain {
	private String nom;
	private String favorite_drink;
	private int argent;
	private int nbConnaissance=0;
	private Humain[] memoire;
	
	public Humain(String nom,String favorite_drink,int argent) {
		this.argent=argent;
		this.favorite_drink=favorite_drink;
		this.nom=nom;
		this.memoire=new Humain[30];
	}

	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}

	public int getArgent() {
		return argent;
	}
	
	
	public String getFavorite_drink() {
		return favorite_drink;
	}

	public void setFavorite_drink(String favorite_drink) {
		this.favorite_drink = favorite_drink;
	}

	protected void gagnerArgent(int gain) {
		this.argent+=gain;
	}
	protected void perdreArgent(int perte) {
		this.argent-=perte;
	}
	protected void parler(String texte) {
		System.out.println(texte);
	}
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle "+getNom()+" et j'aime boire du "+getFavorite_drink());
	}
	public void boire() {
		parler("Mmmm, un bon verre de "+getFavorite_drink()+" ! GLOUPS !");
	}
	public void acheter(String bien,int prix) {
		if (prix<=getArgent()) {
			parler("J'ai "+getArgent()+" sous en poche. Je vais pouvoir m'offrir un "+bien+" à "+prix+" sous");
			perdreArgent(prix);
		}
		else {
			parler("Je n'ai plus que "+getArgent()+" sous en poche. Je ne peux même pas m'offrir un "+bien+" à "+prix+" sous");
		}
	}
	
	public void memoriser(Humain autreHumain) {
		if(nbConnaissance>=memoire.length) {
			for(int i=1;i<memoire.length;i++) {
				memoire[i-1]=memoire[i];
			}
			memoire[memoire.length-1]=autreHumain;
		}
		else {
			memoire[nbConnaissance]=autreHumain;
			nbConnaissance++;
		}
	}
	
	
	
	public void faireConnaissanceAvec(Humain autreHumain) {
		direBonjour();
		autreHumain.direBonjour();
		autreHumain.memoriser(this);
		memoriser(autreHumain);
		
	}
	public void listerConnaissance() {
		System.out.print("Je connais beaucoup de monde dont: ");
		int i=0;
		while(memoire[i]!=null && i<memoire.length) {
			System.out.print(memoire[i].getNom()+", ");
			i++;
		}
	}
	
}
