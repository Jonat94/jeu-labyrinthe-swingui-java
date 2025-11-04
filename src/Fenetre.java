import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Fenetre extends JFrame
{
	private int width = ConstantesN1.coteCarre * ConstantesN1.colonne;
	private int height = ConstantesN1.coteCarre * ConstantesN1.ligne;
	private JPanel containerParent;
	private boolean replay;

	public Fenetre()
	{
		this.setTitle( "Jeu" );
		this.setSize( width, height + 22 );
		this.setLocationRelativeTo( null );
		this.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );

		this.setResizable( false );
		containerParent = new JPanel();
		containerParent.setBackground( Color.GREEN );

		this.addKeyListener( new Clavier() );
		( (FlowLayout) containerParent.getLayout() ).setVgap( 0 );

		this.getContentPane().add( containerParent );

		/* Ajout de la vie */

		JPanel infoLayer = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
		infoLayer.setOpaque( false );
		this.setGlassPane( infoLayer );
		( (FlowLayout) infoLayer.getLayout() ).setVgap( 0 );
		( (FlowLayout) infoLayer.getLayout() ).setHgap( 0 );

		JPanel contenuInfo = new JPanel();
		contenuInfo.setOpaque( false );

		JLabel lbInfo = ( new JLabel( "<html><b>vie x3</b><html>" ) );
		lbInfo.setForeground( Color.WHITE );
		contenuInfo.add( lbInfo );
		infoLayer.add( contenuInfo );
		infoLayer.setVisible( true );

		/* fin vie */

	}

	public void chargeNiveau( Niveau niv )
	{
		for ( int i = 0; i < niv.lesSalles.size(); i++ )
		{
			containerParent.add( niv.getLesSalles().get( i ).grille );
		}
	}

	public void gameLost()
	{
		int pain = JOptionPane.showConfirmDialog( this, "Rejouer ?", "Défaite",
				JOptionPane.ERROR_MESSAGE, JOptionPane.YES_NO_OPTION );
		if ( pain == JOptionPane.YES_OPTION )
		{
			// génération d'une nouvelle fenetre si on souhaite rejouer
			replay = true;
			dispose();
		} else
		{
			replay = false;
			setVisible( false );
			dispose();
		}
	}

	public void setReplay( boolean rep )
	{
		this.replay = rep;
	}

	public boolean getReplay()
	{
		return this.replay;
	}
}
