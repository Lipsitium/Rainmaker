package engine.exceptions;

public class invalidVectors2D extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public invalidVectors2D(int[] vector) {
		super("The vector for Hitbox must be of size 2 (x,y). Vector: " + vectorToString(vector));
	}

	public invalidVectors2D(String message) {
		super(message);
	}

	private static String vectorToString(int[] vector) {
		String output = "{";
		vector.toString();
		int index = 0;
		for (int i = 0; i < vector.length - 1; i++) {
			index += 1;
			output += vector[i] + ",";
		}
		output += vector[index] + "}";
		return output;

	}
}
