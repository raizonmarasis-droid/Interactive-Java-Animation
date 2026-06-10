/**
    The Cloud class draws and creates the clouds used in SceneCanvas.
	This class supports the Cloud constructor and its following methods: 
	draw and rotate

    @author Jiancarlo Rafael Cortes 245405
    @author Raizon Mar Asis 240375
    
    @version 05 March 2025

    We have not discussed the Java language code in our program
    with anyone other than our instructor or the teaching assistants
    assigned to this course.

    We have not used Java language code obtained from another student,
    or any other unauthorized source, either modified or unmodified.

    If any Java language code or documentation used in our program
    was obtained from another source, such as a textbook or website,
    that has been clearly noted with a proper citation in the comments
    of our program.

*/

import java.awt.*;
import javax.swing.*;
import java.awt.geom.*;

public class Cloud implements DrawingObject{
	private Circle c1;
	private Circle c2;
	private Circle c3;

	private double rotation = 0;

	public Cloud(double x, double y){
		c1 = new Circle(x, y, 64, Color.WHITE);
		c2 = new Circle(x+(65-103), y-12,76, Color.WHITE);
		c3 = new Circle(x+(333-413), y, 64, Color.WHITE);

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