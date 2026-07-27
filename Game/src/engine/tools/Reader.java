package engine.tools;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

public class Reader {
	public static BufferedImage pathToImage(String filepath) {
		try (InputStream in = Reader.class.getResourceAsStream(filepath);
			 BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
			return ImageIO.read(in);
		} catch (IOException e) {
			return null;
		}
	}

}
