package game.assets;

import engine.assets.Frame;
import engine.assets.imageManipulation.PriorityImage;
import engine.assets.imageManipulation.Rotatable;

public class Generic{
	
	public PriorityImage sprite;
	public Rotatable image;
	
	public Generic(int x, int y,int priority, int upperPriority) {
		sprite = new PriorityImage("/game/images/player.png", priority, upperPriority) {{
			setPosition(x, y);
		}};
		image = new Rotatable("/game/images/player.png");
	}
	
	public void rotate(double degrees) {
		image.rotate(degrees);
		sprite.setData(image.getData());
	}
	
	
	public void render() {
		Frame.addImage(sprite);
	}
}
