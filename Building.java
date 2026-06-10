/**
    The Building class draws and creates the buildings used in SceneCanvas.
	It calls its specific drawing classes BuildingWalls1, BuildingWalls2, 
	BuildingWindows1, and BuildingWindows2.
	This class supports the Building constructor and its following methods: 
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


public class Building implements DrawingObject{
	private BuildingWalls1 walls1;
	private BuildingWindows1 window1;
	private BuildingWindows1 window2;
	private BuildingWindows1 window3;
	private BuildingWindows1 window4;
	private BuildingWindows1 window5;
	private BuildingWindows1 window6;

	private BuildingWalls2 walls2;
	private BuildingWindows2 w1;
	private BuildingWindows2 w2;
	private BuildingWindows2 w3;
	private BuildingWindows2 w4;
	private BuildingWindows2 w5;
	private BuildingWindows2 w6;
	private BuildingWindows2 w7;
	private BuildingWindows2 w8;
	private BuildingWindows2 w9;

	private double rotation;

	public Building(){
		walls1 = new BuildingWalls1();
		window1 = new BuildingWindows1(79.08,369.76, new Color(153,204,255));
		window2 = new BuildingWindows1(48.07,330.29, new Color(153,204,255));
		window3 = new BuildingWindows1(12.06,282.74, new Color(153,204,255));
		window4 = new BuildingWindows1(-23.5,310.62, new Color(153,204,255));
		window5 = new BuildingWindows1(13.09,359.04, new Color(153,204,255));
		window6 = new BuildingWindows1(42.18,397.4, new Color(153,204,255));

		walls2 = new BuildingWalls2();
		w1 = new BuildingWindows2(-22.12,448.3, new Color(153,204,255));
		w2 = new BuildingWindows2(-54.31,427.51, new Color(153,204,255));
		w3 = new BuildingWindows2(-83.27,406.65, new Color(153,204,255));
		w4 = new BuildingWindows2(-101.31,435.51, new Color(153,204,255));
		w5 = new BuildingWindows2(-72.31,456.51, new Color(153,204,255));
		w6 = new BuildingWindows2(-40.31,474.51, new Color(153,204,255));
		w7 = new BuildingWindows2(-58.31,502.51, new Color(153,204,255));
		w8 = new BuildingWindows2(-91.31,484.51, new Color(153,204,255));
		w9 = new BuildingWindows2(-119.31,466.51, new Color(153,204,255));

	}

	public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
		g2d.rotate(Math.toRadians(rotation),380,765);
		walls1.draw(g2d);
		window1.draw(g2d);
		window2.draw(g2d);
		window3.draw(g2d);
		window4.draw(g2d);
		window5.draw(g2d);
		window6.draw(g2d);

		walls2.draw(g2d);
		w1.draw(g2d);
		w2.draw(g2d);
		w3.draw(g2d);
		w4.draw(g2d);
		w5.draw(g2d);
		w6.draw(g2d);
		w7.draw(g2d);
		w8.draw(g2d);
		w9.draw(g2d);
		g2d.setTransform(reset);
	}

	public void rotate(){
		rotation -= 1.5;
	}
}