/**
    The Star class draws and creates the stars used in SceneCanvas.
    This class supports the Star constructor and its following methods: 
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

public class Star implements DrawingObject{

    private Circle star1;
    private Circle star2;
    private Circle star3;
    private Circle star4;
    private Circle star5;
    private Circle star6;
    private Circle star7;
    private Circle star8;
    private Circle star9;
    private Circle star10;
    private Circle star11;
    private Circle star12;
    private Circle star13;
    private Circle star14;
    private Circle star15;
    private Circle star16;
    private Circle star17;
    private Circle star18;
    private Circle star19;
    private Circle star20;
    private Circle star21;
    private Circle star22;
    private Circle star23;
    private Circle star24;
    private Circle star25;
    private Circle star26;
    private Circle star27;
    private Circle star28;
    private Circle star29;
    private Circle star30;
    private Circle star31;
    private Circle star32;
    private Circle star33;
    private Circle star34;
    private Circle star35;
    private Circle star36;
    

    private double rotation;

    public Star() {
        star1 = new Circle(57,76,2, Color.YELLOW);
        star2 = new Circle(60,31,2, Color.YELLOW);
        star3 = new Circle(161,70,2, Color.YELLOW);
        star4 = new Circle(186,11,2, Color.YELLOW);
        star5 = new Circle(267,46,2, Color.YELLOW);
        star6 = new Circle(371,34,2, Color.YELLOW);
        star7 = new Circle(381,75,2, Color.YELLOW);
        star8 = new Circle(441,14,2, Color.YELLOW);
        star9 = new Circle(476,53,2, Color.YELLOW);
        star10 = new Circle(526,20,2, Color.YELLOW);
        star11 = new Circle(561,64,2, Color.YELLOW);
        star12 = new Circle(618,26,2, Color.YELLOW);
        star13 = new Circle(654,81,2, Color.YELLOW);
        star14 = new Circle(723,81,2, Color.YELLOW);
        star15 = new Circle(737,32,2, Color.YELLOW);
        star16 = new Circle(-220,416,2, Color.YELLOW);
        star17 = new Circle(-291,337,2, Color.YELLOW);
        star18 = new Circle(-136,290,2, Color.YELLOW);
        star19 = new Circle(-182,121,2, Color.YELLOW);
        star20 = new Circle(-136,162,2, Color.YELLOW);
        star21 = new Circle(-98,215,2, Color.YELLOW);
        star22 = new Circle(-101,46,2, Color.YELLOW);
        star23 = new Circle(-61,118,2, Color.YELLOW);
        star24 = new Circle(8,177,2, Color.YELLOW);
        star25 = new Circle(79,144,2, Color.YELLOW);
        star26 = new Circle(57,76,2, Color.YELLOW);
        star27 = new Circle(60,31,2, Color.YELLOW);
        star28 = new Circle(685,173,2, Color.YELLOW);
        star29 = new Circle(743,208,2, Color.YELLOW);
        star30 = new Circle(832,215,2, Color.YELLOW);
        star31 = new Circle(875,156,2, Color.YELLOW);
        star32 = new Circle(829,25,2, Color.YELLOW);
        star33 = new Circle(881,49,2, Color.YELLOW);
        star34 = new Circle(934,99,2, Color.YELLOW);
        star35 = new Circle(928,168,2, Color.YELLOW);
        star36 = new Circle(939,231,2, Color.YELLOW);






    }

    public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
        g2d.rotate(Math.toRadians(rotation),380,765);
        star1.draw(g2d);
        star2.draw(g2d);
        star3.draw(g2d);
        star4.draw(g2d);
        star5.draw(g2d);
        star6.draw(g2d);
        star7.draw(g2d);
        star8.draw(g2d);
        star9.draw(g2d);
        star10.draw(g2d);
        star11.draw(g2d);
        star12.draw(g2d);
        star13.draw(g2d);
        star14.draw(g2d);
        star15.draw(g2d);
        star16.draw(g2d);
        star17.draw(g2d);
        star18.draw(g2d);
        star19.draw(g2d);
        star20.draw(g2d);
        star21.draw(g2d);
        star22.draw(g2d);
        star23.draw(g2d);
        star24.draw(g2d);
        star25.draw(g2d);
        star26.draw(g2d);
        star27.draw(g2d);
        star28.draw(g2d);
        star29.draw(g2d);
        star30.draw(g2d);
        star31.draw(g2d);
        star32.draw(g2d);
        star33.draw(g2d);
        star34.draw(g2d);
        star35.draw(g2d);
        star36.draw(g2d);
        g2d.setTransform(reset);
	}

    public void rotate(){
		rotation-=1.5;
	}
}
