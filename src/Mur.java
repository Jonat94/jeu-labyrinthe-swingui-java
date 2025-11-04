import java.awt.Color;
import java.awt.Image;

public class Mur extends Carre
{

	public Mur( int l, int c )
	{
		super( l, c );
		System.out.println( "Création Mur" );
		this.setBackground( Color.RED );
	}

	public Mur( Image img, int l, int c )
	{
		super( img, l, c );

	}

}
