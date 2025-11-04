import java.awt.Color;
import java.awt.Image;

public class Sol extends Carre
{
	public Sol( int l, int c )
	{
		super( l, c );
		System.out.println( "Création Sol" );
		this.setBackground( Color.YELLOW );
	}

	public Sol( Image img, int l, int c )
	{
		super( img, l, c );

	}

}
