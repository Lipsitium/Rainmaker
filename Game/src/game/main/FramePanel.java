package game.main;

import java.awt.Graphics;
import javax.swing.JPanel;

import engine.assets.Frame;

@SuppressWarnings("serial")
public class FramePanel extends JPanel {

	public FramePanel() {
		super();
		addMouseListener(GWindow.inputs);
	}
	
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(Frame.display, 0, 0, null);
    }	
}
