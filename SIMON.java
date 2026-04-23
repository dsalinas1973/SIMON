package SIMON;

import java.applet.*;
import java.io.*;
import java.net.*;

/**
 * This type was created in VisualAge.
 */
public class SIMON extends Applet implements java.lang.Runnable 
{
	private static PerformanceElement Curly;
	private static LearningElement Larry;
	private static Critic Moe;
	private Thread thread,pe,le,c;

	static Socket t;
	static DataInputStream in;
	static DataOutputStream out;
	public int PaddleYPos;
/**
 * SIMON constructor comment.
 */
public SIMON() {
	super();
}
/**
 * This method was created in VisualAge.
 */
public int[] eyes() 
{
	int xPos, yPos;
	int[] pos = new int[2];

	try
	{
		  // L means LOOK.
		out.writeChar('L');
		
		try { Thread.sleep(10); }
			catch (InterruptedException e) { }
			
		  //now read the xPos and yPos of the ball respectively;
		//ball[0] = in.readInt();
		//ball[1] = in.readInt();
		xPos = in.readInt();
		yPos = in.readInt();

		//System.out.println("Read xPos = " + xPos + " from Game");
		//System.out.println("Read yPos = " + yPos + " from Game");
		
		pos[0] = xPos;		
		pos[1] = yPos;
	}
	catch(Exception e) {System.out.println(e);}

	
	
	return pos;	
}
/**
 * This method was created in VisualAge.
 * @param input java.io.DataInputStream
 * @param output java.io.DataOutputStream
 */
public void getPaddlePosition(DataInputStream input, DataOutputStream output) 
{
	try
	{
		  // poll Game server that we need all positions.
		output.writeChar('A');

		  // now read the paddles Y position - since it's X position is fixed.
		PaddleYPos = input.readInt();
	}
	catch (IOException e) {System.out.println(e);}
	
}
/**
 * This method was created in VisualAge.
 * @param direction char
 */
public void hands(char direction) 
{
	try
	{
		out.writeChar('P');
		out.writeChar(direction);
	}
	catch (IOException e) {System.out.println(e);}
}
/**
 * This method was created in VisualAge.
 */
public void init() 
{
	try
	{
		t = new Socket(InetAddress.getLocalHost(),1999);
		in = new DataInputStream(t.getInputStream());
		out = new DataOutputStream(t.getOutputStream());
	}
	catch(Exception e){System.out.println(e);}

	  // now we need to determine the initial position of .... everything!
	//getPaddlePosition(in,out);
	
	super.init();
}
/**
 * Starts the application.
 * @param args an array of command-line arguments
 */
public static void main(java.lang.String[] args) 
{
	// Insert code to start the application here.
	
	SIMON applet = new SIMON();

	/*Pete = new PerformanceElement();
	Larry = new LearningElement();
	Moe = new Critic();*/
	
	applet.init();
	applet.start();
}
/**
 * run method comment.
 */
public void run()
{
	int[] ball_pos = new int[2];
	char action = '0';  //desired action for the paddle - U or D.
	
	while (true)
	{
		ball_pos = eyes();
		action = think(ball_pos);
		if (action == 'U')
			hands('U');
		else if (action == 'D')
			hands('D');
		// or I could just write "hands(think(eyes()));"
		
		try { Thread.sleep(10); }
			catch (InterruptedException e){System.out.println(e);}

	}
}
/**
 * This method was created in VisualAge.
 */
public void start() 
{
	if (thread == null)
	{
		thread = new Thread(this);
		thread.start();
	}
	
	/*if (pe == null)
	{
		pe = new Thread(this);
		pe.start();
	}

	if (le == null)
	{
		le = new Thread(this);
		le.start();
	}

	if (c == null)
	{
		c = new Thread(this);
		c.start();
	}*/
}
/**
 * This method was created in VisualAge.
 * @return char
 * @param ball int[]
 */
public char think(int[] ball) 
{
	if (ball[1] > PaddleYPos)
	{
		PaddleYPos += 5;
		return 'D';
	}
	else if (ball[1] < PaddleYPos)
	{
		PaddleYPos -= 5;
		return 'U';
	}
	else
		return 'N';
}
}