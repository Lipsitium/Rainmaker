package engine.assets.imageManipulation;

import java.util.ArrayList;

import engine.assets.Frame;
import engine.assets.imageManipulation.Rotatable.RotationType;

public class Animation {

	private PriorityRotatable[] frames;
	private int delay;
	private int x;
	private int y;
	
	public Animation(PriorityRotatable[] images, int delayBetweenFrames) {
		frames = images;
		delay = delayBetweenFrames;
	}
	
	//animation must be path/animationname(frame_number)
	public Animation(String pathIdentifier, String extension, int delayBetweenFrames, int priority, int upperPriority) {
		int size = 1;
		ArrayList<PriorityRotatable> list = new ArrayList<PriorityRotatable>();
		PriorityRotatable I = new PriorityRotatable(pathIdentifier+"1."+extension, priority, upperPriority);
		while(I != null) {
			list.add(I);
			size++;
			try {
				I = new PriorityRotatable(pathIdentifier+size+"."+extension, priority, upperPriority);
			} catch(NullPointerException e) {
				I = null;
			}
			
		}
		
		frames = list.toArray(new PriorityRotatable[list.size()]);
		delay = delayBetweenFrames;
		
	}
	
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public void setPriority(int priority) {
		frames[0].setPriority(priority);
	}
	
	public void start() {
		getAnimationThread().start();
	}
	
	public Thread getAnimationThread() {
		return new Thread("Animation Thread") {
			public void run() {
				PriorityRotatable[] framesC = new PriorityRotatable[frames.length];
				for(int i=0; i<frames.length; i++) {
					framesC[i] = new PriorityRotatable(frames[i]);
				}
				
				PriorityRotatable frame = new PriorityRotatable(framesC[0]);
				frame.setPosition(x, y);
				Frame.addImage(frame);
				for(int i=1; i < framesC.length; i++) {
					try {
						Thread.sleep(delay);
					} catch(Exception e) {}
					frame.setData(framesC[i].getData());
					
				}
				try {
					Thread.sleep(delay);
				} catch(Exception e) {}
				Frame.removeImage(frame);
				this.interrupt();
			}
		};	
	}
	
	public void rotate(double degrees) {
		for(PriorityRotatable I : frames) {
			I.rotate(degrees);
		}
	}
	
	public void setRotation(double degrees) {
		for(PriorityRotatable I : frames) {
			I.setRotation(degrees);
		}
	}
	
	public void setRotationType(RotationType type) {
		for(PriorityRotatable I : frames) {
			I.setRotationType(type);
		}
	}
}
