package engine.assets.imageManipulation;

import java.awt.image.BufferedImage;

import engine.assets.imageManipulation.Rotatable.RotationType;

public class PriorityRotatable extends PriorityImage {
	
	private Rotatable rImage;

	public PriorityRotatable(String path, int priority, int upperPriority) {
        this(engine.tools.Reader.pathToImage(path), priority, upperPriority);
    }
	public PriorityRotatable(String path) {
        this(path, 0, 0);
    }
	
	//Copy PriorityRotatable AND PriorityImage to PriorityRotatable!	
	public PriorityRotatable(PriorityImage PImage) {
		super((BufferedImage)PImage, PImage.getPriority(), PImage.getUpperPriority());
		this.setPosition(PImage.getX(), PImage.getY());
		super.setInvisible(PImage.getInvisibility());
		rImage = new Rotatable(PImage);
	}
	
    public PriorityRotatable(BufferedImage img, int priority, int upperPriority) {
        super(img.getWidth(), img.getHeight(), img.getType(), priority, upperPriority);
        this.setData(img.getData());
        rImage = new Rotatable(img);
    }
    
    public PriorityRotatable(BufferedImage img) {
        this(img, 0, 0);
    }
    
    public void rotate(double degrees) {
    	rImage.rotate(degrees);
    	this.setData(rImage.getData());
    }
    
    public void setRotation(double degrees) {
    	rImage.setRotation(degrees);
    	this.setData(rImage.getData());
    }
    
    public void setRotationType(RotationType type) {
    	rImage.setRotationType(type);
    }
    
	public BufferedImage getOriginalImage() {return rImage.getOriginalImage();}
	public int getRotationDegrees() {return rImage.getRotationDegrees();}
	
}
