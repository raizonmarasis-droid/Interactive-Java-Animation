/**
    The Line class implements DrawingObject in order to be able to be called
	by multiple other classes that need a Line object.
	This class supports the Line constructor and its following methods: draw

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

public class Line {
	private double x1,y1,x2,y2;
	private Color color;

	public Line(double x1, double y1,double x2, double y2, Color c){
		this.x1 = x1;
		this.y1 = y1;
		this.x2 = x2;
		this.y2 = y2;
		color = c;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Line2D.Double r = new Line2D.Double(x1,y1,x2,y2);
		g2d.setColor(color);
		g2d.draw(r);

	}


}