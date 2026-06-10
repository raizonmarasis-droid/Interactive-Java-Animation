import java.awt.*;
import javax.swing.*;
import java.awt.geom.*;

public class Cloud2 implements DrawingObject{
	private Circle c1;
	private Circle c2;
	private Circle c3;

	private double rotation = 0;

	public Cloud2(double x, double y){
		c1 = new Circle(x, y, 64, Color.WHITE);
		c2 = new Circle(x+(-12), y+(65-103),76, Color.WHITE);
		c3 = new Circle(x, y+(333-413), 64, Color.WHITE);

	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		g2d.rotate(Math.toRadians(rotation),380,765);
		c1.draw(g2d);
		c2.draw(g2d);
		c3.draw(g2d);
		g2d.setTransform(reset);
}
	public void rotate(){
		rotation -= 1.5;
}






}