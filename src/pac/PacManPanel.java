package pac;

import javax.swing.*;

import pac.Ghost.GhostState;
import pac.Ghost.Type;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.awt.Rectangle;

class PacManPanel extends JPanel implements ActionListener{
	private int nextExtraLifeScore = 10000;
	private int deathAnimationFrame = 0;//Adding death animation
	private final int TOTAL_DEATH_FRAMES = 12;
	private final int FRAME_DURATION = 6;
	private int deathAnimationTimer = 0;
	private final int DEATH_PAUSE_DURATION = 180;
	private int ghostsEatenInPellet = 0;
	private boolean powerPelletActive = false;
	private int frightenedTimer = 0;
	private boolean isFlashing;
	private static final int FRIGHTENED_DURATION = 60*8;
	private final int CHASE_DURATION = 60*20;
	private final int SCATTER_DURATION = 60*7;
	private int modeTimer = 0;
	private int currentModeDuration = CHASE_DURATION;
	ArrayList<Ghost> ghosts;
	public int totalPellets = 0;
	public int pelletsEaten = 0;
	public static final int STARTING = 0;//Adding game states
	public static final int PLAYING = 1;//Adding game states
	public static final int GAMEOVER = 2;//Adding game states
	public static final int DEAD = 3;//Adding game states
	public int gameState = STARTING;
	private int readyTimer = 0;
	private final int READY_DURATION = 180;
	private int blinkTimer = 0;
	private final int BLINK_SPEED = 10;
	public int lives = 3;
	private Font pacManFont;
	public int score = 0;
	public int highScore = 0;
	private int animationTimer = 0;
	private final int ANIMATION_SPEED = 2;//Lets try that out
	int delay = 1000/60;
	Timer gameLoop;
	PacManMaze maze;
	PacMan pacMan;
	
	//Adding TUNNEL
	private final int TUNNEL_LEFT_X = 0;
    private final int TUNNEL_Y = 7;
    private final int TUNNEL_RIGHT_X = 20;
	//Adding TUNNEL
	
