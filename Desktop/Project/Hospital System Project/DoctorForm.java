import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class DoctorForm implements ActionListener
{
	Connection con;
	PreparedStatement ps=null;	
	JFrame frame;
	JLabel l,l1,l2,l3,l4,l5;
	JTextField tf,tf1,tf2,tf3;
	JButton b,b1;
	DoctorForm()
	{
		frame=new JFrame("City Hospital");
		frame.setIconImage(new ImageIcon("logo.jpg").getImage());
		frame.getContentPane().setBackground(new Color(167, 194, 174));
		frame.setSize(550,350);
		frame.setLayout(null);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		// Label and TextField
		l=new JLabel("Doctor Form");
		l.setBounds(200,30,200,20);
		l.setFont(new Font("Arial",Font.BOLD,25));
		frame.add(l);
		l1=new JLabel("Doctor Name :");
		l1.setBounds(100,100,200,20);
		l1.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l1);
		l2=new JLabel("Specialization :");
		l2.setBounds(100,130,200,20);
		l2.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l2);
		l3=new JLabel("Phone :");
		l3.setBounds(100,160,100,20);
		l3.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l3);
		tf1=new JTextField();
		tf1.setBounds(240,100,150,20);
		frame.add(tf1);
		tf2=new JTextField();
		tf2.setBounds(240,130,150,20);
		frame.add(tf2);
		tf3=new JTextField();
		tf3.setBounds(240,160,150,20);
		frame.add(tf3);
		b=new JButton("Save");
		b.setBounds(140,250,100,30);
		frame.add(b);
		b1=new JButton("Back");
		b1.setBounds(260,250,100,30);
		frame.add(b1);
		b.addActionListener(this);
		b1.addActionListener(this);
		
	}
	public void actionPerformed(ActionEvent e)
		{
				//int id = Integer.parseInt(tf1.getText());
				String name=tf1.getText();
				String specialization=tf2.getText();
				int phone=Integer.parseInt(tf3.getText());
			try
			{
				Connection con =HospitalDBConnection.getConnection();				String query= "Insert into 						doctors(name,specialization,phone)values(?,?,?)";	
				PreparedStatement ps = con.prepareStatement(query);
				//ps.setString(1,"" + id);
				ps.setString(1,name);
				ps.setString(2,specialization);
				ps.setString(3,"" + phone);
				ps.executeUpdate();

			}
			catch(Exception ex)
			{
				ex.printStackTrace();
			}
            	JOptionPane.showMessageDialog(frame, "Please check all details to 						confirm form ");
		}



	public static void main(String[] args)
	{
		new DoctorForm();
	}
}