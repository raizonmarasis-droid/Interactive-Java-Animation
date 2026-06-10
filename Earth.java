/**
    The Earth class is the class that is being rotated around on, 
	with there being no rotate() method as found here and in SceneCanvas.
	This class supports the Earth constructor and its following methods: draw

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
import java.awt.geom.*;


public class Earth {
	private Rectangle sky;
	private Circle earth;
	private Circle black;
	private Circle gray;
	private Color color;

	private double x, y;

	public Earth(double x, double y){
		this.x = x;
		this.y = y;
		earth = new Circle(x - 112, y + 282, 981,new Color(51,153,102));
		black = new Circle(x - 112, y + 277, 981, Color.BLACK);
		gray = new Circle(x - 112, y + 272, 981, Color.GRAY);

	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		gray.draw(g2d);
		black.draw(g2d);
		earth.draw(g2d);
		g2d.setTransform(reset);
	}
}
