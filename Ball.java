package Pong;

/**
 * This type was created in VisualAge.
 */
public class Ball implements java.lang.Runnable {
	public static int xPos = 0;
	public static int yPos = 0;
	public static int xDiff = 5;
	public static int yDiff = 5;
	private int maxWidth;
	private int maxHeight;
/**
 * Ball constructor comment.
 */
public Ball(int X, int Y, int maxW, int maxH)
{
	xPos = X;
	yPos = Y;
	maxWidth = maxW;
	maxHeight = maxH;
}
/**
 * Starts the application.
 * @param args an array of command-line arguments
 */
public static void main(java.lang.String[] args) {
	// Insert code to start the application here.
}
/**
 * run method comment.
 */
public void run() 
{
	while (true) 
	{
		if (xPos >= maxWidth)
			xDiff = -1;
		if (xPos <= 10)
			xDiff = 1;

		if (yPos >= maxHeight)
			yDiff = -1;
		if (yPos <= 10)
			yDiff = 1;

			
		xPos += xDiff;	
		yPos += yDiff;
		
		try { Thread.sleep(35); }
			catch (InterruptedException e) { }
	}
}
}