
public class Main
{
	private static int niv;
	private static int cpt;
	private static boolean vivant;
	private static Application a;

	public static void main( String[] args )
	{

		do
		{
			niv = 1;
			cpt = 0;
			vivant = true;
			a = new Application();
			a.start();
			// boucle de jeu
			while ( vivant )
			{
				try
				{
					Thread.sleep( 10 );
					cpt += 10;
				} catch ( InterruptedException e )
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if ( cpt >= 1000 / niv )
				{
					a.ennemi.nextPos();
					a.ennemi2.nextPos();
					cpt = 0;
				}
				
				if ( a.ennemi.getPosC() == a.joueur.getPosC()
						&& a.ennemi.getPosL() == a.joueur.getPosL() )
				{
					vivant = false;
				}
				if ( a.monde.getSortie().getColonne() == a.joueur.getPosC()
						&& a.monde.getSortie().getLigne() == a.joueur.getPosL() )
				{
					vivant = false;
				}

			}
			a.affichage.gameLost();

		} while ( a.affichage.getReplay() );
	}

}
