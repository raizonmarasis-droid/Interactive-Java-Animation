/**
    The Sky class draws and creates the sky used in SceneCanvas.
	This class supports the Sky constructor and its following methods: 
	draw and rotate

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

public class Sky implements DrawingObject {

    private Rectangle2 sky;
    private double x, y, rotation;

    public Sky(double x, double y){
		this.x = x;
		this.y = y;

		sky = new Rectangle2(x, y, 4000, 4000, new Color(42, 43, 128), new Color(204,255,255));

        rotation = 0;
	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();

        g2d.rotate(Math.toRadians(rotation), 380, 550);
		sky.draw(g2d);

		g2d.setTransform(reset);
	}

    public void rotate(){
		rotation-=1.5;
	}
}
