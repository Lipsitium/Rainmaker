package engine.assets.entity;

import engine.exceptions.invalidVectors2D;

public class Hitbox {
	private static final int vectorSize = 2;

	private int[] origin;
	private int[] destination;
	private int width;
	private int height;

	public Hitbox(int[] vector1, int[] vector2) throws invalidVectors2D {
		// This is just in case I forget that they must be of size two or else there
		// would be just extra o less values than needed
		if (vector1.length != vectorSize) throw new invalidVectors2D(vector1);
		else if (vector2.length != vectorSize) throw new invalidVectors2D(vector2);

		origin = new int[2];
		destination = new int[2];
		
		int differenceX = vector1[0]-vector2[0];
		int differenceY = vector1[1]-vector2[1];
		

		// Basic logic so that origin ALWAYS is the up left/up/left and destination
		// ALWAYS is right bottom/bottom/right
		if(differenceX < 0) {
			origin[0] = vector1[0];
			destination[0] = vector2[0];
		} else {
			origin[0] = vector2[0];
			destination[0] = vector1[0];
		}
		
		if(differenceY < 0) {
			origin[1] = vector1[1];
			destination[1] = vector2[1];
		} else {
			origin[1] = vector2[1];
			destination[1] = vector1[1];
		}
		

		height = Math.abs(differenceY);
		width = Math.abs(differenceX);

	}

	public Hitbox(int[] vector, int width, int height) throws invalidVectors2D {
		this(vector, new int[] { vector[0] + width, vector[1] + height });
	}

	public Hitbox(int x, int y, int width, int height) throws invalidVectors2D {
		this(new int[] { x, y }, width, height);
	}

	public void move(int dx, int dy) {
		origin[0] += dx;
		origin[1] += dy;
		destination[0] += dx;
		destination[1] += dy;
	}

	public boolean checkCollison(Hitbox hit) {
		int[] oH = hit.getOrigin();

		return origin[0] < oH[0] + hit.getWidth() && origin[0] + width > oH[0] && origin[1] < oH[1] + hit.getHeight()
				&& origin[1] + height > oH[1];

	}

	public int[][][] createBox() {
		int boundY = destination[1] - origin[1] + 1;
		int boundX = destination[0] - origin[0] + 1;

		int[][][] box = new int[boundY][boundX][2];

		for (int y = 0; y < boundY; y++) {
			for (int x = 0; x < boundX; x++) {
				box[y][x][0] = origin[0] + x;
				box[y][x][1] = origin[1] + y;
			}
		}
		return box;
	}

	public int[] getOrigin() {
		return origin;
	}

	public int[] getDestination() {
		return destination;
	}

	public int getHeight() {
		return height;
	}

	public int getWidth() {
		return width;
	}

}
