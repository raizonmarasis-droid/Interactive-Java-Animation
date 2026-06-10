/**
    The School class draws and creates the school used in SceneCanvas.
    This class supports the School constructor and its following methods: 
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

public class School implements DrawingObject{

    private Rectangle sign1;
    private Rectangle sign2;
    private Rectangle sign3;
    private Rectangle sign4;
    private Rectangle body1;
    private Rectangle body2;
    private Rectangle body3;
    private Rectangle body4;
    private Rectangle window1;
    private Rectangle window2;

    private double x;
    private double y;
    private double rotation;

    public School (double x, double y) {
        this.x = x;
        this.y = y;

        //x = 206, y = 198

        body1 = new Rectangle(x, y, 348, 147, new Color(103, 103, 103));
        body2 = new Rectangle(x, y + 5, 348, 148, new Color(32, 37, 136));
        body3 = new Rectangle(x + 142, y, 65, 78, new Color(103, 103, 103));
        body4 = new Rectangle(x + 144.8, y, 60, 75, Color.BLACK);

        window1 = new Rectangle(x + 54, y + 77, 63, 48, new Color(176, 231, 255));
        window2 = new Rectangle(x + 233, y + 77, 63, 48, new Color(176, 231, 255));

        sign1 = new Rectangle(x + 158, y + 124, 34, 69, new Color(103, 103, 103));
        sign2 = new Rectangle(x + 80, y + 171, 32, 112, new Color(246, 205, 41));
        sign3 = new Rectangle(x + 237, y + 171, 32, 112, new Color(246, 205, 41));
        sign4 = new Rectangle(x + 112, y + 171, 125, 112, new Color(217, 217, 217));
       
        rotation = 0;
    }

    public void draw(Graphics2D g2d){
        AffineTransform reset = g2d.getTransform();
        g2d.rotate(Math.toRadians(rotation),380,765);

        sign1.draw(g2d);

        body1.draw(g2d);
        body2.draw(g2d);
        body3.draw(g2d);
        body4.draw(g2d);

        window1.draw(g2d);
        window2.draw(g2d);

        sign2.draw(g2d);
        sign3.draw(g2d);
        sign4.draw(g2d);

        g2d.setTransform(reset);
    }

    public void rotate(){
        rotation-=1.5;
    }
}
