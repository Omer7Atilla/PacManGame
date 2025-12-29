package pac;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.awt.Point;
import javax.imageio.ImageIO;

class Ghost {
	public static final int EATEN_SPEED = 2;
	public static final int FRIGHTENED_SPEED = 1;
	int currentFrameIndex = 0;
	private static final int BLINKY_START_X_TILE = 19;
	private static final int BLINKY_START_Y_TILE = 1;
	private static final int PINKY_START_X_TILE = 1;
	private static final int PINKY_START_Y_TILE = 1;
	private static final int INKY_START_X_TILE = 19;
	private static final int INKY_START_Y_TILE = 15;
	private static final int CLYDE_START_X_TILE = 1;
	private static final int CLYDE_START_Y_TILE = 15;
	public static final int GHOST_WIDTH = 24;
    public static final int GHOST_HEIGHT = 24;
    public static final int GHOST_SPEED = 2;
	int x, y, width, height, dx, dy;
	ArrayList<BufferedImage> RightImages;
	ArrayList<BufferedImage> LeftImages;
	ArrayList<BufferedImage> UpImages;
	ArrayList<BufferedImage> DownImages;
	ArrayList<BufferedImage> FrightenedImages;
	ArrayList<BufferedImage> EyeBallsImages;
	
	public enum Type{
		BLINKY,
		PINKY,
		INKY,
		CLYDE
	}
	
	public enum GhostState{
		SCATTER,
		CHASE,
		FRIGHTENED,
		EATEN
	}
	
	public Type GhostType;
	public GhostState state;
	
	private final Point blinkyScatterTarget = new Point(19, 0);
	private final Point pinkyScatterTarget = new Point(0, 0);
	private final Point inkyScatterTarget = new Point(19, 16);
	private final Point clydeScatterTarget = new Point(0, 16);
	
