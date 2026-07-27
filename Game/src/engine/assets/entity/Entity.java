package engine.assets.entity;


public abstract class Entity{
	private double health;
	private Hitbox hitbox;
	private String name;


	public Entity(double health, int[][] hitbox, String name) {
		this.health = health;
		this.hitbox = new Hitbox(hitbox[0], hitbox[1]);
		this.name = name;
	}
	
	public Entity(double health, Hitbox hitbox, String name) {
		this.health = health;
		this.hitbox = hitbox;
		this.name = name;
	}
	
	public double getHealth() {return health;}
	public Hitbox getHitbox() {return hitbox;}
	public String getName() {return name;}

}
