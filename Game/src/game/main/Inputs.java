package game.main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;

public class Inputs implements KeyListener, MouseListener {
	
	public Inputs() {
	}
	
	@Override
	public void mouseClicked(MouseEvent arg0) {
	}

	@Override
	public void mouseEntered(MouseEvent arg0) {

	}

	@Override
	public void mouseExited(MouseEvent arg0) {

	}

	@Override
	public void mousePressed(MouseEvent arg0) {
		//GWindow.player.sprite.setPosition(arg0.getX(), arg0.getY());	
		//System.out.println(arg0.getX()+" "+arg0.getY());

	}

	@Override
	public void mouseReleased(MouseEvent arg0) {
		
	}
	

	public void keyPressed(KeyEvent e) {
		/*if(pressed == 'w')
			GWindow.player.move(0, -10);
		else if(pressed == 'W') 
			GWindow.player.move(0, -30);
		if(pressed == 's')
			GWindow.player.move(0, 10); 
		if(pressed=='d')
			GWindow.player.move(10, 0); 
		if(pressed=='a')
			GWindow.player.move(-10, 0); 
		switch (pressed) {
			case 'q':
				GWindow.player.getSprite().setUpperPriority(GWindow.player.getSprite().getUpperPriority()+1);
				Frame.refreshImage(GWindow.player.sprite);
				break;
			case 'e':
				GWindow.player.getSprite().setUpperPriority(GWindow.player.getSprite().getUpperPriority()-1); 
				Frame.refreshImage(GWindow.player.sprite);
				break;
			case 'h':
				GWindow.stop = true; 
				break;
			case 'j':
				GWindow.player.rotate(1);
				
		}*/
		//System.out.println(mural.getVisibleRect());
		if(e.getKeyCode() == 27) {
			GWindow.window.dispatchEvent(new WindowEvent(GWindow.window, WindowEvent.WINDOW_CLOSING));
		}
		
		//GWindow.player.action(e.getKeyChar());
		//GWindow.rain.manipulate(e.getKeyChar()	);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub

	}


}
