package steele;

public class Controller {

	public static void main(String[] args) {
		Canvas canvas = new Canvas();
		
		canvas.requestFocus();
		
		
		Type_A_GameObject a = new Type_A_GameObject(400,75);
		Type_B_GameObject b = new Type_B_GameObject(200,200);
		Type_C_GameObject c = new Type_C_GameObject(100,400);
		Type_D_GameObject d = new Type_D_GameObject(450,500);
		
		canvas.addGameObject(a);
		canvas.addGameObject(b);
		canvas.addGameObject(c);
		canvas.addGameObject(d);
		
	}
	
}
