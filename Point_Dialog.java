package Pong;

import java.awt.*;

/**
 * This type was created in VisualAge.
 */
public class Point_Dialog extends java.awt.Dialog 
{
	protected Button okButton;
	protected static Frame createdFrame;
	
/**
 * Point_Dialog constructor comment.
 * @param parent java.awt.Frame
 * @param title java.lang.String
 */
public Point_Dialog(java.awt.Frame parent, String title) 
{
	super(parent, title);


	
	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints constraints = new GridBagConstraints();

	okButton = new Button("OK");
	Label messageLabel = new Label(title);
	setLayout(gridbag);

	constraints.fill = GridBagConstraints.NONE;
	constraints.anchor = GridBagConstraints.CENTER;
	constraints.ipadx = 20;
	constraints.ipady = 20;
	constraints.weightx = 1.0;
	constraints.weighty = 1.0;
	constraints.gridwidth = GridBagConstraints.REMAINDER; 
	constraints.gridheight = GridBagConstraints.RELATIVE;
	gridbag.setConstraints(messageLabel,constraints);
	add(messageLabel);

	constraints.ipadx = 0;
	constraints.ipady = 0;
	constraints.weightx = 0.0;
	constraints.weighty = 0.0;
	constraints.gridwidth = 1; 
	constraints.gridheight = GridBagConstraints.REMAINDER;
	gridbag.setConstraints(okButton,constraints);
	add(okButton);


	pack();


}
/**
 * Temp constructor comment.
 * @param parent java.awt.Frame
 * @param title java.lang.String
 * @param modal boolean
 */
public Point_Dialog(java.awt.Frame parent, String title, boolean modal) {
	super(parent, title, modal);
	
	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints constraints = new GridBagConstraints();

	okButton = new Button("OK");
	Label messageLabel = new Label(title);
	setLayout(gridbag);

	constraints.fill = GridBagConstraints.NONE;
	constraints.anchor = GridBagConstraints.CENTER;
	constraints.ipadx = 20;
	constraints.ipady = 20;
	constraints.weightx = 1.0;
	constraints.weighty = 1.0;
	constraints.gridwidth = GridBagConstraints.REMAINDER; 
	constraints.gridheight = GridBagConstraints.RELATIVE;
	gridbag.setConstraints(messageLabel,constraints);
	add(messageLabel);

	constraints.ipadx = 0;
	constraints.ipady = 0;
	constraints.weightx = 0.0;
	constraints.weighty = 0.0;
	constraints.gridwidth = 1; 
	constraints.gridheight = GridBagConstraints.REMAINDER;
	gridbag.setConstraints(okButton,constraints);
	add(okButton);


	pack();
}
/**
 * This method was created in VisualAge.
 * @return boolean
 * @param evt java.awt.Event
 * @param whichAction java.lang.Object
 */
public boolean action(Event evt, Object whichAction) 
{
	if (evt.target == okButton)
		{
			hide();
			if (createdFrame != null)
				createdFrame.hide();
		}
	return true;
}
/**
 * This method was created in VisualAge.
 * @param dialogString java.lang.String
 */
public static void createPoint_Dialog(String dialogString) 
{
		
	if (createdFrame == null)
		createdFrame = new Frame("Dialog");
		
	Point_Dialog okDialog = new Point_Dialog(createdFrame,dialogString,true);
	createdFrame.resize(okDialog.size().width, okDialog.size().height);
	okDialog.show();
}
}