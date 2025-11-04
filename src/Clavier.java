import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Clavier implements KeyListener
{

	@Override
	public void keyTyped( KeyEvent e )
	{
		// TODO Auto-generated method stub

	}

	@Override
	public void keyPressed( KeyEvent e )
	{
		int key = e.getKeyCode();
		if ( key == KeyEvent.VK_LEFT )
		{
			//System.out.println( "gauche" );
			Application.joueur.gauche();
		}
		if ( key == KeyEvent.VK_RIGHT )
		{
			//System.out.println( "droite" );
			Application.joueur.droite();
		}
		if ( key == KeyEvent.VK_UP )
		{
			//System.out.println( "haut" );
			Application.joueur.monte();
		}
		if ( key == KeyEvent.VK_DOWN )
		{
			//System.out.println( "bas" );
			Application.joueur.descend();
		}

	}

	@Override
	public void keyReleased( KeyEvent e )
	{
		// TODO Auto-generated method stub

	}

}
