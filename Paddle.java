package Pong;

/**
 * This type was created in VisualAge.
 */
public class Paddle 
{
	public int xPos = 0;
	public int yPos = 0;
	public int width = 10;
	public int height = 20;
	public int key_up;
	public int key_down;
/**
 * This method was created in VisualAge.
 */
public Paddle(int x, int y, int w, int h) 
{
	
	xPos = x;
	yPos = y;
	width = w;
	height = h;
}
/**
 * Starts the application.
 * @param args an array of command-line arguments
 */
public void main(java.lang.String[] args) 
{
	// Insert code to start the application here.
	
}
/**
 * This method was created in VisualAge.
 * @param m int
 */
public void move(int m) 
{

	if (m != 0)
		if ((yPos+m < 255) && (yPos+m > 5))
			yPos += m;
}
/**
 * This method was created in VisualAge.
 */
public void run() 
{
	while (true) {

		
		
		try { Thread.sleep(18); }
		catch (InterruptedException e) { }
		
	}
}
}