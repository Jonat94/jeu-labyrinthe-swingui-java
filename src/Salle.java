import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.Vector;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class Salle
{
	private int ligne;
	private int colonne;
	public JPanel grille;
	public Vector<Vector<Carre>> carte;

	public Salle( int[][] tabl, int l, int c )
	{
		ligne = l;
		colonne = c;
		carte = new Vector<Vector<Carre>>();

		grille = new JPanel();
		grille.setLayout(
				new GridLayout( ConstantesN1.ligne, ConstantesN1.colonne ) );
		grille.setPreferredSize( new Dimension(
				ConstantesN1.coteCarre * ConstantesN1.colonne
						* ConstantesN1.scale,
				ConstantesN1.coteCarre * ConstantesN1.ligne
						* ConstantesN1.scale ) );

		for ( int i = 0; i < ligne; i++ )
		{
			Vector<Carre> vc = new Vector<Carre>();

			for ( int j = 0; j < colonne; j++ )
			{

				Image img;
				try
				{
					switch ( tabl[i][j] )
					{
					case 's':
						img = ImageIO.read( new File( "image/sol.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;

					case '1':
						img = ImageIO.read(
								new File( "image/coin-haut-gauche.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;

					case '2':
						img = ImageIO.read(
								new File( "image/coin-haut-droite.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case '3':
						img = ImageIO.read(
								new File( "image/coin-bas-droite.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case '4':
						img = ImageIO.read(
								new File( "image/coin-bas-gauche.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case 'c':
						img = ImageIO.read( new File( "image/centre.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case 'g':
						img = ImageIO
								.read( new File( "image/gauche-terrain.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case 'd':
						img = ImageIO
								.read( new File( "image/droite-terrain.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case 'h':
						img = ImageIO
								.read( new File( "image/haut-terrain.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case 'b':
						img = ImageIO
								.read( new File( "image/bas-terrain.png" ) );
						vc.add( new Sol( img, i, j ) );
						break;
					case 'm':
						img = ImageIO.read( new File( "image/mur-vert.png" ) );
						vc.add( new Mur( img, i, j ) );
						break;
					case 'n':
						img = ImageIO.read( new File( "image/mur-rose.png" ) );
						vc.add( new Mur( img, i, j ) );
						break;
					case 'e':
						img = ImageIO.read( new File( "image/sol.png" ) );
						vc.add( new Entree( img, i, j ) );
						break;
					case 'x':
						img = ImageIO.read( new File( "image/sortie.png" ) );
						vc.add( new Sortie( img, i, j ) );
						break;
					default:
						vc.add( new Sol( i, j ) );
						break;

					}
				} catch ( IOException e )
				{
					e.printStackTrace();
				}
			}
			carte.add( vc );
		}

		System.out.println();

		for ( int i = 0; i < ligne; i++ )
		{
			Vector<Carre> vligne = carte.get( i );

			for ( int j = 0; j < colonne; j++ )
			{

				grille.add( vligne.get( j ) );

			}
		}
	}

	public Carre getCase( int ligne, int colonne )
	{

		Carre c;
		Vector<Carre> vLigne;
		vLigne = carte.get( ligne );
		c = vLigne.get( colonne );
		if ( c instanceof Entree )
			System.out.println( "entree" );
		return c;

	}
	// Fenetre.ajoutGrille(grille);
}
