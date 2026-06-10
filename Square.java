/**
    The Square class implements DrawingObject in order to be able to be called
	by multiple other classes that need a Square object.
	This class supports the Square constructor and its following methods: draw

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

public class Square {
	private double x, y, size;
	private Color color;

	public Square(double x, double y, double size, Color c){
		this.x = x;
		this.y = y;
		this.size = size;
		color = c;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Rectangle2D.Double r = new Rectangle2D.Double(x,y,size,size);
		g2d.setColor(color);
		g2d.fill(r);

	}


}