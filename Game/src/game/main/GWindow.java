package game.main;

import java.awt.*;


import java.awt.event.*;


import javax.swing.*;

import engine.assets.Frame;
import engine.assets.entity.Hitbox;
import engine.tools.Limits;

public class GWindow extends JFrame {
	private static final long serialVersionUID = 1L;

	public static final Inputs inputs = new Inputs();
	public static final FramePanel mural = new FramePanel();
	public static volatile boolean stop = false;
	public static final GWindow window = new GWindow(600, 600);
	//public static assets.Player player;
	//public static final Generic g1 = new Generic(0,200, 3, 0); 
	public static game.assets.Rain rain;
	
	private static int framesPerSecond = 60;
    private static double skipTicks = 1000/framesPerSecond;
    
	

	public static void main(String[] args) {

		mural.setVisible(true);
		mural.setSize(window.getWidth(),window.getHeight()-window.getInsets().top);
		window.addKeyListener(inputs);
		window.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                try {
                	Frame.resize();
                } catch (NullPointerException er) {
                	
                }
            }
        });
        window.setVisible(true);
        
        rain =  new game.assets.Rain(100, 'l');
        rain.startLoop(5);
        //player = new assets.Player();
        /*
        Generic g2 = new Generic(100,200, -1, 1);
        Generic g3 = new Generic(200,200, -1, 2); 
        Generic g4 = new Generic(300,200, -2, 3);*/
        
        long startTime = System.currentTimeMillis();
        long elapsedTime = 0;
        long next_game_tick = 0;
        long sleepTime;
        
    	/*g1.render();
    	g2.render();
    	g3.render();
    	g4.render();
    	player.render();*/
        //int rotate = 5;
	    while(!stop) {
	    	//rain.move(5);
	    	//g1.rotate(rotate);
	    	/*g2.rotate(rotate);
	    	g3.rotate(rotate);
	    	g4.rotate(rotate);
	    	player.rotate(1);*/
	    	
	    	Frame.safeRender();
	    	
	    	next_game_tick += skipTicks;
	    	sleepTime = next_game_tick - elapsedTime;
	    	
	    	if(sleepTime >= 0) {
	    		try {
	    			Thread.sleep(sleepTime);
				} catch (Exception e) {}
	    	} else {
	    		//System.out.println("WE ARE RUNNING BEHIND AAA");
	    	}
	    	
	    	elapsedTime = System.currentTimeMillis()-startTime;
	    	
	    }
	}
	

	public GWindow(int width, int height) {
		super("Rainmaker 2");
		//Set Icon
		ImageIcon icon = new ImageIcon(GWindow.class.getResource("/game/images/icon.png"));
		
		//Set size
		Dimension windowSize = new Dimension(width, height);
		setMinimumSize(windowSize);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//this.setResizable(false);
		
		Limits.limit = new int[] {width, height};
		
		//Put it in the middle of the screen
		Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
		setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);

		
		setIconImage(icon.getImage());
		pack();
		
		getContentPane().add(mural);
		setLayout(null);
	}

	
}
