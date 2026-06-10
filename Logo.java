/**
    The Logo class draws and creates the Logo used in SceneCanvas. 
    The Logo created is a representation of the school of the Ateneo.
    It calls its specific drawing classes LogoPath1, and LogoPath2.
    This class supports the Logo constructor and its following methods: 
    draw, contains, and rotate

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

public class Logo{

    private LogoPath1 lp1;
    private LogoPath2 lp2;

    private Circle circle1;
    private Circle circle2;
    private Circle circle3;
    private Circle circle4;
    private Circle circle5;
    private Circle circle6;
    private Circle circle7;
    private Circle circle8;
    private Circle circle9;
    private Circle circle10;
    private Circle circle11; 

    private Rectangle rect1;
    private Rectangle rect2;
    private Rectangle rect3;
    private Rectangle rect4;
    private Rectangle rect5;
    private Rectangle rect6;
    private Rectangle rect7;
    private Rectangle rect8;
    private Rectangle rect9;
    private Rectangle rect10;
    private Rectangle rect11;
    private Rectangle rect12;
    private Rectangle rect13;
    private Rectangle rect14;
    private Rectangle rect15;
    private Rectangle rect16;
    private Rectangle rect17;
    private Rectangle rect18;
    private Rectangle rect19;
    private Rectangle rect20;
    private Rectangle rect21;
    private Rectangle rect22;
    private Rectangle rect23;
    private Rectangle rect24;
    


    private Line line1;
    private Line line2;
    private Line line3;
    private Line line4;
    private Line line5;
    private Line line6;
    private Line line7;
    private Line line8;
    private Line line9;
    private Line line10;
    private Line line11;
    private Line line12;
    private Line line13;
    private Line line14;
    private Line line15;
    private Line line16;
    private Line line17;
    private Line line18;
    private Line line19;
    private Line line20;
    private Line line21;
    private Line line22;
    private Line line23;
    private Line line24;
    private Line line25;
    private Line line26;
    private Line line27;
    private Line line28;
    private Line line29;
    private Line line30;
    private Line line31;

    private double x;
    private double y;
    private double rotation;

    public Logo(double x, double y) {
        this.x = x;
        this.y = y;

        // x = 37, y = 57

        circle1 = new Circle(x, y, 110, new Color(255, 230, 128));
        circle2 = new Circle(x + 3, y + 2, 104, Color.WHITE);
        circle3 = new Circle(x + 12, y + 12, 86, new Color(255, 230, 128));
        circle4 = new Circle(x + 15, y + 14, 80, new Color(17, 19, 154));
        circle5 = new Circle(x + 57.35, y + 29.8, 11, new Color(255, 230, 128));
        circle6 = new Circle(x + 41.95, y +  29.8, 11, new Color(255, 230, 128));

        rect1 = new Rectangle(x + 55, y + 29.8, 8, 8, new Color(255, 230, 128));
        rect2 = new Rectangle(x + 47, y + 29.8, 9, 8, new Color(255, 230, 128));
        rect3 = new Rectangle(x + 55.15, y + 36.8, 13, 26, new Color(255, 230, 128));
        rect4 = new Rectangle(x + 42.15, y + 36.8, 13, 26, new Color(255, 230, 128));
        rect5 = new Rectangle(x + 43.15, y + 36.8, 12, 25, new Color(224, 224, 224));
        rect6 = new Rectangle(x + 55.15, y + 36.8, 12, 25, new Color(255, 31, 31));
        rect7 = new Rectangle(x + 49.15, y + 30.8, 6, 9, new Color(224, 224, 224));
        rect8 = new Rectangle(x + 55.15, y + 30.8, 6, 9, new Color(255, 31, 31));

        circle7 = new Circle(x + 43, y + 30.8, 11, new Color(224, 224, 224));
        circle8 = new Circle(x + 56.2, y + 30.8, 11, new Color(255, 31, 31));
        circle9 = new Circle(x + 46.15, y + 67.8, 17, new Color(255, 230, 128));
        circle10 = new Circle(x + 46.65, y + 68.3, 16, new Color(224, 224, 224));

        line1 = new Line(x + 97.1, y + 51.85, x + 102.3, y + 56.95, new Color(255, 230, 128));
        line2 = new Line(x + 101.55, y + 56.95, x + 107.6, y + 51, new Color(255, 230, 128));
        line3 = new Line(x + 13.85, y + 51.35, x + 7.95, y + 57.3, new Color(255, 230, 128));
        line4 = new Line(x + 7.3, y + 56.95, x + 2.15, y + 51.05, new Color(255, 230, 128));
        lp1 = new LogoPath1(x + 7, y + 68, new Color(255, 230, 128));
        lp2 = new LogoPath2(x + 7.5, y + 45.5, new Color(255, 230, 128));

        line5 = new Line(x + 92.6, y + 59.4, x + 63.75, y + 72.9, new Color(255, 230, 128));
        line6 = new Line(x + 89.25, y + 68.65,x + 64.7, y + 75.4, new Color(255, 230, 128));
        line7 = new Line(x + 87.55, y + 73.75, x + 64.70, y + 77.95, new Color(255, 230, 128));
        line8 = new Line(x + 85,  y + 77.95, x + 63.9, y + 79 , new Color(255, 230, 128));
        line9 = new Line(x + 63.10, y + 80.3, x + 81.1, y + 82.3, new Color(255, 230, 128));
        line10 = new Line(x + 62.65, y + 81.9, x + 76.5, y + 85.6, new Color(255, 230, 128));
        line11 = new Line(x + 61,  y + 82.75,  x + 72.25, y + 88.15, new Color(255, 230, 128));
        line12 = new Line(x + 59.4, y + 83.65, x + 67.15, y + 89.85, new Color(255, 230, 128));
        line13 = new Line(x + 58.2, y + 84.3, x + 63.7, y + 91.7, new Color(255, 230, 128));
        line14 = new Line(x + 56.5, y + 84.7, x + 59.15, y + 92.65, new Color(255, 230, 128));
        line15 = new Line(x + 55.15, y + 84.8, x + 55.15, y + 92.8, new Color(255, 230, 128));
        line16 = new Line(x + 53.9, y + 84.7, x + 51.35, y + 92.65, new Color(255, 230, 128));
        line17 = new Line(x + 52.4, y + 84.25, x + 46.9, y + 91.65, new Color(255, 230, 128));
        line18 = new Line(x + 51.10, y + 83.65, x + 43.35, y + 89.85, new Color(255, 230, 128));
        line19 = new Line(x + 49.5, y + 83.75, x + 38.25, y + 88.1, new Color(255, 230, 128));
        line20 = new Line(x + 47.85, y + 83.85, x + 34.05, y + 85.55, new Color(255, 230, 128));
        line21 = new Line(x + 46.1, y + 82.3, x + 29.1, y + 82.25, new Color(255, 230, 128));
        line22 = new Line(x + 45.4, y + 80.5, x + 24.3, y + 77.95, new Color(255, 230, 128));
        line23 = new Line(x + 45.4, y + 77.95, x + 22.6, y + 73.7, new Color(255, 230, 128));
        line24 = new Line(x + 45.45, y + 75.4, x + 20.9, y + 68.6, new Color(255, 230, 128));
        line25 = new Line(x + 45.55, y + 72.9, x + 16.7, y + 59.35, new Color(255, 230, 128));

        rect9 = new Rectangle(x + 57.85, y + 74, 1, 5, new Color(153, 122, 0));
        rect10 = new Rectangle(x + 55.85, y + 74, 1, 5, new Color(153, 122, 0));
        rect11 = new Rectangle(x + 53.85, y + 76, 2, 1, new Color(153, 122, 0));
        rect12 = new Rectangle(x + 53.85, y + 74, 1, 5, new Color(153, 122, 0));
        rect13 = new Rectangle(x + 49.85, y + 78, 3, 1, new Color(153, 122, 0));
        rect14 = new Rectangle(x + 51.85, y + 76, 1, 2, new Color(153, 122, 0));
        rect15 = new Rectangle(x + 49.85, y + 76, 2, 1, new Color(153, 122, 0));
        rect16 = new Rectangle(x + 49.85, y + 74, 1, 2, new Color(153, 122, 0));
        rect17 = new Rectangle(x + 50.85, y + 74, 2, 1, new Color(153, 122, 0));

        rect18 = new Rectangle(x + 47.15, y + 45.8, 3, 2, new Color(246, 205, 41));
        rect19 = new Rectangle(x + 48.15, y + 45.8, 1, 2, new Color(224, 224, 224));
        rect20 = new Rectangle(x + 48.15, y + 45, 1, 15, new Color(246, 205, 41));
        rect21 = new Rectangle(x + 45.15, y + 35.8, 2, 10, new Color(246, 205, 41));
        rect22 = new Rectangle(x + 50.15, y + 35.8, 2, 10, new Color(246, 205, 41));
        rect23 = new Rectangle(x + 48.15, y + 43.8, 1, 2, new Color(246, 205, 41));
        rect24 = new Rectangle(x + 47.15, y + 40.8, 3, 1, new Color(246, 205, 41));
        circle11 = new Circle(x + 48.15, y + 39.8, 1, new Color(246, 205, 41));

        line26 = new Line(x + 55.85, y + 57.6, x + 59.5, y + 60.45, new Color(246, 205, 41));
        line27 = new Line(x + 55.8, y + 52.45, x + 65.85, y + 59.9, new Color(246, 205, 41));
        line28 = new Line(x + 55.8, y + 46.5, x + 65.85, y + 53.95, new Color(246, 205, 41));
        line29 = new Line(x + 55.8, y + 40.6, x + 65.8, y + 48, new Color(246, 205, 41));
        line30 = new Line(x + 55.8, y + 34.65, x + 65.8, y + 42.1, new Color(246, 205, 41));
        line31 = new Line(x + 60.35, y + 32, x + 65.8, y + 36.15, new Color(246, 205, 41));

        rotation = 0;
        
    }

    public void draw(Graphics2D g2d){
        AffineTransform reset = g2d.getTransform();
        g2d.rotate(Math.toRadians(rotation),380,765);

        circle1.draw(g2d);
        circle2.draw(g2d);
        circle3.draw(g2d);
        circle4.draw(g2d);
        circle5.draw(g2d);
        circle6.draw(g2d);

        rect1.draw(g2d);
        rect2.draw(g2d);
        rect3.draw(g2d);
        rect4.draw(g2d);
        rect5.draw(g2d);
        rect6.draw(g2d);
        rect7.draw(g2d);
        rect8.draw(g2d);
    
        circle7.draw(g2d);
        circle8.draw(g2d);
        circle9.draw(g2d);
        circle10.draw(g2d);

        g2d.setStroke(new BasicStroke(2));
        line1.draw(g2d);
        line2.draw(g2d);
        line3.draw(g2d);
        line4.draw(g2d);
        lp1.draw(g2d);
        lp2.draw(g2d);

        g2d.setStroke(new BasicStroke(1));
        line5.draw(g2d);
        line6.draw(g2d);
        line7.draw(g2d);
        line8.draw(g2d);
        line9.draw(g2d);
        line10.draw(g2d);
        line11.draw(g2d);
        line12.draw(g2d);
        line13.draw(g2d);
        line14.draw(g2d);
        line15.draw(g2d);
        line16.draw(g2d);
        line17.draw(g2d);
        line18.draw(g2d);
        line19.draw(g2d);
        line20.draw(g2d);
        line21.draw(g2d);
        line22.draw(g2d);
        line23.draw(g2d);
        line24.draw(g2d);
        line25.draw(g2d);

        rect9.draw(g2d);
        rect10.draw(g2d);
        rect11.draw(g2d);
        rect12.draw(g2d);
        rect13.draw(g2d);
        rect14.draw(g2d);
        rect15.draw(g2d);
        rect16.draw(g2d);
        rect17.draw(g2d);

        rect18.draw(g2d);
        rect19.draw(g2d);
        rect20.draw(g2d);
        rect21.draw(g2d);
        rect22.draw(g2d);
        rect23.draw(g2d);
        rect24.draw(g2d);
        circle11.draw(g2d);

        g2d.setStroke(new BasicStroke(2));
        line26.draw(g2d);
        line27.draw(g2d);
        line28.draw(g2d);
        line29.draw(g2d);
        line30.draw(g2d);
        line31.draw(g2d);

        g2d.setTransform(reset);
    }

    public void rotate(){
        rotation-=1.5;
    }

    public boolean contains(double px, double py) {
        double width = 110;
        double height = 110;

        return px >= this.x && px <= (this.x + width) && py >= this.y && py <= (this.y + height);
    }
}