import java.util.Vector;

public class Niveau
{

	public Vector<Salle> lesSalles;

	public Niveau()
	{

		lesSalles = new Vector<Salle>();
		// lesSalles.add( new Salle( ConstantesN1.tabS1,
		// ConstantesN1.largeurSalles, ConstantesN1.hauteurSalles) ) ;

		lesSalles.add( new Salle( ConstantesN1.tabg, ConstantesN1.ligne,
				ConstantesN1.colonne ) );

		//getEntree().add( Application.joueur );
		//getSortie().add( Application.ennemi );

	}

	/*
	 * public void afficherSalle(int num){
	 * 
	 * };
	 */

	public Vector<Salle> getLesSalles()
	{
		return lesSalles;
	}

	public Entree getEntree()
	{
		for ( int i = 0; i < ConstantesN1.ligne; i++ )
		{
			for ( int j = 0; j < ConstantesN1.colonne; j++ )
			{
				if ( ConstantesN1.tabg[i][j] == 'e' )
				{
					//System.out.println( "i=" + i + " j=" + j );
					return (Entree) lesSalles.get( 0 ).getCase( i, j );
				}
			}
		}
		return null;
	}

	
	
	public Sortie getSortie()
	{
		for ( int i = 0; i < ConstantesN1.ligne; i++ )
		{
			for ( int j = 0; j < ConstantesN1.colonne; j++ )
			{
				if ( ConstantesN1.tabg[i][j] == 'x' )
				{
					return (Sortie) lesSalles.get( 0 ).getCase( i, j );
				}
			}
		}
		return null;
	}

}
