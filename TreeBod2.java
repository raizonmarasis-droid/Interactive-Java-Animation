import java.awt.*;
import java.awt.geom.*;

public class TreeBod2 {

    private double x, y;
    private Color color;

    public TreeBod2(double x, double y, Color c) {
        this.x = x;
        this.y = y;
        color = c;
    }

    public void draw(Graphics2D g2d){
		AffineTransform reset = g2d.getTransform();
        Path2D.Double p = new Path2D.Double();
		
	}
}