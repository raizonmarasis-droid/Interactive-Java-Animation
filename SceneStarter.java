/**
    The SceneStarter class is what calls the SceneFrame class to the main 
	method, allowing the code to run after compiling.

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

public class SceneStarter{
	public static void main(String[]args){
		SceneFrame sf = new SceneFrame();
		sf.setUpGUI();
		sf.addMouseListener();
		sf.addMouseMotionListener();
	}
}