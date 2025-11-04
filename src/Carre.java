import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.JPanel;

public abstract class Carre extends JPanel
{
	private int ligne;
	private int colonne;
	private Image image = null;
	
	public int getLigne()
	{
		return ligne;
	}

	public int getColonne()
	{
		return colonne;
	}

	Carre( int l, int c ) // constructeur sans image
	{
		ligne = l;
		colonne = c;
		this.setBackground( Color.CYAN );
		( (FlowLayout) this.getLayout() ).setVgap( 0 );
	}

	public Carre( Image im, int l, int c )
	{ // constructeur avec image
		this.image = im;
		ligne = l;
		colonne = c;
		this.setPreferredSize(
				new Dimension( ConstantesN1.coteCarre * ConstantesN1.scale,
						ConstantesN1.coteCarre * ConstantesN1.scale ) );
		( (FlowLayout) this.getLayout() ).setVgap( 0 );
	}

	public void paintComponent( Graphics g )
	{
		super.paintComponent( g );
		if ( image != null )
		{
			g.drawImage( image, 0, 0,
					ConstantesN1.coteCarre * ConstantesN1.scale,
					ConstantesN1.coteCarre * ConstantesN1.scale, this );
		}
	}

}
