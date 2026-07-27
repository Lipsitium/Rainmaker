package engine.assets;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.concurrent.PriorityBlockingQueue;

import engine.assets.imageManipulation.PriorityImage;
import engine.tools.Limits;
import game.main.GWindow;

public class Frame {

	
	public static final int offset = GWindow.window.getInsets().top;
	public static BufferedImage display = new BufferedImage(GWindow.mural.getWidth(), GWindow.window.getHeight()-offset, BufferedImage.TYPE_INT_RGB);
	private static Graphics2D graphics = display.createGraphics();
	
	private static final PriorityBlockingQueue<PriorityImage> frame = new PriorityBlockingQueue<>(50);
	
	
	public static void resize() {
		int width = GWindow.window.getWidth();
		int height = GWindow.window.getHeight()-GWindow.window.getInsets().top;
		display = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		graphics = display.createGraphics();
		GWindow.mural.setSize(width,height);
		Limits.limit[0] = width;
		Limits.limit[1] = height;
		safeRender();
	}
	
	public static void flushFrame() {
        graphics.setColor(Color.black);
        graphics.fillRect(0, 0, display.getWidth(), display.getHeight());
	}
	
	public static void flushRender() {
        flushFrame();
        PriorityImage I = frame.poll();
        while(I != null) {
        	graphics.drawImage(I, I.getX(), I.getY(), null);
        	I = frame.poll();
        }
        GWindow.mural.repaint();
	}
	
	public static void safeRender() {
		flushFrame();
        for(PriorityImage I : frame) {
        	if(!I.getInvisibility()) graphics.drawImage(I, null, I.getX(), I.getY());
        }
        GWindow.mural.repaint();
        
			
	}

	
	public static boolean addImage(PriorityImage PImage) {
		return frame.add(PImage);
	}
	
	public static boolean removeImage(PriorityImage PImage) {
		return frame.remove(PImage);
	}
	
	//Usage: need to refresh an Image layer, better than refreshing all of the images
	public static returnState refreshImage(PriorityImage PImage) {
		if(frame.remove(PImage)) {
			if(frame.add(PImage)) return returnState.refreshed;
			return returnState.removedNotAdded;
		}
		if(frame.add(PImage)) return returnState.addedNotRemoved;
		return returnState.neitherAddedOrRemoved;
	}
	
	//Use with caution
	public static void ALLREFRESH() {
		PriorityBlockingQueue<PriorityImage> frameC = new PriorityBlockingQueue<>();
		frameC.addAll(frame);
		frame.clear();
		frame.addAll(frameC);
	}
	
	public static void clearFrame() {
		frame.clear();
	}
	
	public enum returnState{
		refreshed,
		addedNotRemoved,
		removedNotAdded,
		neitherAddedOrRemoved
	}

	
	
}
