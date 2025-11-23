package steele;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.util.LinkedList;

public class Type_B_GameObject extends GameObject {
	private int directionTimer = 0;
	private static final int DIRECTION_INTERVAL = 60;

	public Type_B_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.RIGHT);

		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("images/Type_B__Up.png"));
		imageList.add(new ImageIcon("images/Type_B_Right.png"));
		imageList.add(new ImageIcon("images/Type_B_Down.png"));
		imageList.add(new ImageIcon("images/Type_B_Left.png"));

	}

	@Override
	public void move(Canvas c) {
		
		if(directionTimer <= 0) {
			pickRandomDirection();
			directionTimer = DIRECTION_INTERVAL;
		} else {
			directionTimer--;
		}
		
		Icon icon = getCurrentImage();

		int iconWidth = icon.getIconWidth();
		int iconHeight = icon.getIconHeight();
		int canvasWidth = (int) c.getSize().getWidth();
		int canvasHeight = (int) c.getSize().getHeight();

		switch (getDirection()) {
		case Direction.UP:
			setY(getY() - getVelocity());
			if (getY() < 0) {
				setY(0);
				setDirection(Direction.DOWN);
			}
			break;
		case Direction.DOWN:
			setY(getY() + getVelocity());
			if (getY() > canvasHeight - iconHeight) {
				setY((int) (canvasHeight - iconHeight));
				setDirection(Direction.UP);
			}
			break;
		case Direction.RIGHT:
			setX(getX() + getVelocity());
			if (getX() > canvasWidth - iconWidth) {
				setX((int) (canvasWidth - iconWidth));
				setDirection(Direction.LEFT);
			}
			break;
		case Direction.LEFT:
			setX(getX() - getVelocity());
			if (getX() < 0) {
				setX(0);
				setDirection(Direction.RIGHT);
			}
			break;
		default:
			break;
		}

	}

	@Override
	public void setImage() {
		switch (getDirection()) {
		case Direction.UP:
			currentImage = 0;
			break;
		case Direction.RIGHT:
			currentImage = 3;
			break;
		case Direction.DOWN:
			currentImage = 2;
			break;
		case Direction.LEFT:
			currentImage = 1;
			break;
		}

	}
	
	private void pickRandomDirection() {
		int dir = (int)(Math.random() * 4) + 1; 
		
		setDirection(dir);
	}

}
