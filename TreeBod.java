/**
    The TreeBod class draws the body/stem of the tree found in the Tree class.
	This class supports the TreeBod constructor and its following methods: 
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

public class TreeBod{
	private double x, y;
	private Color color;

	public TreeBod(double x, double y, Color c){
		this.x = x;
		this.y = y;
		color = c;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Path2D.Double p = new Path2D.Double();
		p.moveTo(x,y);
		p.lineTo(x-10,y+10);
		p.lineTo(x-15,y+24);
		p.lineTo(x-16,y+45);
		p.lineTo(x-14,y+50);
		p.lineTo(x-22,y+45);
		p.lineTo(x-31,y+50);
		p.lineTo(x-25,y+33);
		p.lineTo(x-26,y+12);
		p.lineTo(x-24,y+2);
		p.lineTo(x-27,y-4);
		p.lineTo(x-19,y-1);
		p.lineTo(x-17,y+6);
		p.lineTo(x-13,y+1);
		p.lineTo(x-9,y-2);
		p.lineTo(x,y);
		g2d.setColor(color);
		g2d.fill(p);

	}


}