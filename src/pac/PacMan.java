package pac;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.awt.Rectangle;

import javax.imageio.ImageIO;

class PacMan {
	public int currentFrameIndex = 0;
	int x, y, width, height, dx, dy;
	BufferedImage pacManStartImg;
	ArrayList<BufferedImage> pacManRightImgs;
	ArrayList<BufferedImage> pacManLeftImgs;
	ArrayList<BufferedImage> pacManUpImgs;
	ArrayList<BufferedImage> pacManDownImgs;
	ArrayList<BufferedImage> pacManDeadImgs;

	PacMan(){
		x = 10 * 30 + (30 - 24) / 2;
		y = 7 * 30 + (30 - 24) / 2;
		dx = 0;
		dy = 0;
		try {
			pacManStartImg = ImageIO.read(getClass().getResource("/res/PacManBeginEnd.png"));

			width = 24;
			height = 24;

			pacManRightImgs = new ArrayList<BufferedImage>();
			pacManRightImgs.add(ImageIO.read(getClass().getResource("/res/PacManRightClose.png")));
			pacManRightImgs.add(ImageIO.read(getClass().getResource("/res/PacManRightOpen.png")));

			pacManLeftImgs = new ArrayList<BufferedImage>();
			pacManLeftImgs.add(ImageIO.read(getClass().getResource("/res/PacManLeftClose.png")));
			pacManLeftImgs.add(ImageIO.read(getClass().getResource("/res/PacManLeftOpen.png")));

			pacManUpImgs = new ArrayList<BufferedImage>();
			pacManUpImgs.add(ImageIO.read(getClass().getResource("/res/PacManUpClose.png")));
			pacManUpImgs.add(ImageIO.read(getClass().getResource("/res/PacManUpOpen.png")));

			pacManDownImgs = new ArrayList<BufferedImage>();
			pacManDownImgs.add(ImageIO.read(getClass().getResource("/res/PacManDownClose.png")));
			pacManDownImgs.add(ImageIO.read(getClass().getResource("/res/PacManDownOpen.png")));

			pacManDeadImgs = new ArrayList<BufferedImage>();
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManBeginEnd.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieOne.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieTwo.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieThree.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieFour.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieFive.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieSix.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieSeven.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieEight.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieNine.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManDieTen.png")));
			pacManDeadImgs.add(ImageIO.read(getClass().getResource("/res/PacManPop.png")));

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void move() {
		x += dx;
		y += dy;
	}

	public Rectangle getBounds() {
		return new Rectangle(x, y, width, height);
	}
}