	Ghost(Type type, PacManMaze maze){
		GhostType = type;
		state = GhostState.CHASE;
		
		if (GhostType == Type.BLINKY) {
			try {
				RightImages = new ArrayList<BufferedImage>();
				
				RightImages.add(ImageIO.read(getClass().getResource("/res/BlinkyRightOne.png")));
				RightImages.add(ImageIO.read(getClass().getResource("/res/BlinkyRightTwo.png")));
				
				LeftImages = new ArrayList<BufferedImage>();
				
				LeftImages.add(ImageIO.read(getClass().getResource("/res/BlinkyLeftOne.png")));
				LeftImages.add(ImageIO.read(getClass().getResource("/res/BlinkyLeftTwo.png")));
				
				UpImages = new ArrayList<BufferedImage>();
				
				UpImages.add(ImageIO.read(getClass().getResource("/res/BlinkyUpOne.png")));
				UpImages.add(ImageIO.read(getClass().getResource("/res/BlinkyUpTwo.png")));
				
				DownImages = new ArrayList<BufferedImage>();
				
				DownImages.add(ImageIO.read(getClass().getResource("/res/BlinkyDownOne.png")));
				DownImages.add(ImageIO.read(getClass().getResource("/res/BlinkyDownTwo.png")));
				
				FrightenedImages = new ArrayList<BufferedImage>();
				
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedOne.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedTwo.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedThree.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedFour.png")));
				
				EyeBallsImages = new ArrayList<BufferedImage>();

				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsOne.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsTwo.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsThree.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsFour.png")));
			}catch(Exception e) {
				System.err.println("GÖRSEL YÜKLENEME KRİTİK HATA! Ghost Tipi: "+GhostType);
				e.printStackTrace();
			}
			
			if (RightImages != null) {
				width = RightImages.get(0).getWidth();
				height = RightImages.get(0).getHeight();
			}else {
				width = 24;
				height = 24;
			}
			
			//determineDirection();
			
		}else if (GhostType == Type.PINKY) {
			try {
				RightImages = new ArrayList<BufferedImage>();
				
				RightImages.add(ImageIO.read(getClass().getResource("/res/PinkyRightOne.png")));
				RightImages.add(ImageIO.read(getClass().getResource("/res/PinkyRightTwo.png")));
				
				LeftImages = new ArrayList<BufferedImage>();
				
				LeftImages.add(ImageIO.read(getClass().getResource("/res/PinkyLeftOne.png")));
				LeftImages.add(ImageIO.read(getClass().getResource("/res/PinkyLeftTwo.png")));
				
				UpImages = new ArrayList<BufferedImage>();
				
				UpImages.add(ImageIO.read(getClass().getResource("/res/PinkyUpOne.png")));
				UpImages.add(ImageIO.read(getClass().getResource("/res/PinkyUpTwo.png")));
				
				DownImages = new ArrayList<BufferedImage>();
				
				DownImages.add(ImageIO.read(getClass().getResource("/res/PinkyDownOne.png")));
				DownImages.add(ImageIO.read(getClass().getResource("/res/PinkyDownTwo.png")));
				
				FrightenedImages = new ArrayList<BufferedImage>();
				
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedOne.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedTwo.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedThree.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedFour.png")));
				
				EyeBallsImages = new ArrayList<BufferedImage>();

				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsOne.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsTwo.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsThree.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsFour.png")));
			}catch(Exception e) {
				System.err.println("GÖRSEL YÜKLENEME KRİTİK HATA! Ghost Tipi: "+GhostType);
				e.printStackTrace();
			}
			
			if (RightImages != null) {
				width = RightImages.get(0).getWidth();
				height = RightImages.get(0).getHeight();
			}else {
				width = 24;
				height = 24;
			}
			
			//determineDirection();
			
		}else if (GhostType == Type.INKY) {
			try {
				RightImages = new ArrayList<BufferedImage>();
				
				RightImages.add(ImageIO.read(getClass().getResource("/res/InkyRightOne.png")));
				RightImages.add(ImageIO.read(getClass().getResource("/res/InkyRightTwo.png")));
				
				LeftImages = new ArrayList<BufferedImage>();
				
				LeftImages.add(ImageIO.read(getClass().getResource("/res/InkyLeftOne.png")));
				LeftImages.add(ImageIO.read(getClass().getResource("/res/InkyLeftTwo.png")));
				
				UpImages = new ArrayList<BufferedImage>();
				
				UpImages.add(ImageIO.read(getClass().getResource("/res/InkyUpOne.png")));
				UpImages.add(ImageIO.read(getClass().getResource("/res/InkyUpTwo.png")));
				
				DownImages = new ArrayList<BufferedImage>();
				
				DownImages.add(ImageIO.read(getClass().getResource("/res/InkyDownOne.png")));
				DownImages.add(ImageIO.read(getClass().getResource("/res/InkyDownTwo.png")));
				
				FrightenedImages = new ArrayList<BufferedImage>();
				
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedOne.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedTwo.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedThree.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedFour.png")));
				
				EyeBallsImages = new ArrayList<BufferedImage>();

				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsOne.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsTwo.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsThree.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsFour.png")));
			}catch(Exception e) {
				System.err.println("GÖRSEL YÜKLENEME KRİTİK HATA! Ghost Tipi: "+GhostType);
				e.printStackTrace();
			}
			
			if (RightImages != null) {
				width = RightImages.get(0).getWidth();
				height = RightImages.get(0).getHeight();
			}else {
				width = GHOST_WIDTH;
				height = GHOST_HEIGHT;
			}
			
			//determineDirection();
			
		}else if (GhostType == Type.CLYDE) {
			try {
				RightImages = new ArrayList<BufferedImage>();
				
				RightImages.add(ImageIO.read(getClass().getResource("/res/ClydeRightOne.png")));
				RightImages.add(ImageIO.read(getClass().getResource("/res/ClydeRightTwo.png")));
				
				LeftImages = new ArrayList<BufferedImage>();
				
				LeftImages.add(ImageIO.read(getClass().getResource("/res/ClydeLeftOne.png")));
				LeftImages.add(ImageIO.read(getClass().getResource("/res/ClydeLeftTwo.png")));
				
				UpImages = new ArrayList<BufferedImage>();
				
				UpImages.add(ImageIO.read(getClass().getResource("/res/ClydeUpOne.png")));
				UpImages.add(ImageIO.read(getClass().getResource("/res/ClydeUpTwo.png")));
				
				DownImages = new ArrayList<BufferedImage>();
				
				DownImages.add(ImageIO.read(getClass().getResource("/res/ClydeDownOne.png")));
				DownImages.add(ImageIO.read(getClass().getResource("/res/ClydeDownTwo.png")));
				
				FrightenedImages = new ArrayList<BufferedImage>();
				
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedOne.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedTwo.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedThree.png")));
				FrightenedImages.add(ImageIO.read(getClass().getResource("/res/FrightenedFour.png")));
				
				EyeBallsImages = new ArrayList<BufferedImage>();

				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsOne.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsTwo.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsThree.png")));
				EyeBallsImages.add(ImageIO.read(getClass().getResource("/res/EyeBallsFour.png")));
			}catch(Exception e) {
				System.err.println("GÖRSEL YÜKLENEME KRİTİK HATA! Ghost Tipi: "+GhostType);
				e.printStackTrace();
			}
			
			if (RightImages != null) {
				width = RightImages.get(0).getWidth();
				height = RightImages.get(0).getHeight();
			}else {
				width = 24;
				height = 24;
			}
			
			//determineDirection();
		}
		width = 24;
		height = 24;
	}

