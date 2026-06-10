/**
    The BuildingWalls2 class draws the second set of walls for the buildings,
	of which this is the bigger building.
	This class supports the BuildingWalls2 constructor and its following methods: 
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

public class BuildingWalls2 {
	private Color color;
	private double rotation;

	public BuildingWalls2(){
		color = new Color(224,224,224);
		rotation = 0;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		Path2D.Double p = new Path2D.Double();
		p.moveTo(16.29,459.56);
		p.lineTo(-110.49,383);
		p.lineTo(-166,474.93);
		p.lineTo(-39.22,551.49);
		p.lineTo(16.29,459.56);
		
		g2d.setColor(color);
		g2d.fill(p);

	}


}