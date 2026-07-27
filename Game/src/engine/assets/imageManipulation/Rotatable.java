package engine.assets.imageManipulation;

import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

public class Rotatable extends BufferedImage {
	
	public static final int BICUBIC = 3;
	public static final int BILINEAR = 2;
	public static final int PIXEL_PERFECT = 1;
	
	public enum RotationType {
		BILINEAR,
		PIXEL_PERFECT,
		BICUBIC
	}
	
	private final BufferedImage ORIGINALIMAGE;
	private int rotationDegrees;
	private int rotationType;
	
	public Rotatable(BufferedImage image) {
		super(image.getWidth(), image.getHeight(), image.getType());
		this.setData(image.getData());
		rotationDegrees = 0;
		rotationType = BILINEAR;
    	// Create a BufferedImage with the same dimensions as the icon
        ORIGINALIMAGE = image;
        
	}
	
	public Rotatable(String filename) {
		this(engine.tools.Reader.pathToImage(filename));
	}
	
	public void rotate(double degrees) {
		rotationDegrees += degrees;
		
		rotationDegrees = rotationDegrees-(rotationDegrees/360)*360;
		if(rotationDegrees < 0) rotationDegrees = 360+rotationDegrees;
		
		// Get the width and height of the original image
		int width = ORIGINALIMAGE.getWidth();
		int height = ORIGINALIMAGE.getHeight();

		// Create a new BufferedImage with the same width and height
		BufferedImage rotatedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

		// Create an AffineTransform object for rotation
		AffineTransform at = new AffineTransform();
		at.setToRotation(Math.toRadians(rotationDegrees), width / 2, height / 2);

		// Create an AffineTransformOp object with the transform
		AffineTransformOp op = new AffineTransformOp(at, rotationType);

		// Perform the rotation
		this.setData((op.filter(ORIGINALIMAGE, rotatedImage)).getData());
		//Return rotated image as icon and save rotated image + add rotation to degrees
		
		
    }

	public void setRotation(double degrees) {
		rotationDegrees = 0;
		this.rotate(degrees);
    }
	
	public void setRotationType(RotationType type) {
		switch(type) {
		case BICUBIC:
			rotationType = BICUBIC;
			break;
		case BILINEAR:
			rotationType = BILINEAR;
			break;
		case PIXEL_PERFECT:
			rotationType = PIXEL_PERFECT;
			break;
		default:
			rotationType = BILINEAR;
			break;
		}
	}
	
	public BufferedImage getOriginalImage() {return ORIGINALIMAGE;}
	public int getRotationDegrees() {return rotationDegrees;}
	public int getRotationType() { return rotationType;}
}




