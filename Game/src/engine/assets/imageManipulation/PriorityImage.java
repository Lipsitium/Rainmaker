package engine.assets.imageManipulation;

import java.awt.image.BufferedImage;

public class PriorityImage extends BufferedImage implements Comparable<PriorityImage>{
	//upperPriority default 1=LOW 2=MEDIUM 3=HIGH / 1=BACKGROUND 2=MIDDLE 3=FOREGROUND
	private static int upperPriorityBound = 3;
	private int upperPriority;
	//Can be whatever, lower is less important, can be the same for multiples, 
	private int priority;
	private boolean invisible;
	private int x;
	private int y;
	
	public PriorityImage(String path, int priority, int upperPriority) {
        this(engine.tools.Reader.pathToImage(path), priority, upperPriority);
    }
	public PriorityImage(String path) {
        this(path, 0, 0);
    }

	//Copy PriorityImage
	public PriorityImage(PriorityImage PImage) {
		this((BufferedImage)PImage, PImage.priority, PImage.upperPriority);
		this.setPosition(PImage.x, PImage.y);
		this.invisible = PImage.invisible;
	}
	
    public PriorityImage(BufferedImage img, int priority, int upperPriority) {
        super(img.getWidth(), img.getHeight(), img.getType());
        this.setData(img.getData());
        this.upperPriority = Math.max(0, Math.min(upperPriorityBound, upperPriority));
        this.priority = priority;
        invisible = false;
		x=0;
		y=0;
    }
    
    public PriorityImage(BufferedImage img) {
        this(img, 0, 0);
    }
	
	public PriorityImage(int width, int height, int imageType, int priority, int upperPriority) {
		super(width, height, imageType);
		this.priority = priority;
		this.upperPriority = Math.max(0, Math.min(upperPriorityBound, upperPriority));
		invisible = false;
		x=0;
		y=0;
	}
	
 
	
	public PriorityImage(int width, int height, int imageType, int priority) {
		this(width, height, imageType, priority, 0);
	}
	
	
	public PriorityImage(int width, int height, int imageType) {
		this(width, height, imageType, 0, 0);
	}

	@Override
	public int compareTo(PriorityImage other) {
		int UP = this.upperPriority-other.upperPriority;
		int P = this.priority-other.priority;
		if(UP == 0) {
			return P;
		} 
		return UP;
	}
	
	@Override 
	public boolean equals(Object other) {
		if(!(other instanceof PriorityImage)) {
			return false;
		}
		PriorityImage image = (PriorityImage) other;
		return this.hashCode() == other.hashCode() && this.compareTo(image) == 0;
	}
	
	public int hashcode() {
		return super.hashCode()+priority+upperPriority;
	}
	
	public void setPriority(int priority) {
		this.priority = priority;
	}
	
	public int setUpperPriority(int upperPriority) {
		this.upperPriority = Math.max(0, Math.min(upperPriorityBound, upperPriority));
		return this.upperPriority;
	}
	
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public void setInvisible(boolean invisible) {
		this.invisible = invisible;
	}
	
	public int[] getPosition() {
		return new int[] {x,y};
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	public int getPriority() {
		return priority;
	}
	
	public boolean getInvisibility() {
		return invisible;
	}
	
	public int getUpperPriority() {
		return upperPriority;
	}
	
	public static int modifyBound(int amount) {
		upperPriorityBound = Math.max(0, upperPriorityBound+amount);
		
		return upperPriorityBound;
	}
	
	public static int getUpperPriorityBound() {
		return upperPriorityBound;
	}
}
