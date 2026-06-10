/**
    The SceneFrame class manages the main application window and one's user interactions 
    for an animation program. It initializes the GUI, handles mouse events, 
    and controls background music and sound effects.
    This class supports the SceneFrame constructor and its following methods: 
	setUpGUI, addMouseListener, addMouseMotionListener, loadMusic, playMusic, stopMusic.
    and playBell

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
import java.awt.event.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.*;
import javax.swing.*;

public class SceneFrame {
    private JFrame frame;
    private SceneCanvas sc;
    private boolean isRunning = false;
    private Map<String, Clip> clips = new HashMap<>();

    public SceneFrame() {
        frame = new JFrame();
        sc = new SceneCanvas();
        loadMusic("wheels.wav");
        loadMusic("ateneo.wav"); 
    }

    public void setUpGUI() {
        Container contentPane = frame.getContentPane();
        sc.setPreferredSize(new Dimension(800, 600));
        contentPane.add(sc, BorderLayout.CENTER);
        frame.setTitle("Midterm Project - Asis - Cortes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public void addMouseListener() {
        sc.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!isRunning) {
                    isRunning = true;
                    sc.startRotation();
                    playMusic("wheels.wav"); // Start music when animation starts
                } else {
                    isRunning = false;
                    sc.stopRotation();
                    stopMusic("wheels.wav"); // Stop music when animation stops
                }
            }
        });
    }

    public void addMouseMotionListener() {
         sc.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                double mouseX = e.getX();
                double mouseY = e.getY();
            
                if (sc.getLogo() != null && sc.getLogo().contains(mouseX, mouseY)) {
                    playBell("ateneo.wav");
                }
            }
        });
    }

    private void loadMusic(String filename) {
        try {
            File file = new File(filename);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
    
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clips.put(filename, clip);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void playMusic(String filename) {
        Clip clip = clips.get(filename);

        if (clip != null && !clip.isRunning()) {
            clip.setFramePosition(0); 
            clip.start();
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    private void stopMusic(String filename) {
        Clip clip = clips.get(filename);

        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }

    private void playBell(String filename) {
        Clip clip = clips.get(filename);

        if (clip != null && !clip.isRunning()) {
            clip.setFramePosition(0); 
            clip.start();
        }
    }
}