	public void determineDirection(PacMan pacMan, PacManMaze maze, ArrayList<Ghost> ghostList) {
		// TODO Auto-generated method stub
		
		int TILE_SIZE = maze.getTILE_SIZE();
		int OFSET = (TILE_SIZE - width)/2;
		int currentTileX = (this.x + this.width/2)/TILE_SIZE;
		int currentTileY = (this.y + this.height/2)/TILE_SIZE;
		
		this.x = currentTileX * TILE_SIZE + OFSET;
		this.y = currentTileY * TILE_SIZE + OFSET;
		
		Point targetTile = getTargetTile(pacMan, maze, ghostList);
		
		int[][] possibleDirections = {
				{0, -GHOST_SPEED},
				{0, GHOST_SPEED},
				{-GHOST_SPEED, 0},
				{GHOST_SPEED, 0}
		};
		
		double minDistance = Double.MAX_VALUE;
		
		int bestDx = this.dx;
		int bestDy = this.dy;
		
		for (int[] dir : possibleDirections) {
			int newDx = dir[0];
			int newDy = dir[1];
			
			if (newDx == -this.dx && newDy == -this.dy) {
				continue;
			}
			
			int directionX = newDx == 0 ? 0 : newDx/Math.abs(newDx);
			int directionY = newDy == 0 ? 0 : newDy/Math.abs(newDy);
			
			int nextTileX = currentTileX + directionX;
			int nextTileY = currentTileY + directionY;
			
			if (nextTileX >= 0 && nextTileX < maze.getWidth() && 
					nextTileY >= 0 && nextTileY < maze.getHeight() && 
					maze.getTile(nextTileX, nextTileY) != 1) {
				double distance = Math.sqrt(Math.pow(targetTile.x-nextTileX, 2)
						+ Math.pow(targetTile.y-nextTileY, 2));
				
				if (distance < minDistance) {
					minDistance = distance;
					bestDx = newDx;
					bestDy = newDy;
				}
			}
		}
		this.dx = bestDx;
		this.dy = bestDy;
	}

	public void move() {
		x += dx;
		y += dy;
	}
	
	public int getStartXTile() {
		if (GhostType == Type.BLINKY) return BLINKY_START_X_TILE;
		if (GhostType == Type.PINKY) return PINKY_START_X_TILE;
		if (GhostType == Type.INKY) return INKY_START_X_TILE;
		if (GhostType == Type.CLYDE) return CLYDE_START_X_TILE;
		return 0;
	}
	
	public int getStartYTile() {
		if (GhostType == Type.BLINKY) return BLINKY_START_Y_TILE;
		if (GhostType == Type.PINKY) return PINKY_START_Y_TILE;
		if (GhostType == Type.INKY) return INKY_START_Y_TILE;
		if (GhostType == Type.CLYDE) return CLYDE_START_Y_TILE;
		return 0;
	}
	
