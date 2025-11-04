import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class Personnage extends JPanel
{
	private int posL;
	private int posC;
	private Image image = null;

	public Personnage()
	{
		posL = 0;
		posC = 0;
		this.setPreferredSize(
				new Dimension( ConstantesN1.coteCarre * ConstantesN1.scale,
						ConstantesN1.coteCarre * ConstantesN1.scale ) );
		this.setOpaque( false );
		try
		{
			image = ImageIO.read( new File( "image/mechant.png" ) );
		} catch ( IOException e )
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// this.setPreferredSize(new Dimension(32,32));
		this.setBackground( Color.BLUE );

	}

	public void paintComponent( Graphics g )
	{
		super.paintComponent( g );
		if ( image != null )
		{
			g.drawImage( image, 5, 5, 21 * ConstantesN1.scale,
					21 * ConstantesN1.scale, this );
		}
	}

	public void setPosL( int x )
	{
		System.out.println( "setposl" + x );
		this.posL = x;
	}

	public void setPosC( int y )
	{
		this.posC = y;
	}

	public int getPosL()
	{
		return posL;

	}

	public int getPosC()
	{
		return posC;
	}

	public void monte()
	{
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.remove( this );
		if ( posL > 0 && ConstantesN1.tabg[posL - 1][posC] != 'm'
				&& ConstantesN1.tabg[posL - 1][posC] != 'n' )
			posL--;
		setImage( 3 );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		Application.affichage.repaint();
	}

	public void descend()
	{
		System.out.println( "posL joueur=" + posL + " pos C = " + posC );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.remove( this );
		if ( posL < ConstantesN1.ligne - 1
				&& ConstantesN1.tabg[posL + 1][posC] != 'm'
				&& ConstantesN1.tabg[posL + 1][posC] != 'n' )
			posL++;
		setImage( 4 );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		Application.affichage.repaint();
		System.out.println( "posL joueur=" + posL + " pos C = " + posC );

	}

	public void gauche()
	{
		System.out.println( "posL joueur=" + posL + " pos C = " + posC );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.remove( this );
		if ( posC > 0 && ConstantesN1.tabg[posL][posC - 1] != 'm'
				&& ConstantesN1.tabg[posL][posC - 1] != 'n' )
			posC--;
		setImage( 1 );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		Application.affichage.repaint();
	}

	public void droite()
	{
		System.out.println( "posL joueur=" + posL + " pos C = " + posC );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.remove( this );
		if ( posC < ConstantesN1.colonne - 1
				&& ConstantesN1.tabg[posL][posC + 1] != 'm'
				&& ConstantesN1.tabg[posL][posC + 1] != 'n' )
			posC++;
		setImage( 2 );
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		System.out.println( "posL joueur=" + posL + " pos C = " + posC );
		Application.affichage.repaint();
	}

	public void setImage( int num )
	{
		try
		{
			switch ( num )
			{
			case 1:
				image = ImageIO.read( new File( "perso/perso-gauche.png" ) );
				break;
			case 2:
				image = ImageIO.read( new File( "perso/perso-droite.png" ) );
				break;
			case 3:
				image = ImageIO.read( new File( "perso/perso-haut.png" ) );
				break;
			case 4:
				image = ImageIO.read( new File( "perso/perso-bas.png" ) );
				break;
			}
		} catch ( IOException e )
		{
			e.printStackTrace();
		}
	}
}
