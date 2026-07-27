package engine.tools;

import java.util.Random;

public class Limits {
	public static int[] limit;
	public final static Random alea = new Random();
	
	
	
	public static void checkl(int pos[], boolean wall) {
		if (pos.length > 2) {
			int parity;
			for (int i = 0; i < pos.length; i++) {
				parity = i % 2;
				pos[i] = checkln(pos[i], limit[parity], wall);
			}
		} else {
			pos[0] = checkln(pos[0], limit[0] - 1, wall);
			pos[1] = checkln(pos[1], limit[1], wall);
		}
	}

	public static int checkln(int pos, int limit, boolean wall) {
		if (!wall) {
			if (pos < 0) {
				pos += limit + 1;
			} else if (pos > limit) {
				pos -= limit + 1;
			}
		} else {
			if (pos < 0) {
				pos = 0;
			} else if (pos > limit) {
				pos = limit;
			}
		}
		return pos;
	}
}
