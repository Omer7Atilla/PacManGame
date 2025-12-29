package pac;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

class PacManFrame extends JFrame implements ActionListener{
	JMenuBar menuBar;
	JMenu quit;
	JMenuItem exit;
	JMenu help;
	JMenuItem about;
	JMenuItem howToPlay;
	JMenu retry;
	JMenuItem tryAgain;
	PacManPanel panel;
	PacManFrame(){
		panel = new PacManPanel();
		this.setTitle("Pac-Man");
		this.add(panel);
		menuBar = new JMenuBar();
		quit = new JMenu("Quit");
		exit = new JMenuItem("Exit");
		exit.addActionListener(this);
		quit.add(exit);
		menuBar.add(quit);
		help = new JMenu("Help");
		about = new JMenuItem("About");
		about.addActionListener(this);
		help.add(about);
		howToPlay = new JMenuItem("How to play?");
		howToPlay.addActionListener(this);
		help.add(howToPlay);
		menuBar.add(help);
		retry = new JMenu("Retry");
		tryAgain = new JMenuItem("Try Again");
		tryAgain.addActionListener(this);
		retry.add(tryAgain);
		menuBar.add(retry);
		this.setJMenuBar(menuBar);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == exit) {
			System.exit(0);
		}else if (e.getSource() == about) {
			JOptionPane.showMessageDialog(null, "Pac-Man by Ömer ATİLLA", "Information Message", JOptionPane.INFORMATION_MESSAGE);
		}else if (e.getSource() == howToPlay) {
			JTextArea textArea = new JTextArea();
			textArea.setText("Pac-Man Game Rules\r\n"
					+ "Objective: Clear the maze of all yellow dots (pellets) to advance to the next level.\r\n"
					+ "\r\n"
					+ "Controls:\r\n"
					+ "\r\n"
					+ "Up Arrow: Moves Pac-Man up.\r\n"
					+ "\r\n"
					+ "Down Arrow: Moves Pac-Man down.\r\n"
					+ "\r\n"
					+ "Left Arrow: Moves Pac-Man left.\r\n"
					+ "\r\n"
					+ "Right Arrow: Moves Pac-Man right.\r\n"
					+ "\r\n"
					+ "Scoring:\r\n"
					+ "\r\n"
					+ "Small Yellow Dots: 10 points each.\r\n"
					+ "\r\n"
					+ "Large Power Pellets: 50 points each.\r\n"
					+ "\r\n"
					+ "Eaten Ghosts: Points increase with each ghost eaten (200, 400, 800, 1600).\r\n"
					+ "\r\n"
					+ "Game Dynamics:\r\n"
					+ "\r\n"
					+ "Ghosts: There are four ghosts in the game. They will chase you and try to block your path.\r\n"
					+ "\r\n"
					+ "Power Pellets: When you eat a large yellow dot, the ghosts will turn blue and try to escape. During this time, you can eat the ghosts by touching them.\r\n"
					+ "\r\n"
					+ "Lives: You start the game with 3 lives. You lose a life each time you touch a ghost. The game ends when you lose all your lives.\r\n"
					+ "\r\n"
					+ "Tips:\r\n"
					+ "\r\n"
					+ "Observe the ghosts' movements to develop a strategy.\r\n"
					+ "\r\n"
					+ "Use power pellets at the right time to get rid of ghosts and earn bonus points.\r\n"
					+ "\r\n"
					+ "Use the tunnels on both sides of the maze to quickly move from one side to the other.");
			textArea.setEditable(false);
			JFrame howToPlayFrame = new JFrame("How To Play?");
			howToPlayFrame.add(textArea);
			howToPlayFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
			howToPlayFrame.setSize(1000, 1000);
			howToPlayFrame.setResizable(false);
			howToPlayFrame.setVisible(true);
		}else if (e.getSource() == tryAgain) {
			panel.restartGame();
			panel.repaint();
		}
	}
}