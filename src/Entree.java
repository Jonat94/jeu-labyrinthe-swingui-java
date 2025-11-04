import java.awt.Color;
import java.awt.Image;

public class Entree extends Carre
{
	public Entree( int l, int c )
	{
		super( l, c );
		System.out.println( "Création Entree" );
		this.setBackground( Color.PINK );
	}

	public Entree( Image img, int l, int c )
	{
		super( img, l, c );

	}
}
