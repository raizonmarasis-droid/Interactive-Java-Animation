/**
    The LogoPath1 class draws the first set of curved lines for the Logo.
	This class supports the LogoPath1 constructor and its following methods: 
	draw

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

public class LogoPath1 {
    private double x, y;
	private Color color;

	public LogoPath1(double x, double y, Color c){
		this.x = x;
		this.y = y;
		color = c;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Path2D.Double p = new Path2D.Double();

        p.moveTo(x,y);
        p.curveTo(x + 21.5, y + 45, x + 75.5, y + 45, x + 94, y);

        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(color);
		g2d.draw(p);
        g2d.setTransform(reset);
    }
}
