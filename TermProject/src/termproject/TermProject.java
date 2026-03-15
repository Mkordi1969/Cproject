 
package termproject;

 

 
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.table.*;

//
// Our class declaration
//
public class TermProject   extends JFrame {

  // Declare and create some panels
  private JPanel p1 = new JPanel(); // Holds the JTable and p2
  private JPanel p2 = new JPanel(); // Holds the labels
  
  //
  // Create the objects needed for the default model our JTable will use
  private static String[] columnNames =
       {"SSN", "First Name", "Last Name", "Major"};
  private static Object[][] data;
  private static DefaultTableModel tableModel = 
       new DefaultTableModel(data, columnNames);

  //
  // Create the JTable and give it the default model
  private static JTable jTable = new JTable(tableModel);
  
  //
  // Create the Labels
 // private static JLabel labelStatus = new JLabel();
  private static JLabel labelNumStu = new JLabel();
  
  //
  // Set up some constants
  private static final String NO_CONNECTION = "No Connection";
  private static final String CONNECTION = "Connected to ";
  private static final String NUM_STUDENTS = "Number of Students = ";

  //
  // Some input variables
  private static String database_name;
  private static String search_ssn;
  

  // ---------------------------------------------------------
  //
  // Constructor - Assemble our GUI
  //
  public TermProject() {
  
  	 //
	 // Put in the menus.
    JMenuItem jmiConnect;
	 JMenuItem jmiClose;
	 JMenuItem jmiExit;
	 JMenuItem jmiSearch;
	 JMenuItem jmiClear;

	 JMenuBar jmb = new JMenuBar();
	 setJMenuBar(jmb);
	 
	 JMenu fileMenu = new JMenu("File");
	 JMenu editMenu = new JMenu("Edit");
	 jmb.add(fileMenu);
	 jmb.add(editMenu);
	 
	 fileMenu.add(jmiConnect = new JMenuItem("Connect"));
	 fileMenu.add(jmiClose = new JMenuItem("Close"));
	 fileMenu.add(jmiExit = new JMenuItem("Exit"));
	 editMenu.add(jmiSearch = new JMenuItem("Search"));
	 editMenu.add(jmiClear = new JMenuItem("Clear"));
    
    //
    // Let them drive it from the keyboard
    fileMenu.setMnemonic('F');
	 editMenu.setMnemonic('E');
	 jmiConnect.setMnemonic('C');
	 jmiClose.setMnemonic('l');
	 jmiExit.setMnemonic('x');
	 jmiSearch.setMnemonic('S');
	 jmiClear.setMnemonic('r');
	 
	 //
	 // Register listeners for the menu items
	 
	 //
	 // Connect menu item
	 jmiConnect.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
		    database_name = JOptionPane.showInputDialog(
			    null, "Enter the name of the database:", "Display Student",
				 JOptionPane.QUESTION_MESSAGE);
			 System.out.println("Test: The database name entered is: " + database_name); //***TEST***
		//	 labelStatus.setText(CONNECTION + database_name);
		 }
	 });
	 
	 //
	 // Close menu item
	 jmiClose.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
		    int closeConnection = JOptionPane.showConfirmDialog(
			    null, "Close the Connection?", "Display Student",
				 JOptionPane.YES_NO_OPTION);
			 if(closeConnection == JOptionPane.YES_OPTION){
			    System.out.println("Test: Connection closed!"); //***TEST***
				 database_name = null;
	//			 labelStatus.setText(NO_CONNECTION);
				 }else{
				 System.out.println("Test: Connection not closed."); //***TEST***
				 }
		 }
	 });
	 
	 //
	 // Exit menu item
	 jmiExit.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
		 int exitapplicatoin = JOptionPane.showConfirmDialog(
			    null, "Are you sure you want to Exit ", "Display Student",
				 JOptionPane.YES_NO_OPTION);
			 if(exitapplicatoin == JOptionPane.YES_OPTION){
			    System.out.println("Application ended"); //***TEST***
				 database_name = null;
	//			 labelStatus.setText(NO_CONNECTION);
				 }else{
				 System.out.println("Application still running."); //***TEST***
				 }
		    
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                System.exit(0);
		  }
	 });
	 
	 //
	 // Search menu item
    //
    // This is where the GUI will have to collaborate
    // with some data source when we hook one up.  The logic
    // may have to change quite a bit depending on the data source API.
    // For now, we just wire in some test data.
	 jmiSearch.addActionListener(new ActionListener() {
	    public void actionPerformed(ActionEvent e) {
		    if(database_name != null){
             search_ssn = JOptionPane.showInputDialog(
			       null, "Enter the search ssn as a number or number follwed by %:", "Display Student",
				    JOptionPane.QUESTION_MESSAGE);
			    System.out.println("Test: The search ssn entered is: " + search_ssn); // ***TEST***
             
             //
             // Behold, the wired in test data - exciting, yes?
			    tableModel.insertRow(0, new Object[]
			       {"654767654", "Tom", "Jones", "English"});
			    tableModel.insertRow(0, new Object[]
			       {"546546789", "Mary", "Smith", "CIS"});
             
             //
             // Might as well ask the model for the number of students, it knows.
	          labelNumStu.setText(NUM_STUDENTS + tableModel.getRowCount());
			 }else{
             //
             // User screwed up, be polite.
			    JOptionPane.showMessageDialog(
			       null, "Please connect to a database first", "Display Student",
				    JOptionPane.ERROR_MESSAGE);
			 }	// end if	
		 }
	 });
	 
	 //
	 // Clear menu item
	 jmiClear.addActionListener(new ActionListener(){
	    public void actionPerformed(ActionEvent e){
			 tableModel.setRowCount(0);
		    labelNumStu.setText(NUM_STUDENTS + 0);
		 }
	 });
    
    //
    // Set default values in our labels
//	 labelStatus.setText(NO_CONNECTION);
	 labelNumStu.setText(NUM_STUDENTS + 0);
  
    //
    // Now set up the panels and add them
    // to the frame  
    p1.setLayout(new BorderLayout(5, 5));
	 p2.setLayout(new BorderLayout(5, 5));
			 
	// p2.add(labelStatus, BorderLayout.WEST);
	 p2.add(labelNumStu, BorderLayout.EAST);
	 p2.setBorder(new LineBorder(Color.BLACK, 1));

	 p1.add(new JScrollPane(jTable), BorderLayout.CENTER);
    p1.add(p2, BorderLayout.SOUTH);

	 add(p1);

  } // end of constructor -----------------------------------------------


  // --------------------------------------------------------------------
  //
  // The main() method - run our GUI
  //
  public static void main(String[] args) {
    
    //
    // Create an instance of our frame
    TermProject frame = new TermProject();
	 
	 //
	 // Set up the frame, make it visible and away we go!
    frame.pack();
	 frame.setSize(500,300);
    frame.setLocationRelativeTo(null);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setTitle("Display Student");  
	 frame.setVisible(true);

  } // end of main() ---------------------------------------------------
}