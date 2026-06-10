/**
    The SceneCanvas class allows DrawingObjects to be drawn and animated. This class also extends JComponent.
    This class supports the SceneCanvas constructor and its following methods: 
	paintComponent, getLogo, startRotation and stopRotation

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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.ArrayList;

public class SceneCanvas extends JComponent {
    private ArrayList<DrawingObject> mainElements; // Stores objects that implement DrawingObject
    private ArrayList<Object> otherElements; // Stores objects that don't implement DrawingObject
    private Timer timer;
    private Bus bus;
    private Earth earth;
    private Logo logo;
    private Sky sky;
    private Cloud cloud1, cloud2, cloud3;

    public SceneCanvas() {
        mainElements = new ArrayList<>();
        otherElements = new ArrayList<>();

        // Add DrawingObject elements
        mainElements.add(new Sun());
        mainElements.add(new Moon());
        mainElements.add(new Star());
        mainElements.add(new Building());
        mainElements.add(new School(205, 1230));
        mainElements.add(new Tree(512, 241));
        mainElements.add(new Tree(280, 244));
        mainElements.add(new Tree2(869, 765, 892, 788));
        mainElements.add(new Tree2(866, 802, 890, 825));
        mainElements.add(new Tree2(863, 839, 888, 862));

        // Add non-DrawingObject elements separately
        earth = new Earth(0, 0);
        sky = new Sky(-2000, -2000);
        bus = new Bus(300, 193);
        logo = new Logo(325, 1402.5);
        cloud1 = new Cloud(103, 30);
        cloud2 = new Cloud(100, 1406);
        cloud3 = new Cloud(600, 1466);

        otherElements.add(earth);
        otherElements.add(sky);
        otherElements.add(bus);
        otherElements.add(cloud1);
        otherElements.add(cloud2);
        otherElements.add(cloud3);

        // Timer for animation
        timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for (DrawingObject element : mainElements) {
                    element.rotate();

                }
                sky.rotate();
                bus.rotate();
                logo.rotate();
                cloud1.rotate();
                cloud2.rotate();
                cloud3.rotate();

                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw non-DrawingObject elements first (background elements)
        sky.draw(g2d);
        

        // Draw DrawingObject elements
        for (DrawingObject element : mainElements) {
            element.draw(g2d);
        }

        // Draw remaining non-DrawingObject elements
        earth.draw(g2d);
        bus.draw(g2d);
        logo.draw(g2d);
        cloud1.draw(g2d);
        cloud2.draw(g2d);
        cloud3.draw(g2d);
    }

    public Logo getLogo(){
		return logo;
	}

    public void startRotation() {
        timer.start();
    }

    public void stopRotation() {
        timer.stop();
    }
}
