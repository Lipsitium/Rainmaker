package engine.assets.particle;

import java.awt.image.BufferedImage;

import engine.assets.imageManipulation.Rotatable;
import engine.exceptions.invalidVectors2D;

public class Particle extends Rotatable {
	private int[] pos;
	
	
	public Particle(String filepath, int x, int y) {
		super(filepath);
		pos = new int[] {x,y};
	}

	
	public Particle(BufferedImage image, int x, int y) {
		super(image);
		pos = new int[] {x,y};
	}

	public int[] getPosition() { return pos;}
	public void setPosition(int[] pos) { 
		if(pos.length != 2) {
			throw new invalidVectors2D("Position vector must have 2 numbers only");
		} else {
			this.pos = pos;
		}
	}
	
}
