package game.assets;


import engine.assets.Frame;
import engine.assets.entity.Entity;
import engine.assets.imageManipulation.Animation;
import engine.assets.imageManipulation.PriorityImage;
import engine.assets.imageManipulation.Rotatable;

public class Player extends Entity{

	public PriorityImage sprite = new PriorityImage("/game/images/player.png", -200, 1);
	private Rotatable image = new Rotatable("/game/images/player.png");
	public Animation anim;
	public Animation raintest;
	
	public Player() {
		super(2, new int[2][2], "A");
		anim = new Animation("/game/images/particle/part", "png", 100, sprite.getPriority()+20, sprite.getUpperPriority());
		raintest = new Animation("/game/images/rainf/rainf","png", 100, sprite.getPriority()+20, sprite.getUpperPriority());
		
		
	}

	public int[] GetHitbox() {
		int[] placeholder = { 0, 0, 0, 0 };

		return placeholder;
	}
	
	public void render() {
		Frame.addImage(sprite);
	}

	public void move(int deltax, int deltay) {
		int[] pos = sprite.getPosition();
		pos[0] += deltax;
		pos[1] += deltay;
		sprite.setPosition(pos[0], pos[1]);
	}
	
	public PriorityImage getSprite() {
		return sprite;
	}
	
	public void action(char key) {
		if(key == 'c') {
			anim.setPosition(sprite.getX()+50, sprite.getY());
			anim.start();
		} else if (key == 'v') {
			anim.rotate(180);
			anim.setPosition(sprite.getX(), sprite.getY());
			anim.start();
		} 
		if(key == 'g') {
			raintest.setPosition(sprite.getX(), sprite.getY());
			raintest.start();
		}
			
	}
	
	public void rotate(double degrees) {
		image.rotate(degrees);
		sprite.setData(image.getData());
	}
}
