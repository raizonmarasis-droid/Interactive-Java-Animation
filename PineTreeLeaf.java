/**
    The PineTreeLeaf class draws the triangles found in the tree class, Tree2.
    This class supports the PineTreeLeaf constructor and its following methods: 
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

public class PineTreeLeaf{

    private double x, y;
    private Color color;

    public PineTreeLeaf(double x, double y, Color c) {
        this.x = x;
        this.y = y;
        color = c;
    }

    public void draw(Graphics2D g2d){
        AffineTransform reset = g2d.getTransform();
        Path2D.Double p = new Path2D.Double();
        p.moveTo(x,y); //x = 892, y = 788
        p.lineTo(x, y+(751-788));
        p.lineTo(x+(914-892), y+(760-788));
        p.lineTo(x+(914-892), y+(752-788));
        p.lineTo(x+(934-892), y+(761-788));
        p.lineTo(x+(933-892), y+(752-788));
        p.lineTo(x+(977-892), y+(772-788));
        p.lineTo(x+(932-892), y+(790-788));
        p.lineTo(x+(934-892), y+(781-788));
        p.lineTo(x+(913-892), y+(789-788));
        p.lineTo(x+(914-892), y+(779-788));
        p.lineTo(x,y);
        g2d.setColor(color);
        g2d.fill(p);
        
    }
}