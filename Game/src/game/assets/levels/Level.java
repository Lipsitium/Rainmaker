package game.assets.levels;

public class Level {
	public String[][] layout;
	
	//TODO: Completely redo all of this
	
	public Level() {
		layout = new String[2][1];
		for (int i = 0; i < layout.length; i++) {
			if (i == 0 || i == layout.length - 1) {
				for (int j = 0; j < layout[j].length; j++) {
					layout[i][j] = "|";
				}
			} else {
				layout[i][0] = "-";
				layout[i][layout[i].length - 1] = "-";
				for (int j = 0; j < layout[j].length; j++) {
					if (layout[i][j] == null) {
						layout[i][j] = "";
					}
				}
			}
		}
	}

	public void render() {
		
	}

}
