import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Dasboard
{
	JFrame frame;
	JLabel l,l1,l2,l3;
	JButton b,b1,b2,b3,b4;
	Dasboard()
	{
		frame=new JFrame("City Hospital");
		frame.setIconImage(new ImageIcon("logo.jpg").getImage());
		frame.setSize(800,500);
		frame.setLayout(null);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		// Background image and Labels 

		ImageIcon icon=new ImageIcon("Back.jpg");
		l=new JLabel(icon);
		l.setBounds(0,0,800,600);
		frame.add(l);
		//  1. Menu Bar create
        	JMenuBar menuBar = new JMenuBar();
        	//  Patients Menu
       		JMenu patientMenu = new JMenu("Patients");
        	JMenuItem addPatient = new JMenuItem("Add Patient");
        	JMenuItem viewPatient = new JMenuItem("View Patients");

        	patientMenu.add(addPatient);
        	patientMenu.add(viewPatient);

        	//  Doctors Menu
        	JMenu doctorMenu = new JMenu("Doctors");
        	JMenuItem addDoctor = new JMenuItem("Add Doctor");
        	JMenuItem viewDoctor = new JMenuItem("View Doctors");

        	doctorMenu.add(addDoctor);
        	doctorMenu.add(viewDoctor);

        	//  Appointments Menu
        	JMenu appMenu = new JMenu("Appointments");
        	JMenuItem bookApp = new JMenuItem("Book Appointment");
        	JMenuItem viewApp = new JMenuItem("View Appointments");

        	appMenu.add(bookApp);
        	appMenu.add(viewApp);

        	//  Billing
        	JMenu billingMenu = new JMenu("Billing");

        	//  Logout
        	JMenu logoutMenu = new JMenu("Logout");

        	//  Add all menus to menu bar
        	menuBar.add(patientMenu);
        	menuBar.add(doctorMenu);
        	menuBar.add(appMenu);
        	menuBar.add(billingMenu);
        	menuBar.add(logoutMenu);

        	// Set menu bar to frame
        	frame.setJMenuBar(menuBar);

        	// ============================
        	// ACTIONS (IMPORTANT)
        	// ============================

        	addPatient.addActionListener(e -> {
            	JOptionPane.showMessageDialog(frame, "Add Patient Clicked");
            			new PatientForm();
        	});

        	viewPatient.addActionListener(e -> {
            	JOptionPane.showMessageDialog(frame, "View Patient Clicked");
			new ViewPatient();
        	});

        	addDoctor.addActionListener(e -> {
            	JOptionPane.showMessageDialog(frame, "Add Doctor Clicked");
		new DoctorForm();
        	});

		viewDoctor.addActionListener(e -> {
            	JOptionPane.showMessageDialog(frame, "Add Doctor Clicked");
		new DoctorDetails();
        	});

        	bookApp.addActionListener(e -> {
            	JOptionPane.showMessageDialog(frame, "Book Appointment Clicked");
        	});

        	logoutMenu.addMouseListener(new MouseAdapter() {
           	 public void mouseClicked(MouseEvent e) {
                	JOptionPane.showMessageDialog(frame, "Logout");
                	frame.dispose();
				new Login();
            		}
        	});
	}
	public static void main(String[] args)
	{
		new Dasboard();
	}
}