
public class Application
{
	public static Fenetre affichage;
	public static Niveau monde;
	public static Personnage joueur;
	public static Ennemi ennemi;
	public static Ennemi ennemi2;

	public Application()
	{

		joueur = new Personnage();
		ennemi = new Ennemi();
		ennemi2 = new Ennemi();
		
		monde = new Niveau();

		affichage = new Fenetre();

		joueur.setPosL( monde.getEntree().getLigne() );
		joueur.setPosC( monde.getEntree().getColonne() );
		ennemi.setPosL( 10 );
		ennemi.setPosC( 19 );
		
		
		
		ennemi2.setPosL( 5 );
		ennemi2.setPosC( 1 );
		
		monde.getEntree().add( joueur );
		monde.getLesSalles().get( 0 ).getCase( 10, 19 ).add( ennemi );
		monde.getLesSalles().get( 0 ).getCase( 5, 1 ).add( ennemi2 );
		
		


	}

	public void start()
	{

		affichage.chargeNiveau( monde );
		affichage.setVisible( true );

	}

}
