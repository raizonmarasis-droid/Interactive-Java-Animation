/**
    The Tree class draws and creates the first set of trees used in SceneCanvas.
 	It calls its specific drawing class Treebod.
	This class supports the Tree constructor and its following methods: 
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


public class Tree implements DrawingObject{
	private TreeBod stem;
	private Circle leaf1; 
	private Circle leaf2; 
	private Circle leaf3;  
	private Circle leaf4; 
	private Circle leaf5; 
	private Circle leaf6; 
	private Circle leaf7;

	private double rotation;

	public Tree(double x, double y){
		stem = new TreeBod(x,y,new Color(153,51,0));
		leaf1= new Circle(x-15,y-42,47, new Color(0,128,0));
		leaf2= new Circle(x-9,y-53,44, new Color(0,128,0));
		leaf3= new Circle(x-34,y-80,44, new Color(0,128,0));
		leaf4= new Circle(x-60,y-65,44, new Color(0,128,0));
		leaf5= new Circle(x-66,y-53,44, new Color(0,128,0));
		leaf6= new Circle(x-54,y-37,44, new Color(0,128,0));
		leaf7= new Circle(x-31,y-70,44, new Color(0,128,0));
		rotation = 0;

	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		g2d.rotate(Math.toRadians(rotation),380,765);
		stem.draw(g2d);
		leaf1.draw(g2d);
		leaf2.draw(g2d);
		leaf3.draw(g2d);
		leaf4.draw(g2d);
		leaf5.draw(g2d);
		leaf6.draw(g2d);
		leaf7.draw(g2d);

		g2d.setTransform(reset);
		
	}

	public void rotate(){
		rotation-=1.5;
	}
}