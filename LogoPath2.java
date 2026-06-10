/**
    The LogoPath2 class draws the second set of curved lines for the Logo.
	This class supports the LogoPath2 constructor and its following methods: 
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

public class LogoPath2 {
    private double x, y;
	private Color color;

	public LogoPath2(double x, double y, Color c){
		this.x = x;
		this.y = y;
		color = c;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Path2D.Double p = new Path2D.Double(); 

        // 44.5, 102.5

        p.moveTo(x, y);
        p.curveTo(x + 17, y - 52, x + 78, y - 52, x + 95, y);

        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(color);
		g2d.draw(p);
        g2d.setTransform(reset);
    }
}
