/**
    The BuildingWindows2 class draws the second set of windows for the buildings,
	of which this is the bigger building.
	This class supports the BuildingWindows2 constructor and its following methods: 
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

public class BuildingWindows2{
	private double x;
	private double y;
	private Color color;


	public BuildingWindows2(double x, double y, Color c){
		this.x = x;
		this.y = y;
		color = c;
		
				
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Path2D.Double w1 = new Path2D.Double();
		w1.moveTo(x,y);
		w1.lineTo(x+(-39.7-(-22.12)),y+(436.81-448.3));
		w1.lineTo(x+(-51.19-(-22.12)),y+(454.39-448.3));
		w1.lineTo(x+(-33.61-(-22.12)),y+(465.88-448.3));
		w1.lineTo(x,y);
		g2d.setColor(color);
		g2d.fill(w1);


		

	}


}