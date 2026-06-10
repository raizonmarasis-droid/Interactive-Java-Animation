/**
    The Bus class draws and creates the bus used in SceneCanvas.
	This class supports the Bus constructor and its following methods: 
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


public class Bus{
	private Rectangle body1;
	private Rectangle body2;
	private Circle body3;
	private Rectangle window1;
	private Rectangle window2;
	private Rectangle window3;
	private Rectangle window4;
	private Rectangle bumper;
	private Rectangle exhaust;
	private Rectangle top;
	private Circle nose;
	private Circle wheelf;
	private Circle wheelb;
	private Circle mags1f;
	private Circle mags2f;
	private Circle mags1b;
	private Circle mags2b;
	private Circle outlight;
	private Circle light;
	private Circle bilog1;
	private Circle bilog2;
	private Line design1;
	private Line design2;
	private Line design3;
	private Line design4;
	private Line design5;
	private Line design6;
	private Line design7;
	private Line design8;
	private double rotation;

	private double x;
	private double y;

	//Constructor that accept an x and y values as coordinates
	public Bus(double x, double y){
		this.x = x;
		this.y = y;
		body1 = new Rectangle(x, y, 128, 66, new Color(255,204,0));
		body2 = new Rectangle(x + 0.68, y - 18, 91, 23, new Color(255,204,0));
		body3 = new Circle(x + 79, y - 20, 50, new Color(255,204,0));
		nose = new Circle(x + 114, y + 29, 37, new Color(255,204,0));
		window1 = new Rectangle(x + 76, y + 1.63, 40.66, 31.91, new Color(153,204,255));
		window2 = new Rectangle(x + 51, y + 3.57, 17, 17, new Color(153,204,255));
		window3 = new Rectangle(x + 29, y + 3, 17, 17, new Color(153,204,255));
		window4 = new Rectangle(x + 6, y + 3, 17, 17, new Color(153,204,255));
		bumper = new Rectangle(x + 134, y + 49, 18, 12, Color.GRAY);
		exhaust = new Rectangle(x - 3, y + 45, 6, 12, Color.GRAY);
		top = new Rectangle(x + 4.178, y - 10.68, 112, 8, Color.BLACK);

		wheelf = new Circle(x + 89, y + 47, 40, Color.BLACK);
		wheelb = new Circle(x + 17, y + 47, 40, Color.BLACK);
		mags1f = new Circle(x + 94, y + 51, 30, Color.GRAY);
		mags2f = new Circle(x + 99, y + 56, 21, Color.LIGHT_GRAY);
		mags1b = new Circle(x + 22, y + 51, 30, Color.GRAY);
		mags2b = new Circle(x + 26, y + 56, 21, Color.LIGHT_GRAY);

		outlight = new Circle(x + 127, y + 31, 16, Color.GRAY);
		light = new Circle(x + 129, y + 33, 13, Color.WHITE);

		bilog1 = new Circle(x+(302-271),y+(254-193),10,Color.BLACK);
		bilog2 = new Circle(x+(302-271+72),y+(254-193),10, Color.BLACK);

		design1 = new Line(x + (302 - 271), y + (254 - 193), x + (305 - 271), y + (252 - 193), Color.BLACK);
		design2 = new Line(x + (300 - 271), y + (260 - 193), x + (302 - 271), y + (263 - 193), Color.BLACK);
		design3 = new Line(x + (310 - 271), y + (266 - 193), x + (313 - 271), y + (263 - 193), Color.BLACK);
		design4 = new Line(x + (313 - 271), y + (256 - 193), x + (310 - 271), y + (253 - 193), Color.BLACK);
		design5 = new Line(x + (302 - 271 + 72), y + (254 - 193), x + (305 - 271 + 72), y + (252 - 193), Color.BLACK);
		design6 = new Line(x + (300 - 271 + 72), y + (260 - 193), x + (302 - 271 + 72), y + (263 - 193), Color.BLACK);
		design7 = new Line(x + (310 - 271 + 72), y + (266 - 193), x + (313 - 271 + 72), y + (263 - 193), Color.BLACK);
		design8 = new Line(x + (313 - 271 + 72), y + (256 - 193), x + (310 - 271 + 72), y + (253 - 193), Color.BLACK);

		rotation = 0;
	}

	//Draws the parts of the bus
	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		body1.draw(g2d);
		body2.draw(g2d);
		body3.draw(g2d);
		nose.draw(g2d);
		window1.draw(g2d);
		window2.draw(g2d);
		window3.draw(g2d);
		window4.draw(g2d);
		bumper.draw(g2d);
		exhaust.draw(g2d);
		top.draw(g2d);
		wheelf.draw(g2d);
		wheelb.draw(g2d);
		mags1f.draw(g2d);
		mags1b.draw(g2d);
		mags2f.draw(g2d);
		mags2b.draw(g2d);
		outlight.draw(g2d);
		light.draw(g2d);
		bilog1.draw(g2d);
		bilog2.draw(g2d);

		//Pivots the front wheel on its center when called to rotate
		g2d.rotate(Math.toRadians(rotation),x+36,y+66);
		design1.draw(g2d);
		design2.draw(g2d);
		design3.draw(g2d);
		design4.draw(g2d);
		g2d.setTransform(reset);

		//Pivots the back wheel on its center when called to rotate
		g2d.rotate(Math.toRadians(rotation),x+108,y+66);
		design5.draw(g2d);
		design6.draw(g2d);
		design7.draw(g2d);
		design8.draw(g2d);
		g2d.setTransform(reset);
	}

	//Adds to the angle of rotation of the wheels when it is called to rotate
	public void rotate(){
		rotation +=40;
	}
}

