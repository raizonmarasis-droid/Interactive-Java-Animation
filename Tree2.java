/**
    The Tree2 class draws and creates the second set of trees used in SceneCanvas.
	It calls its specific drawing class PineTreeLeaf.
	This class supports the Tree2 constructor and its following methods: 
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

public class Tree2 implements DrawingObject {

    private PineTreeLeaf leaves;
    private Rectangle stem;
    private double rotation;

    public Tree2(double s1, double s2, double x, double y) {
    	stem = new Rectangle(s1,s2,82,14,new Color(153,51,0));
    	leaves = new PineTreeLeaf(x,y, new Color(0,128,0));
        
    }

    public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		g2d.rotate(Math.toRadians(rotation),380,765);
		stem.draw(g2d);
		leaves.draw(g2d);
		g2d.setTransform(reset);
		
	}

    public void rotate(){
		rotation-=1.5;
	}
}
