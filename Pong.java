package Pong;

import java.applet.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;
import java.net.*;
import java.io.*;
/**
 * This type was created in VisualAge.
 */
public class Pong extends Applet implements java.awt.event.WindowListener, java.lang.Runnable, java.awt.event.KeyListener 
{

	Graphics g = getGraphics();
	
	Thread thread,p1,p2,ball_thread,comm_thread;
	static Ball ball;
	static Paddle Player1;
	static Paddle Player2;
	static Communicate Comm ;
	
	public static int P1up,P1down,P2up,P2down;
	private Image offScreenImage;

	private static Socket socket;
	static DataOutputStream out;
	static DataInputStream in;
	
/**
 * This method was created in VisualAge.
 *
 * @param direction - indicates which direction the ball is going to go.
 *				   TRUE = right to left.
 *				   FALSE = left to right.
 ***************************************************************************************
 *	Place the ball in front of the winner's paddle.  The Y coord of the ball will remain 
 *  the same.
 */
public void bounce(boolean direction) 
{

	/*
	  //check to see which direction we want the ball to go - LEFT or RIGHT.
	if (direction == true)
	{
		Ball.xDiff = getRand(20);
		Ball.xPos = 25;
		Ball.yPos = Player1.yPos;
	}
	else
	{
		Ball.xDiff = (-1) * getRand(20);
		Ball.xPos = 506;
		Ball.yPos = Player2.yPos;		

	}
	*/

	  //bouncey, bouncey !!!
	Ball.xDiff = -Ball.xDiff;

	/*
	  //Randomly determine whether the ball will go upwards or downwards.
	if (getRand(1) == 0)
		Ball.yDiff = getRand(20);
	else
		Ball.yDiff = (-1) * getRand(20);
		*/
}
/**
 * This method was created in VisualAge.
 */
public boolean collisionDetect(Paddle P, Ball B) 
{
	if ( (B.xPos < (P.xPos+P.width+10)) && (B.xPos > P.xPos-10) )
		if ( (B.yPos > P.yPos) && (B.yPos < (P.yPos+P.height)) )
			return true;
		else
			return false;
	else
		return false;
	
}
/**
 * Cleans up whatever resources are being held. If the applet is active
 * it is stopped.
 * 
 * @see #init
 * @see #start
 * @see #stop
 */
public void destroy() {
	super.destroy();

	// insert code to release resources here
	try
	{
		socket.close();
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
}
/**
 * This method was created in VisualAge.
 *  Called from RUN();
 */
public void detect() 
{
	  // wait for ball to be in the "red" zone".
		if ((Ball.xPos < 30) || (Ball.xPos > 500))
		{
			
		  //stop the ball from moving until we check everything out.
			ball_thread.suspend();

			  // check to see if the paddles hit the ball.
			if ( collisionDetect(Player1,ball) == true)			
				bounce(true);
				
			if ( collisionDetect(Player2,ball) == true)
				bounce(false);

			  // check to see if a point has been scored.
			detectPoint();

			  //start the ball rolling again, if nothing happened.
			ball_thread.resume();
		} //endif		
}
/**
 * This method was created in VisualAge.
 *
 *  Called by DETECT();
 */
public void detectPoint() 
{
	if (Ball.xPos < 25)
	{
		Ball.xPos = 500;
		Ball.yPos = Player2.yPos;
	}
	if (Ball.xPos > 506)
	{
		Ball.xPos = 30;
		Ball.yPos = Player1.yPos;
	}
}
/**
 * Returns information about this applet.
 * @return a string of information about this applet
 */
public String getAppletInfo() {
	return "Ping Pong\n" + 
		"\n" + 
		"This type was created in VisualAge.\n" + 
		"\n" + 
		"A simple Java game, used as a testing bed for an intelligent agent.";
}
/**
 * This method was created in VisualAge.
 * @param lower int - lower bounds for random number.
 * @param upper int - upper bounds for random number.
 */
public int getRand(int upper) 
{
	int Rand = 0;
		
	 Rand = (int)Math.round(upper * Math.random());	

	return Rand;
}
/**
 * Initializes the applet.
 */
public void init() 
{
	  // set up for key presses
	addKeyListener(this);

	  // request the focus (visually speaking) for this applet.
	requestFocus();

	  // set up for double buffering images drawn to screen.
	offScreenImage = createImage(getSize().width,getSize().height);

	  // specify the keys for each player
	P1up = java.awt.event.KeyEvent.VK_A;
	P1down = java.awt.event.KeyEvent.VK_Z;
	P2up = java.awt.event.KeyEvent.VK_UP;
	P2down = java.awt.event.KeyEvent.VK_DOWN;
	
	  // create the paddle and ball objects - to be run from start().
	Player1 = new Paddle(20,20,5,20);
	Player2 = new Paddle(506,20,5,20);
	ball = new Ball(30,100,515,265);

	  // Try to set up a Socket.	
	try 
	{
		  //create a socket for the agent to communicate with
		ServerSocket serversocket = new ServerSocket(1999);
		socket = serversocket.accept();

		  // set up I/O Streams for the socket.
		in = new DataInputStream(socket.getInputStream());
		out = new DataOutputStream(socket.getOutputStream());

		  // create the communication object.
		Comm = new Communicate(socket,in,out,ball,ball_thread,Player1);
	}
	catch (Exception e)  // you never know when something bad will happen!
	{
		System.out.println(e);
	}
	
	super.init();	
}
/**
 * This method was created in VisualAge.
 * @param e KeyEvent
 */
public void keyPressed(java.awt.event.KeyEvent e) 
{
	if (e.getKeyCode() == P1up)
		Player1.move(-5);
	if (e.getKeyCode() == P1down)
		Player1.move(5);

	if (e.getKeyCode() == P2up)
		Player2.move(-5);
	if (e.getKeyCode() == P2down)
		Player2.move(5);
}
/**
 * This method was created in VisualAge.
 * @param e KeyEvent
 */
public void keyReleased(java.awt.event.KeyEvent e) 
{
	if (e.getKeyCode() == P1up)
		Player1.move(0);
	if (e.getKeyCode() == P1down)
		Player1.move(0);

	if (e.getKeyCode() == P2up)
		Player2.move(0);
	if (e.getKeyCode() == P2down)
		Player2.move(0);		
}
/**
 * This method was created in VisualAge.
 * @param e KeyEvent
 */
public void keyTyped(java.awt.event.KeyEvent e) 
{
}
/**
 * Starts the applet when it is run as an application
 * @param args an array of command-line arguments
 */
public static void main(java.lang.String[] args) 
{
	  // set up itself
	Pong applet = new Pong();
	java.awt.Frame frame = new java.awt.Frame("Applet");

	  // set up the Frame we are going to use for the game.
	frame.setResizable(false);
	frame.addWindowListener(applet);	
	frame.add("Center", applet);
	frame.setSize(540, 310);
	frame.show();	
	
	  // initialize 
	applet.init();

	  // start everything.
	applet.start();

}
/**
 * Draws the text on the drawing area.
 * @param g the specified Graphics window
 */
public void paint(Graphics g) {

	g.setColor(Color.black);

	g.drawRect(10,10,510,260);
	g.fillOval(ball.xPos, ball.yPos,5,5);	
	g.fillRect(Player1.xPos,Player1.yPos,Player1.width,Player1.height);
	g.fillRect(Player2.xPos,Player2.yPos,Player2.width,Player2.height);
}
/**
 * Contains the thread execution loop.
 */
public void run() 
{
	  //wait for everybody to catch up - the threads that is.
	try { Thread.sleep(30); }
		catch (InterruptedException e) { }
		
	  // Main Execution loop for main thread.
	while (true) 
	{
		  //sleep, to give other threads some CPU time.  
		try { Thread.sleep(25); }
		catch (InterruptedException e) { }

		  //draw
		repaint();

		  //check collisions or points.
		detect();
		  		
	} //end while
}
/**
 * Starts up the thread.
 */
public void start() 
{
	if (thread == null)
	{
		thread = new Thread(this);
		thread.start();
	}
	
	/*if (p1 == null)
	{
		p1 = new Thread(Player1);
		p1.start();
	}
	
	if (p2 == null)
	{
		p2 = new Thread(Player2);
		p2.start();
	}
*/
	if (ball_thread == null)
	{
		ball_thread = new Thread(ball);
		ball_thread.start();
	}

	if (comm_thread == null)
	{
		comm_thread = new Thread(Comm);
		comm_thread.start();
	}
	//ball_thread.suspend();
}
/**
 * Terminates the thread and leaves it for garbage collection.
 */
public void stop() 
{
	if (thread != null)
	{
		thread.stop();
		thread = null;
	}

	if (p1 != null)
	{
		p1.stop();
		p1 = null;
	}
	
	if (p2 != null)
	{
		p2.stop();
		p2 = null;
	}
	
	if (ball_thread != null)
	{
		ball_thread.stop();
		ball_thread = null;
	}
	
	if (comm_thread != null)
	{
		comm_thread.stop();
		comm_thread = null;
	}
}
/**
 * This method was created in VisualAge.
 */
public void update(Graphics g) 
{
	Graphics offScreenGraphics = offScreenImage.getGraphics();
	offScreenGraphics.setColor(getBackground());
	offScreenGraphics.fillRect(0,0,size().width,size().height);
	offScreenGraphics.setColor(g.getColor());
	paint(offScreenGraphics);
	g.drawImage(offScreenImage,0,0,this);
}
/**
 * Invoked when a window is activated.
 * @param e the received event
 */
public void windowActivated(WindowEvent e) {
	// Do nothing.
	// This method is required to comply with the WindowListener interface.
}
/**
 * Invoked when a window has been closed.
 * @param e the received event
 */
public void windowClosed(WindowEvent e) {
	// Do nothing.
	// This method is required to comply with the WindowListener interface.
}
/**
 * Invoked when a window is in the process of being closed.
 * The close operation can be overridden at this point.
 * @param e the received event
 */
public void windowClosing(WindowEvent e) {
	// The window is being closed.  Shut down the system.
	this.stop();
	System.exit(0);
}
/**
 * Invoked when a window is deactivated.
 * @param e the received event
 */
public void windowDeactivated(WindowEvent e) {
	// Do nothing.
	// This method is required to comply with the WindowListener interface.
}
/**
 * Invoked when a window is de-iconified.
 * @param e the received event
 */
public void windowDeiconified(WindowEvent e) {
	// Do nothing.
	// This method is required to comply with the WindowListener interface.
}
/**
 * Invoked when a window is iconified.
 * @param e the received event
 */
public void windowIconified(WindowEvent e) {
	// Do nothing.
	// This method is required to comply with the WindowListener interface.
}
/**
 * Invoked when a window has been opened.
 * @param e the received event
 */
public void windowOpened(WindowEvent e) {
	// Do nothing.
	// This method is required to comply with the WindowListener interface.
}
}