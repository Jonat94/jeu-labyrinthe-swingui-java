import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class Ennemi extends JPanel
{
	private int posL;
	private int posC;
	private int numImage;
	private int cptSeq;
	private Image image = null;
	private String sequence;

	public Ennemi()
	{
		posL = 0;
		posC = 0;
		numImage = 4;
		cptSeq = 0;
		sequence = "bdhg";
		this.setPreferredSize(
				new Dimension( ConstantesN1.coteCarre * ConstantesN1.scale,
						ConstantesN1.coteCarre * ConstantesN1.scale ) );
		this.setOpaque( false );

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
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		numImage = 3;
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
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		numImage = 4;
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
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		numImage = 1;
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
		Application.monde.getLesSalles().get( 0 ).getCase( posL, posC )
				.add( this );
		System.out.println( "posL joueur=" + posL + " pos C = " + posC );
		numImage = 2;
		Application.affichage.repaint();
	}

	public void nextPos()
	{
		switch ( this.sequence.charAt( this.cptSeq ) )
		{
		case 'b':
			this.descend();
			setImage( 4 );
			break;
		case 'd':
			this.droite();
			setImage( 2 );
			break;
		case 'h':
			this.monte();
			setImage( 3 );
			break;
		case 'g':
			this.gauche();
			setImage( 1 );
			break;
		}
		if ( cptSeq == 3 )
			cptSeq = 0;
		else
			cptSeq++;
	}

	public void setImage( int num )
	{
		try
		{
			switch ( num )
			{
			case 1:
				image = ImageIO.read( new File( "perso/perso3-gauche.png" ) );
				break;
			case 2:
				image = ImageIO.read( new File( "perso/perso3-droite.png" ) );
				break;
			case 3:
				image = ImageIO.read( new File( "perso/perso3-haut.png" ) );
				break;
			case 4:
				image = ImageIO.read( new File( "perso/perso3-bas.png" ) );
				break;
			}
		} catch ( IOException e )
		{
			e.printStackTrace();
		}
	}
}
