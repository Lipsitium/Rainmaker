package engine.tests;

import engine.assets.entity.Hitbox;

public class TestHitbox {
	public static void main(String args[]) {
		int[] vector1 = new int[2];
		int[] initial = { 1, 0 };
		int[] vector2 = new int[2];
		boolean mistake = false;

		Hitbox test = new Hitbox(initial, vector1);

		System.out.println("Origin: " + vectorToString(test.getOrigin()));
		System.out.println("Destination: " + vectorToString(test.getDestination()) + "\n\n");

		int[][][] box = test.createBox();
		for (int i = 0; i < box.length; i++) {
			for (int j = 0; j < box[i].length; j++) {
				System.out.print(vectorToString(box[i][j]) + " ");
			}
			System.out.println();
		}

		/*
		 * for(int i=0; i < 9 && !mistake; i++) { vector2[0] = initial[0]+i%3;
		 * vector2[1] = initial[1]-i/3; Hitbox test = new Hitbox(vector2,vector1);
		 * 
		 * test.move(2, 2); test.move(-2, -2);
		 * 
		 * System.out.println("Vectors: "+vectorToString(vector1)+" "+vectorToString(
		 * vector2)); System.out.println("Origin: "+vectorToString(test.getOrigin()));
		 * System.out.println("Destination: "+vectorToString(test.getDestination())+
		 * "\n\n");
		 * 
		 * if(test.getOrigin()[0] > test.getDestination()[0] || test.getOrigin()[1] >
		 * test.getDestination()[1]) { mistake = true; }
		 * 
		 * }
		 */
		if (mistake) {
			System.out.println("Hitbox failed at vector: " + vectorToString(vector2));
		}

	}

	private static String vectorToString(int[] vector) {
		String output = "{";
		int index = 0;
		for (int i = 0; i < vector.length - 1; i++) {
			index += 1;
			output += vector[i] + ",";
		}
		output += vector[index] + "}";
		return output;

	}
}
