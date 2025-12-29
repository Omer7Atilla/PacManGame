package pac;

public class PacManTest {
	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				PacManFrame frame = new PacManFrame();
				frame.panel.requestFocusInWindow();
			}
			
		});
	}
}
