import java.awt.Color;
import java.awt.Image;

public class Sortie extends Carre
{
	public Sortie( int l, int c )
	{
		super( l, c );
		System.out.println( "Création Sortie" );
		this.setBackground( Color.WHITE );
	}

	public Sortie( Image img, int l, int c )
	{
		super( img, l, c );

	}

}
