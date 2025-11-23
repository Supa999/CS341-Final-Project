package steele;

import javax.swing.ImageIcon;
import javax.swing.Icon;
import java.util.LinkedList;

public class Type_C_GameObject extends GameObject {
	private int directionTimer = 0;
	private static final int DIRECTION_INTERVAL = 60;

	public Type_C_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.RIGHT);

		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("images/Type_C_Left.png"));
		imageList.add(new ImageIcon("images/Type_C_Right.png"));

	}

	@Override
	public void move(Canvas c) {
		Icon icon = getCurrentImage();

		int iconWidth = icon.getIconWidth();
		int canvasWidth = (int) c.getSize().getWidth();
		
		if(directionTimer <= 0) {
			pickRandomDirection();
			directionTimer = DIRECTION_INTERVAL;
		} else {
			directionTimer--;
		}

		switch (getDirection()) {
		case Direction.LEFT:
			setX(getX() - getVelocity());
			if (getX() < 0) {
				setX(0);
				setDirection(Direction.RIGHT);
			}
			break;
		case Direction.RIGHT:
			setX(getX() + getVelocity());
			if (getX() > canvasWidth - iconWidth) {
				setX((int) (canvasWidth - iconWidth));
				setDirection(Direction.LEFT);
			}
			break;
		default:
			break;

		}
	}

	@Override
	public void setImage() {
		switch (getDirection()) {
		case Direction.NONE:
			break;
		case Direction.LEFT:
			currentImage = 1;
			break;
		case Direction.RIGHT:
			currentImage = 0;
		}

	}
	
	private void pickRandomDirection() {
		int dir = Math.random() < 0.5 ? Direction.LEFT : Direction.RIGHT;
		setDirection(dir);
	}

}
