package game.assets;

import java.util.ArrayList;

import engine.assets.Frame;
import engine.assets.imageManipulation.*;
import engine.tools.Limits;
import game.main.GWindow;

public class Rain {
	private int hMod;
	private int vMod;
	private ArrayList<PriorityImage> droplets;
	private ArrayList<Integer> timer;
	private Animation decay;
	//private boolean paused;
	private Rotatable rotated;
	private int rotation;

	public Rain(int amount, char d) {
		droplets = new ArrayList<>();
		timer = new ArrayList<>();
		decay = new Animation("/game/images/rainf/rainf","png",100, 0, 0);
		//paused = false;
		int rotate = 45;
		
		
		switch (d) {
		case 'l':
			hMod = -1;
			rotate = 90;
			break;
		case 'r':
			hMod = 1;
			rotate = 0;
			break;
		default:
			hMod = 0;
			break;
		}
		
		decay.setRotation(rotate);
		vMod = 1;
		rotation = rotate;
		PriorityImage temp;
		rotated = new Rotatable("/game/images/rain.png");
		rotated.setRotation(rotate);
		for(int i=0; i < amount; i++) {
			temp = new PriorityImage(rotated, 0, 0);
			temp.setPosition(Limits.alea.nextInt(0,Limits.limit[0]),Limits.alea.nextInt(0,Limits.limit[1]));
			//timer.add(Limits.alea.nextInt(0,65));
			timer.add(0);
			droplets.add(temp);
			Frame.addImage(temp);
		}
	}
	
	public void startLoop(int moveAmount) {
		new Thread("Rain Loop") {
			public void run() {
				while(!GWindow.stop) {
					try {
						Thread.sleep(20);
					} catch (InterruptedException e) {
					}
					GWindow.rain.move(moveAmount);
				}
			}
		}.start();
	}
	
	
	public void move(int delta) {
		int[] dropPos;
		int count;
		for(int i=0; i < droplets.size(); i++) {
			count = timer.get(i);
			if(count == -1) continue;
			PriorityImage I = droplets.get(i);
			int index = i;
			
			dropPos = I.getPosition();
			dropPos[0] += hMod*delta*Limits.alea.nextInt(0,5);
			dropPos[1] += vMod*delta*Limits.alea.nextInt(1,5);
			/*if(droplets[i].getRotationDegrees() > 20) {
				droplets[i].setRotation(5);
			} else if (droplets[i].getRotationDegrees() < -20) {
				droplets[i].setRotation(-5);
			} else {
				droplets[i].rotate(Limits.alea.nextDouble(-3,3));
			}*/
			if(dropPos[1] >= Limits.limit[1]) dropPos[0] = Limits.alea.nextInt(0,game.main.GWindow.window.getWidth());
			Limits.checkl(dropPos, false);
			if(hMod == 0 && I.getPosition()[1] > dropPos[1]) {
				dropPos[0] += delta*Limits.alea.nextInt(1,4);
				Limits.checkl(dropPos, false);
			}
			
			if(count < 5) {
				I.setPosition(dropPos[0], dropPos[1]);
			}
			
			if(I.getY() >= Limits.limit[1]-100) timer.set(i, count+Limits.alea.nextInt(0,4));
			I.setInvisible(false);
			
			if(count >= 5) {
				timer.set(i, -1);
				I.setInvisible(true);
				new Thread("Rain Animation") {
					int index2 = index;
					final PriorityImage drop = I;
					public void run() {
						decay.setPosition(drop.getX(), drop.getY());
						Thread anim = decay.getAnimationThread();
						anim.start();
						try {
							anim.join();
						} catch (InterruptedException e) {}
						
						timer.set(index2, 0);
						drop.setPosition(Limits.alea.nextInt(0,game.main.GWindow.window.getWidth()), 0);
						drop.setInvisible(false);
					}
				}.start();
				
			} 
		}
		
	}
	
	public void manipulate(char key) {
		switch (key) {
		case 'l':
			hMod = -1;
			rotation = 90;
			break;
		case 'r':
			hMod = 1;
			rotation = 0;
			break;
		case 'p':
			hMod = 0;
			rotation = 45;
			break;
		}
		vMod = 1;

		decay.setRotation(rotation);
		for(PriorityImage i : droplets) {
			rotated.setRotation(rotation);
			i.setData(rotated.getData());
		}
	}
	
	
	public enum Direction {
		LEFT,
		RIGHT,
		DOWN,
		UP
	}

}