	PacManPanel(){
		try {
			pacManFont = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/res/PacManWriting.ttf"));
			pacManFont = pacManFont.deriveFont(Font.BOLD, 24f);
		}catch(Exception e) {
			e.printStackTrace();
			pacManFont = new Font("SansSerif", Font.BOLD, 24);
		}
		gameLoop = new Timer(delay, this);
		gameLoop.start();
		maze = new PacManMaze();
		pacMan = new PacMan();
		calculateTotalPellets();
		ghosts = new ArrayList<Ghost>();
		int TILE_SIZE = maze.getTILE_SIZE();
		int OFFSET = (TILE_SIZE - 24)/2;
		
		Ghost ghost1 = new Ghost(Type.BLINKY, maze);
		ghosts.add(ghost1);
		ghost1.x = ghost1.getStartXTile()*TILE_SIZE + OFFSET;
		ghost1.y = ghost1.getStartYTile()*TILE_SIZE + OFFSET;
		
		Ghost ghost2 = new Ghost(Type.PINKY, maze);
		ghosts.add(ghost2);
		ghost2.x = ghost2.getStartXTile()*TILE_SIZE + OFFSET;
		ghost2.y = ghost2.getStartYTile()*TILE_SIZE + OFFSET;
		
		Ghost ghost3 = new Ghost(Type.INKY, maze);
		ghosts.add(ghost3);
		ghost3.x = ghost3.getStartXTile()*TILE_SIZE + OFFSET;
		ghost3.y = ghost3.getStartYTile()*TILE_SIZE + OFFSET;
		
		Ghost ghost4 = new Ghost(Type.CLYDE, maze);
		ghosts.add(ghost4);
		ghost4.x = ghost4.getStartXTile()*TILE_SIZE + OFFSET;
		ghost4.y = ghost4.getStartYTile()*TILE_SIZE + OFFSET;
		
		//ADDING A LOOP HERE
		for (Ghost ghost : ghosts) {
			ghost.determineDirection(pacMan, maze, ghosts);
		}
		//ADDING A LOOP HERE
		
		//DEBUG
		if (ghost1.RightImages == null || ghost1.RightImages.isEmpty()) {
		    System.err.println("KRİTİK HATA: Hayalet görsel listesi boş! Dosya yolunu kontrol et!");
		}
		//DEBUG
		this.setBackground(Color.BLACK);
		
		InputMap inputMap = this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		ActionMap actionMap = this.getActionMap();

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "upAction");
		actionMap.put("upAction", new UpAction());

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "leftAction");
		actionMap.put("leftAction", new LeftAction());

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "rightAction");
		actionMap.put("rightAction", new RightAction());

		inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "downAction");
		actionMap.put("downAction", new DownAction());

		setFocusable(true);
		requestFocusInWindow();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
	    blinkTimer = (blinkTimer + 1)%(BLINK_SPEED*2);
	    
	    if (gameState == STARTING) {
	    	if (readyTimer == 1) {
	    		SoundPlayer.play("pacman_beginning.wav");
	    	}
	    	readyTimer++;
	    	if(readyTimer >= READY_DURATION) {
	    		gameState = PLAYING;
	    		SoundPlayer.play("ghost_chase_one.wav", true);
	    	}
	    	repaint();//Added here
	    	return;//Added a return statement here
	    }
		
	    if (gameState == GAMEOVER) {
	    	repaint();
	    	return;
	    }
	    
	    //Not sure about this if statement
	    if (gameState == DEAD) {
	    	if (deathAnimationFrame < TOTAL_DEATH_FRAMES) {
	    		if (deathAnimationTimer % FRAME_DURATION == 0) {
		    		deathAnimationFrame++;
		    	}
	    	}
	    	deathAnimationTimer++;
	    	
	    	repaint();//Added here
	    	return;
	    }
	  //Not sure about this if statement
	    
	  //Removed the is statement
		if (powerPelletActive) {
			frightenedTimer--;
			
			if (frightenedTimer > 0 && frightenedTimer <= 60*2) {
				//We are going to add the fading animation of ghosts
				isFlashing = true;
			}else {
				isFlashing = false;
			}
			
			if (frightenedTimer <= 0) {
				powerPelletActive = false;
				isFlashing = false;
				
				SoundPlayer.stop("ghost_scared.wav");
				
				boolean anyGhostNotEaten = false;
				for (Ghost ghost : ghosts) {
					if (ghost.state != Ghost.GhostState.EATEN) {
						ghost.state = Ghost.GhostState.CHASE;
						anyGhostNotEaten = true;
					}
				}
				
				if (anyGhostNotEaten) {
					SoundPlayer.play("ghost_chase_one.wav", true);
				}
			}
		}
		
		modeTimer++;
		if (modeTimer >= currentModeDuration) {
			modeTimer = 0;
			
			if (ghosts.get(0).state == Ghost.GhostState.CHASE) {
				currentModeDuration = SCATTER_DURATION;
				for (Ghost ghost : ghosts) {
					ghost.state = Ghost.GhostState.SCATTER;
				}
				System.out.println("Scatter mode");
			}else {
				currentModeDuration = CHASE_DURATION;
				for (Ghost ghost : ghosts) {
					ghost.state = Ghost.GhostState.CHASE;
				}
				System.out.println("Chase mode");
			}
		}
		
    	int nextX = pacMan.x + pacMan.dx;
	    int nextY = pacMan.y + pacMan.dy;

	    if (pacMan.dx != 0 || pacMan.dy != 0) {
	    	
	    	animationTimer++;
	    	if (animationTimer >= ANIMATION_SPEED) {
	    		pacMan.currentFrameIndex = (pacMan.currentFrameIndex + 1)%2;
	    		animationTimer = 0;
	    	}
	    	
	    	Rectangle nextPosRect = new Rectangle(nextX, nextY, pacMan.width, pacMan.height);

	    	boolean collision = false;
	    	for (int y = 0; y < maze.getHeight(); y++) {
	    		for (int x = 0; x < maze.getWidth(); x++) {
	    			if (maze.getTile(x, y) == 1) {
	    				Rectangle wallRect = new Rectangle(x * maze.getTILE_SIZE(), y * maze.getTILE_SIZE(), maze.getTILE_SIZE(), maze.getTILE_SIZE());

	    				if (nextPosRect.intersects(wallRect)) {
	    					collision = true;
	    					break;
	    				}
	    			}
	    		}
	    		if (collision) {
	    			break;
	    		}
	    	}

	    	if (collision) {
	    		pacMan.dx = 0;
	    		pacMan.dy = 0;
	    		pacMan.currentFrameIndex = 0;
	    		animationTimer = 0;
	    	} else {
	    		pacMan.move();
	    		
	    		int TileX = (pacMan.x + pacMan.width / 2) / maze.getTILE_SIZE();
	    		int TileY = (pacMan.y + pacMan.height / 2) / maze.getTILE_SIZE();
	    		
	    		int tileValue = maze.getTile(TileX, TileY);
	    		
	    		if (tileValue == 2 || tileValue == 3) {
	    			maze.setTile(TileX, TileY, 0);
	    			
	    			if (tileValue == 2) {
		    			score += 10;
		    			SoundPlayer.play("pacman_chomp.wav");
		    		}else if (tileValue == 3) {
		    			ghostsEatenInPellet = 0;
		    			score += 50;
		    			SoundPlayer.play("pacman_eatfruit.wav");
		    			SoundPlayer.stop("ghost_chase_one.wav");
		    			SoundPlayer.stop("ghost_chase_two.wav");
		    			SoundPlayer.play("ghost_scared.wav", true);
		    			powerPelletActive = true;
		    			frightenedTimer = FRIGHTENED_DURATION;
		    			
		    			for (Ghost ghost : ghosts) {
		    				if (ghost.state != GhostState.FRIGHTENED) {
		    					ghost.state = GhostState.FRIGHTENED;
		    					ghost.dx = -ghost.dx;
		    					ghost.dy = -ghost.dy;
		    				}
		    			}
		    		}
	    			pelletsEaten++;
	    			
	    			while (score >= nextExtraLifeScore) {
	    				SoundPlayer.play("pacman_extrapac.wav");
	    				lives++;
	    				nextExtraLifeScore +=10000;
	    			}
	    			
	    			if (pelletsEaten == totalPellets) {
	    				levelComplete();
	    			}
	    		}
	    		
	    		if (pacMan.x <= (TUNNEL_LEFT_X)*maze.getTILE_SIZE()) {
	    			pacMan.x = (TUNNEL_RIGHT_X)*maze.getTILE_SIZE() - pacMan.width;
	    		}else if (pacMan.x >= (TUNNEL_RIGHT_X)*maze.getTILE_SIZE()) {
	    			pacMan.x = (TUNNEL_LEFT_X)*maze.getTILE_SIZE() + pacMan.width;
	    		}
	    	}
	    }
	    
	    for (Ghost ghost : ghosts) {
	    	ghost.updateAnimation();
	    	
	    	int currentSpeed = Ghost.GHOST_SPEED;
	    	
	    	if (ghost.state == Ghost.GhostState.EATEN) {
	    		currentSpeed = Ghost.EATEN_SPEED;
	    	}
	    	
	    	if (ghost.state == Ghost.GhostState.FRIGHTENED) {
	    		currentSpeed = Ghost.FRIGHTENED_SPEED;
	    	}
	    	
	    	if (ghost.dx != 0) {
	    		ghost.dx = (ghost.dx > 0) ? currentSpeed : -currentSpeed;
	    	}
	    	if (ghost.dy != 0) {
	    		ghost.dy = (ghost.dy > 0) ? currentSpeed : -currentSpeed;
	    	}
	    	
	    	int ghostNextX = ghost.x + ghost.dx;
	    	int ghostNextY = ghost.y + ghost.dy;
	    	
	    	boolean collision = false;
	    	Rectangle nextPosRect = new Rectangle(ghostNextX, ghostNextY, ghost.width, ghost.height);
	    	
	    	for (int y = 0; y < maze.getHeight(); y++) {
	    		for (int x = 0; x < maze.getWidth(); x++) {
	    			if (maze.getTile(x, y) == 1) {
	    				Rectangle wallRect = new Rectangle(x*maze.getTILE_SIZE(), y*maze.getTILE_SIZE(), maze.getTILE_SIZE(), maze.getTILE_SIZE());
	    				if (nextPosRect.intersects(wallRect)) {
	    					collision = true;
	    					break;
	    				}
	    			}
	    		}
	    		if (collision) {
	    			break;
	    		}
	    	}
	    	
	    	if (collision) {
	    		ghost.dx = 0;
	    		ghost.dy = 0;
	    		
	    		ghost.determineDirection(pacMan, maze, ghosts);
	    	}else {
	    		ghost.move();
	    		
	    		//Adding new logic
	    		int TILE_SIZE = maze.getTILE_SIZE();
	    		
	    		if (ghost.x % TILE_SIZE == (TILE_SIZE - ghost.width)/2 && 
	    				ghost.y % TILE_SIZE == (TILE_SIZE - ghost.height)/2) {
	    			if (ghost.state != Ghost.GhostState.EATEN) { 
		    	        ghost.determineDirection(pacMan, maze, ghosts);
		    	    }
	    		}
	    		//Adding new logic
	    		
	    		int TUNNEL_LEFT_X = getTUNNEL_LEFT_X();
	    		int TUNNEL_RIGHT_X = getTUNNEL_RIGHT_X();
	    		
	    		if (ghost.x <= (TUNNEL_LEFT_X)*maze.getTILE_SIZE()) {
	    			ghost.x = (TUNNEL_RIGHT_X)*maze.getTILE_SIZE() - ghost.width;
	    		}else if (ghost.x >= (TUNNEL_RIGHT_X)*maze.getTILE_SIZE()) {
	    			ghost.x = (TUNNEL_LEFT_X)*maze.getTILE_SIZE() + ghost.width;
	    		}
	    	}
	    	
	    	if (pacMan.getBounds().intersects(ghost.getBounds())) {
	    		if (powerPelletActive && ghost.state == Ghost.GhostState.FRIGHTENED) {
	    			ghost.state = Ghost.GhostState.EATEN;
	    			
	    			SoundPlayer.play("pacman_eatghost.wav");
	    			
	    			ghostsEatenInPellet++;
	    			score += 200*(int) Math.pow(2, ghostsEatenInPellet - 1);
	    			
	    			ghost.determineDirection(pacMan, maze, ghosts);
	    			
	    			int eatenSpeed = Ghost.EATEN_SPEED;
	    			if (ghost.dx != 0) {
	    				ghost.dx = (ghost.dx > 0) ? eatenSpeed : -eatenSpeed;
	    			}
	    			if (ghost.dy != 0) {
	    				ghost.dy = (ghost.dy > 0) ? eatenSpeed : -eatenSpeed;
	    			}
	    		}else if (ghost.state == Ghost.GhostState.CHASE || ghost.state == Ghost.GhostState.SCATTER) {
	    			if (gameState == PLAYING) {
	    				lives--;
	    				SoundPlayer.stop("ghost_chase_one.wav");
	    				SoundPlayer.stop("ghost_chase_two.wav");
	    				SoundPlayer.stop("ghost_scared.wav");
	    				SoundPlayer.play("pacman_death.wav");
	    				gameState = DEAD;
	    				pacMan.dx = 0;
	    				pacMan.dy = 0;
	    				
	    				for (Ghost ghosting : ghosts) {
	    					ghosting.dx = 0;
	    					ghosting.dy = 0;
	    				}
	    				
	    				new Timer(4000, event->{
	    					((Timer)event.getSource()).stop();
	    					if (lives <= 0) {
		    					gameOver();
		    				}else {
		    					resetAfterDeath();
		    				}
	    				}).start();
	    				
	    				repaint();//Added repaint() here
	    				return;
	    			}
	    		}
	    	}
	    	if (ghost.state == Ghost.GhostState.EATEN) {
	    		int currentTileX = (ghost.x + ghost.width/2)/maze.getTILE_SIZE();
	    		int currentTileY = (ghost.y + ghost.height/2)/maze.getTILE_SIZE();
	    		
	    		int targetX = ghost.getStartXTile();
	    		int targetY = ghost.getStartYTile();
	    		
	    		if (currentTileX == targetX && currentTileY == targetY) {
	    			ghost.state = Ghost.GhostState.CHASE;
	    			
	    			int TILE_SIZE = maze.getTILE_SIZE();
	    			int OFSET = (TILE_SIZE - Ghost.GHOST_WIDTH)/2;
	    			
	    			ghost.x = targetX * TILE_SIZE + OFSET;
	    			ghost.y = targetY * TILE_SIZE + OFSET;
	    			
	    			ghost.dx = 0;
	    			ghost.dy = 0;
	    		}
	    	}
	    }
	    //Removed the is statement

	    if (!this.isFocusOwner()) {
	        this.requestFocusInWindow();
	    }

	    repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		int xOffset = (getWidth() - maze.getPixelWidth()) / 2;
		int yOffset = (getHeight() - maze.getPixelHeight()) / 2;

		for (int y = 0; y < maze.getHeight(); y++) {
			for (int x = 0; x < maze.getWidth(); x++) {
				int tile = maze.getTile(x, y);

				int xPos = x * maze.getTILE_SIZE() + xOffset;
				int yPos = y * maze.getTILE_SIZE() + yOffset;

				if (tile == 1) {
					g.setColor(new Color(102, 0, 153));
					g.fillRect(xPos, yPos, maze.getTILE_SIZE(), maze.getTILE_SIZE());
				} else if (tile == 2) {
					g.setColor(new Color(255, 204, 153));
					int dotSize = 8;
					g.fillOval(xPos + (maze.getTILE_SIZE() - dotSize) / 2, yPos + (maze.getTILE_SIZE() - dotSize) / 2, dotSize, dotSize);
				} else if (tile == 3) {
					g.setColor(new Color(255, 204, 153));
					int powerPelletSize = 16;
					g.fillOval(xPos + (maze.getTILE_SIZE() - powerPelletSize) / 2, yPos + (maze.getTILE_SIZE() - powerPelletSize) / 2, powerPelletSize, powerPelletSize);
				}
			}
		}
		
		if (gameState == STARTING || gameState == PLAYING) {
			BufferedImage pacImg;
			if (pacMan.dx > 0) {
				pacImg = pacMan.pacManRightImgs.get(pacMan.currentFrameIndex);
			}else if (pacMan.dx < 0) {
				pacImg = pacMan.pacManLeftImgs.get(pacMan.currentFrameIndex);
			}else if (pacMan.dy < 0) {
				pacImg = pacMan.pacManUpImgs.get(pacMan.currentFrameIndex);
			}else if (pacMan.dy > 0) {
				pacImg = pacMan.pacManDownImgs.get(pacMan.currentFrameIndex);
			}else {
				pacImg = pacMan.pacManStartImg;
			}
			g.drawImage(pacImg, pacMan.x + xOffset, pacMan.y + yOffset, pacMan.width, pacMan.height, null);
		}else if (gameState == DEAD) {
			if (deathAnimationFrame < TOTAL_DEATH_FRAMES) {
				BufferedImage deathImg = pacMan.pacManDeadImgs.get(deathAnimationFrame);
				g.drawImage(deathImg, pacMan.x + xOffset, pacMan.y + yOffset, pacMan.width, pacMan.height, null);
			}
		}
		
		//Adding Ghosts
		System.out.println("--- HAYALET ÇİZİM ALANI BAŞLANGIÇ ---");
		for (Ghost ghost : ghosts) {
			System.out.println("BİR HAYALET OBJESİ İÇİN DÖNGÜ ÇALIŞTI");
			BufferedImage currentGhostImage = ghost.getCurrentImage(isFlashing);
			
			if (currentGhostImage != null) {
				g.drawImage(currentGhostImage,
						ghost.x + xOffset,
						ghost.y + yOffset,
						ghost.width, ghost.height, null);
			}
		}
		System.out.println("--- HAYALET ÇİZİM ALANI BİTİŞ ---");
		//Adding Ghosts
			
		g.setColor(Color.WHITE);
		g.setFont(pacManFont);
		g.drawString("SCORE "+score, 10, 24);
		g.drawString("HIGH SCORE "+highScore, 500, 24);
		
		if (blinkTimer < BLINK_SPEED) {
			g.drawString("1UP", 10, 50);
		}
		
		if (lives < 0) {
			g.setColor(Color.RED);
			g.drawString("GAME OVER", 500, 500);
		}else if (lives > 0 && gameState != GAMEOVER) {
			BufferedImage pacImg = pacMan.pacManLeftImgs.get(0);
			int lifeDrawX = 10;//maze.getPixelWidth() - 90 + xOffset
			for (int i = 0; i < lives; i++) {
				g.drawImage(pacImg, lifeDrawX + (i*40), 640, pacMan.width, pacMan.height, null);
			}
		}
		
		if (gameState == STARTING) {
			g.setColor(Color.YELLOW);
			g.drawString("READY!", 600, 350);
		}else if (gameState == GAMEOVER) {
			g.setColor(Color.RED);
			String gameOverText = "GAME OVER";
			
			FontMetrics fm = g.getFontMetrics(pacManFont);
			int textWidth = fm.stringWidth(gameOverText);
			int textHeight = fm.getHeight();
			
			int centerX = getWidth()/2;
			int centerY = getHeight()/2;
			
			int drawX = centerX - (textWidth/2);
			int drawY = centerY + (textHeight/2);
			
			g.drawString(gameOverText, drawX, drawY-35);
		}
	}
	
	private class UpAction extends AbstractAction {
		@Override
		public void actionPerformed(ActionEvent e) {
			System.out.println("UP tuşu basıldı!");
			pacMan.dx = 0;
			pacMan.dy = -3;
		}
	}

	private class LeftAction extends AbstractAction {
		@Override
		public void actionPerformed(ActionEvent e) {
			System.out.println("LEFT tuşu basıldı!");
			pacMan.dx = -3;
			pacMan.dy = 0;
		}
	}

	private class RightAction extends AbstractAction {
		@Override
		public void actionPerformed(ActionEvent e) {
			System.out.println("RIGHT tuşu basıldı!");
			pacMan.dx = 3;
			pacMan.dy = 0;
		}
	}

	private class DownAction extends AbstractAction {
		@Override
		public void actionPerformed(ActionEvent e) {
			System.out.println("DOWN tuşu basıldı!");
			pacMan.dx = 0;
			pacMan.dy = 3;
		}
	}
	
	public void restartGame() {
		score = 0;
		lives = 3;
		pelletsEaten = 0;
		levelComplete();
		if (!gameLoop.isRunning()) {
			gameLoop.start();
		}
	}
	
	public void resetAfterDeath() {
		int TILE_SIZE = maze.getTILE_SIZE();
		int OFFSET = (TILE_SIZE - pacMan.width)/2;
		
		pacMan.x = 10 * TILE_SIZE + OFFSET;
		pacMan.y = 7 * TILE_SIZE + OFFSET;
		pacMan.dx = 0;
		pacMan.dy = 0;
		animationTimer = 0;
		pacMan.currentFrameIndex = 0;
		
		for (Ghost ghost : ghosts) {
			int startX = ghost.getStartXTile();
			int startY = ghost.getStartYTile();
			
			ghost.x = startX * TILE_SIZE + OFFSET;
			ghost.y = startY * TILE_SIZE + OFFSET;
			
			ghost.state = Ghost.GhostState.CHASE;
			ghost.dx = 0;
			ghost.dy = 0;
			
			ghost.determineDirection(pacMan, maze, ghosts);
		}
		
		powerPelletActive = false;
		frightenedTimer = 0;
		isFlashing = false;
		ghostsEatenInPellet = 0;
		
		modeTimer = 0;
		currentModeDuration = CHASE_DURATION;
		
		deathAnimationFrame = 0;
		deathAnimationTimer = 0;
		
		SoundPlayer.stop("ghost_chase_one.wav");
		SoundPlayer.stop("ghost_chase_two.wav");
		SoundPlayer.stop("ghost_scared.wav");
		
		gameState = STARTING;
		readyTimer = 0;
		
		//Removed the thread for waiting
		
		gameLoop.start();
		//repaint(); call is removed
	}
	
	public void gameOver() {
		if (score > highScore) {
			highScore = score;
		}
		
		SoundPlayer.stop("ghost_chase_one.wav");
		SoundPlayer.stop("ghost_chase_two.wav");
		SoundPlayer.stop("ghost_scared.wav");
		SoundPlayer.stop("pacman_beginning.wav");
		SoundPlayer.stop("pacman_chomp.wav");
		SoundPlayer.stop("pacman_death.wav");
		SoundPlayer.stop("pacman_eatfruit.wav");
		SoundPlayer.stop("pacman_eatghost.wav");
		SoundPlayer.stop("pacman_extrapac.wav");
		SoundPlayer.stop("pacman_intermission.wav");
		
		gameState = GAMEOVER;
		repaint();
		gameLoop.stop();
	}
	
	public void levelComplete() {
		SoundPlayer.stop("ghost_chase_one.wav");
		SoundPlayer.stop("ghost_chase_two.wav");
		SoundPlayer.stop("ghost_scared.wav");
		SoundPlayer.stop("pacman_beginning.wav");
		SoundPlayer.play("pacman_intermission.wav");
		
		gameState = STARTING;
		readyTimer = 0;
		
		maze = new PacManMaze();
		
		pelletsEaten = 0;
		calculateTotalPellets();
		
		pacMan.x = 10 * 30 + (30 - 24) / 2;
		pacMan.y = 7 * 30 + (30 - 24) / 2;
		pacMan.dx = 0;
		pacMan.dy = 0;
		
		ghosts.clear();
		
		int TILE_SIZE = maze.getTILE_SIZE();
		int OFFSET = (TILE_SIZE - 24)/2;
		
		Ghost ghost1 = new Ghost(Type.BLINKY, maze);
		ghosts.add(ghost1);
		ghost1.x = ghost1.getStartXTile()*TILE_SIZE + OFFSET;
		ghost1.y = ghost1.getStartYTile()*TILE_SIZE + OFFSET;
		ghost1.dx = 0;
		ghost1.dy = 0;
		
		Ghost ghost2 = new Ghost(Type.PINKY, maze);
		ghosts.add(ghost2);
		ghost2.x = ghost2.getStartXTile()*TILE_SIZE + OFFSET;
		ghost2.y = ghost2.getStartYTile()*TILE_SIZE + OFFSET;
		ghost2.dx = 0;
		ghost2.dy = 0;
		
		Ghost ghost3 = new Ghost(Type.INKY, maze);
		ghosts.add(ghost3);
		ghost3.x = ghost3.getStartXTile()*TILE_SIZE + OFFSET;
		ghost3.y = ghost3.getStartYTile()*TILE_SIZE + OFFSET;
		ghost3.dx = 0;
		ghost3.dy = 0;
		
		Ghost ghost4 = new Ghost(Type.CLYDE, maze);
		ghosts.add(ghost4);
		ghost4.x = ghost4.getStartXTile()*TILE_SIZE + OFFSET;
		ghost4.y = ghost4.getStartYTile()*TILE_SIZE + OFFSET;
		ghost4.dx = 0;
		ghost4.dy = 0;
		
		for (Ghost ghost : ghosts) {
			ghost.state = Ghost.GhostState.CHASE;
			ghost.dx = 0;
			ghost.dy = 0;
			ghost.determineDirection(pacMan, maze, ghosts);
		}
	}
	
	public void calculateTotalPellets() {
		totalPellets = 0;
		for (int y = 0; y < maze.getHeight(); y++) {
			for (int x = 0; x < maze.getWidth(); x++) {
				if (maze.getTile(x, y) == 2 || maze.getTile(x, y) == 3) {
					totalPellets++;
				}
			}
		}
	}
	
	public PacMan getPacMan() {
		return pacMan;
	}

	public int getTUNNEL_LEFT_X() {
		return TUNNEL_LEFT_X;
	}

	public int getTUNNEL_Y() {
		return TUNNEL_Y;
	}

	public int getTUNNEL_RIGHT_X() {
		return TUNNEL_RIGHT_X;
	}

	public int getAnimationTimer() {
		return animationTimer;
	}

	public void setAnimationTimer(int animationTimer) {
		this.animationTimer = animationTimer;
	}

	public int getANIMATION_SPEED() {
		return ANIMATION_SPEED;
	}

	public boolean isPowerPelletActive() {
		return powerPelletActive;
	}

	public void setPowerPelletActive(boolean powerPelletActive) {
		this.powerPelletActive = powerPelletActive;
	}

	public int getFrightenedTimer() {
		return frightenedTimer;
	}

	public void setFrightenedTimer(int frightenedTimer) {
		this.frightenedTimer = frightenedTimer;
	}

	public static int getFrightenedDuration() {
		return FRIGHTENED_DURATION;
	}

	public boolean isFlashing() {
		return isFlashing;
	}

	public void setFlashing(boolean isFlashing) {
		this.isFlashing = isFlashing;
	}

	public int getGhostsEatenInPellet() {
		return ghostsEatenInPellet;
	}

	public void setGhostsEatenInPellet(int ghostsEatenInPellet) {
		this.ghostsEatenInPellet = ghostsEatenInPellet;
	}

	public int getNextExtraLifeScore() {
		return nextExtraLifeScore;
	}

	public void setNextExtraLifeScore(int nextExtraLifeScore) {
		this.nextExtraLifeScore = nextExtraLifeScore;
	}

	public int getDEATH_PAUSE_DURATION() {
		return DEATH_PAUSE_DURATION;
	}
}