	public Point getTargetTile(PacMan pacMan, PacManMaze maze, ArrayList<Ghost> ghostList) {
		if (this.state == GhostState.EATEN) {
			return new Point(getStartXTile(), getStartYTile());
		}
		
		if (this.state == GhostState.SCATTER) {
			if (GhostType == Type.BLINKY) return blinkyScatterTarget;
			if (GhostType == Type.PINKY) return pinkyScatterTarget;
			if (GhostType == Type.INKY) return inkyScatterTarget;
			if (GhostType == Type.CLYDE) return clydeScatterTarget;
		}
		
		int pacTileX = (pacMan.x + pacMan.width/2)/maze.getTILE_SIZE();
		int pacTileY = (pacMan.y + pacMan.height/2)/maze.getTILE_SIZE();
		
		int pacDx = pacMan.dx > 0 ? 1 : (pacMan.dx < 0 ? -1 : 0);
		int pacDy = pacMan.dy > 0 ? 1 : (pacMan.dy < 0 ? -1 : 0);
		
		boolean isMovingUp = pacDy < 0;
		
		if (GhostType == Type.BLINKY) {
			return new Point(pacTileX, pacTileY);
		}else if (GhostType == Type.PINKY) {
			int targetX = pacTileX + 4*pacDx;
			int targetY = pacTileY + 4*pacDy;
			
			if (isMovingUp) {
				targetX = pacTileX - 4;
				targetY = pacTileY - 4;
			}
			return new Point(targetX, targetY);
		}else if (GhostType == Type.CLYDE) {
			int currentX = (this.x + this.width/2)/maze.getTILE_SIZE();
			int currentY = (this.y + this.height/2)/maze.getTILE_SIZE();
			
			double distance = Math.sqrt(Math.pow(pacTileX - currentX, 2) + Math.pow(pacTileY - currentY, 2));
			
			if (distance > 8.0) {
				return new Point(pacTileX, pacTileY);
			}else {
				return clydeScatterTarget;
			}
		}else if (GhostType == Type.INKY) {
			Ghost blinky = null;
			for (Ghost ghost : ghostList) {
				if (ghost.GhostType == Type.BLINKY) {
					blinky = ghost;
					break;
				}
			}
			
			if (blinky == null) {
				int targetX = pacTileX + 2*pacDx;
				int targetY = pacTileY + 2*pacDy;
				
				return new Point(targetX, targetY);
			}
			
			int p1X = pacTileX + 2*pacDx;
			int p1Y = pacTileY + 2*pacDy;
			
			if (isMovingUp) {
				p1X = pacTileX - 2;
				p1Y = pacTileY - 2;
			}
			
			int blinkyTileX = (blinky.x + blinky.width/2)/maze.getTILE_SIZE();
			int blinkyTileY = (blinky.y + blinky.height/2)/maze.getTILE_SIZE();
			
			int targetX = p1X + (p1X - blinkyTileX);
			int targetY = p1Y + (p1Y - blinkyTileY);
			
			return new Point(targetX, targetY);
		}
		return new Point(pacTileX, pacTileY);
	}
	
	public void updateAnimation() {
		currentFrameIndex++;
		if (currentFrameIndex > 100) {
			currentFrameIndex = 0;
		}
	}
	
	public BufferedImage getCurrentImage(boolean panelIsFlashing) {
		int frame = (currentFrameIndex/4)%2;
		
		if (this.state == GhostState.EATEN) {
			if (dx > 0) return EyeBallsImages.get(0);
			if (dx < 0) return EyeBallsImages.get(1);
			if (dy > 0) return EyeBallsImages.get(2);
			if (dy < 0) return EyeBallsImages.get(3);
			
			return EyeBallsImages.get(3);
		}
		
		if (this.state == GhostState.FRIGHTENED) {
			if (panelIsFlashing) {
				int flashFrame = (currentFrameIndex/4)%4;
				return FrightenedImages.get(flashFrame);
			}else {
				return FrightenedImages.get(frame);
			}
		}
		
		if (dx > 0) {
			return RightImages.get(frame);
		}else if (dx < 0) {
			return LeftImages.get(frame);
		}else if (dy > 0) {
			return DownImages.get(frame);
		}else if (dy < 0) {
			return UpImages.get(frame);
		}
		
		if (!DownImages.isEmpty()) {
			return DownImages.get(0);
		}
		
		return null;
	}
	
	public Rectangle getBounds() {
		return new Rectangle(x, y, width, height);
	}
}
