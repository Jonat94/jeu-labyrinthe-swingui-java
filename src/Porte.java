import java.awt.Color;
import java.awt.Image;

public class Porte extends Carre
{
	private Porte sortie;

	public Porte( int l, int c )
	{
		super( l, c );
		System.out.println( "Création Porte" );
		this.setBackground( Color.BLACK );
	}

	public Porte( Image img, int l, int c )
	{
		super( img, l, c );

	}

}
