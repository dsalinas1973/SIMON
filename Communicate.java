package Pong;


import java.net.*;
import java.io.*;


/**
 * This type was created in VisualAge.
 */
public class Communicate implements java.lang.Runnable 
{
	
	public static DataInputStream input;
	public static DataOutputStream output;
	public static Socket socket;
	public static Ball ball;
	public static Thread ball_thread;
	public static Paddle myPaddle;
/**
 * Communicate constructor comment.
 */
public Communicate(Socket s, DataInputStream in, DataOutputStream out, Ball b, Thread b_thread) 
{
	super();
	socket = s;
	input = in;
	output = out;
	ball = b;
	ball_thread = b_thread;
	
}
/**
 * Communicate constructor comment.
 */
public Communicate(Socket s, DataInputStream in, DataOutputStream out, Ball b, Thread b_thread, Paddle P) 
{
	super();
	socket = s;
	input = in;
	output = out;
	ball = b;
	ball_thread = b_thread;
	myPaddle = P;
}
/**
 * This method was created in VisualAge.
 * @return char
 * @param in java.io.DataInputStream
 */
public char listen(DataInputStream in) 
{
	char sound = '0';
	
	try
	{
		sound = in.readChar();
	}
	catch (IOException e) {System.out.println(e);}

	return sound;
}
/**
 * This method was created in VisualAge.
 * @return char
 * @param in java.io.DataInputStream
 */
public char listenChar(DataInputStream in) 
{
	char sound = '0';
	
	try
	{
		sound = in.readChar();
	}
	catch (IOException e) {System.out.println(e);}

	return sound;
}
/**
 * Starts the application.
 * @param args an array of command-line arguments
 */
public static void main(java.lang.String[] args) 
{
	// Insert code to start the application here.
	
}
/**
 * run method comment.
 */
public void run() 
{
	char answer;
	
	while(true)
	{
		try
		{
			answer = listen(input);
			//System.out.println("Read " + answer + " from the agent!");
			
			ball_thread.suspend();
			  //check to see if it is being asked something
			if (answer == 'L')
			{
				//try { Thread.sleep(10); } catch (InterruptedException e) { }
				  //we want the ball's coordinates

				  sendBall(output);
				  
				//System.out.println("Game: Ball x = " + ball.xPos);
				//System.out.println("Game: Ball y = " + ball.yPos);				
			}
			else if (answer == 'P')
			{
				  // going to move paddle
				answer = listen(input);
				if (answer == 'U')
					myPaddle.move(-10);
				else if (answer == 'D')
					myPaddle.move(10);				
			}
			
			ball_thread.resume();
		}
		catch (Exception e) { System.out.println(e); }

		//try { Thread.sleep(35); }
			//catch (InterruptedException e) { }
	}
}
/**
 * This method was created in VisualAge.
 * @param out java.io.DataOutputStream
 */
public void sendBall(DataOutputStream out) 
{
	try
	{
		out.writeInt(ball.xPos);
		out.writeInt(ball.yPos);
	}
	catch (IOException e) {System.out.println(e);}
				
}
}