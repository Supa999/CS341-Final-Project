package steele;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.Timer;
import java.awt.Toolkit;
import java.awt.Dimension;
import java.awt.Color;

public class Canvas extends JComponent implements ActionListener, KeyListener {
	private static final long serialVersionUID = 1L;
	
	private JFrame frame;
	private Timer gameLoopTimer;
	private List<GameObject> gameObjectList;
	private int highlighted = -1;

	public Canvas() {
		// TASK 1: CREATE A LIST OF CHARACTERS THAT WILL APPEAR ON THE CANVAS
		gameObjectList = new LinkedList<GameObject>();

		// TASK 2: CREATE A WINDOW FOR THE APPLICATION
		frame = new JFrame("Animation Canvas");
		frame.setSize(800, 800);
		Toolkit toolkit = Toolkit.getDefaultToolkit();

		Dimension screenSize = toolkit.getScreenSize();

		frame.setLocation((screenSize.width - frame.getWidth()) / 2, (screenSize.height - frame.getHeight()) / 2);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(this);

		// TASK 3: CONSTRUCT A TIMER FOR GAME LOOP
		gameLoopTimer = new Timer(25, this);
		gameLoopTimer.start();

		setFocusable(true);
		requestFocusInWindow();
		setFocusTraversalKeysEnabled(false);
		addKeyListener(this);

		// TASK 4: MAKE THE WINDOW VISIBLE
		frame.setVisible(true);
	}

	/**
	 * Adds GameObjects to the List, which are latter added to the Canvas
	 */
	public synchronized void addGameObject(GameObject sprite) {
		System.out.println("Adding Game Object to Canvas...");
		gameObjectList.add(sprite);
	}

	/**
	 * Draws the GameObject graphic onto the Canvas
	 */
	@Override
	public synchronized void paintComponent(Graphics g) {
		super.paintComponent(g);
		for (int i = 0; i < gameObjectList.size(); i++) {
			GameObject s = gameObjectList.get(i);
			s.draw(this, g);

			// Draw highlight box
			if (i == highlighted) {
				g.setColor(Color.RED);
				g.drawRect(s.getX() - 2, s.getY() - 2, s.getCurrentImage().getIconWidth() + 4,
						s.getCurrentImage().getIconHeight() + 4);
			}
		}
	}

	// ****************************************************
	// Canvas must implement the inherited abstract method
	// ActionListener.actionPerformed(ActionEvent)
	public synchronized void actionPerformed(ActionEvent e) {
		for (GameObject gameObject : gameObjectList) {
			gameObject.move(this);
			gameObject.setImage();
		}
		repaint();
	}

	// ****************************************************
	// Canvas must implement the inherited abstract methods
	// for KeyListener

	public void keyTyped(KeyEvent e) {
	}

	public void keyPressed(KeyEvent e) {
		if (highlighted == -1) {
			return;
		}
		int key = e.getKeyCode();
		GameObject g = gameObjectList.get(highlighted);

		if (g instanceof Type_D_GameObject) {
			switch (key) {
			case KeyEvent.VK_DOWN:
				g.setDirection(Direction.DOWN);
				break;
			case KeyEvent.VK_UP:
				g.setDirection(Direction.UP);
				break;
			case KeyEvent.VK_RIGHT:
				g.setDirection(Direction.LEFT);
				break;
			case KeyEvent.VK_LEFT:
				g.setDirection(Direction.RIGHT);
				break;
			}
		}

	}

	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_TAB) {
			highlighted += 1;
			if (highlighted == gameObjectList.size()) {
				highlighted = 0;
			}
		}
		GameObject s = gameObjectList.get(highlighted);
		if (s instanceof Type_D_GameObject && e.getKeyCode() != KeyEvent.VK_TAB) {
			s.setDirection(Direction.NONE);
		} else {
			s.setVelocity(s.getVelocity() + 1);
		}

	}

}
