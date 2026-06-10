/**
    The BuildingWindows1 class draws the second set of windows for the buildings,
	of which this is the smaller building.
	This class supports the BuildingWindows1 constructor and its following methods: 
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

public class BuildingWindows1{
	private double x;
	private double y;
	private Color color;


	public BuildingWindows1(double x, double y, Color c){
		this.x = x;
		this.y = y;
		color = c;
		
				
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Path2D.Double w1 = new Path2D.Double();
		w1.moveTo(x,y);
		w1.lineTo(x+(57.76-79.08),y+(342-369.76));
		w1.lineTo(x+(30-79.08),y+(363.31-369.76));
		w1.lineTo(x+(51.31-79.08),y+(391.08-369.76));
		w1.lineTo(x,y);
		g2d.setColor(color);
		g2d.fill(w1);


		

	}


}