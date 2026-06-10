/**
    The Rectangle2 class implements DrawingObject in order to be able to be called
	by multiple other classes that need a Rectangle2 object.
	What makes this different from the normal Rectangle class is the implementation
	of the GradientPaint, which needs two colors, startColor and endColor.
	This class supports the Rectangle2 constructor and its following methods: draw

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

public class Rectangle2 {
    private double x, y, w, h;
	private Color startColor, endColor;

	public Rectangle2(double x, double y, double w, double h, Color c1, Color c2){
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
		startColor = c1;
        endColor = c2;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Rectangle2D.Double r = new Rectangle2D.Double(x,y,w,h);

        GradientPaint grade = new GradientPaint(0, 0, startColor, 0, 1200, endColor);

		g2d.setPaint(grade);
		g2d.fill(r);

		g2d.setTransform(reset);
	}

}
