import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class Login implements ActionListener
{
	Connection con= null;
	PreparedStatement ps=null;
	JFrame frame;
	JLabel l,l1,l2,l3,l4;
	JTextField tf1,tf2,tf3;
	JButton b;
	Login()
	{
		frame=new JFrame("City Hospital");
		frame.setIconImage(new ImageIcon("logo.jpg").getImage());
		frame.getContentPane().setBackground(new Color(167, 194, 174));
		frame.setSize(500,400);
		frame.setLayout(null);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		// Background image and Labels 

		ImageIcon icon=new ImageIcon("logo.jpg");
		l=new JLabel(icon);
		l.setBounds(5,5,60,60);
		frame.add(l);
		l1=new JLabel("City Hospital");
		l1.setFont(new Font("Arial",Font.BOLD,35));
		l1.setForeground(Color.black);
		l1.setBounds(150,20,300,40);
		frame.add(l1);
		l2=new JLabel("Login");
		l2.setFont(new Font("Arial",Font.BOLD,20));
		l2.setBounds(200,100,100,30);
		frame.add(l2);
		l3=new JLabel("User Id :");
		l3.setFont(new Font("Arial",Font.BOLD,15));
		l3.setBounds(130,160,100,20);
		frame.add(l3);
		l4=new JLabel("Password :");
		l4.setFont(new Font("Arial",Font.BOLD,15));
		l4.setBounds(130,190,100,20);
		frame.add(l4);

		tf1=new JTextField();
		tf1.setBounds(220,160,150,20);
		frame.add(tf1);
		tf2=new JTextField();
		tf2.setBounds(220,190,150,20);
		frame.add(tf2);
		
		b=new JButton("Login");
		b.setBounds(200,250,100,30);
		frame.add(b);
		b.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b)
		{
			String user= tf1.getText();
			String pass= tf2.getText();
			try
			{
			Connection con = HospitalDBConnection.getConnection();
			String query= "Select * from login where username=? and 									password=? "; 			 PreparedStatement ps = con.prepareStatement(query);
                		ps.setString(1, user);
                		ps.setString(2, pass);
				ResultSet rs= ps.executeQuery();
				if(rs.next()) 
				{
                    			JOptionPane.showMessageDialog(frame, "Login 						Success");
                    			frame.dispose();
                    			//new Dashboard(); // next page
                		} 
				else 
				{
                    			JOptionPane.showMessageDialog(frame, "Invalid 						Login");
                		}
            		}
			catch(Exception ex) 
			{
                		ex.printStackTrace();
            		}	
		}
	}
	public static void main(String[] args)
	{
		new Login();
	}
}