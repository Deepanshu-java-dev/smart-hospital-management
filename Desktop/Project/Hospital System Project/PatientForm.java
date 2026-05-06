import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class PatientForm implements ActionListener
{
	Connection con;
	PreparedStatement ps=null;
	JFrame frame;
	JLabel l,l1,l2,l3,l4,l5,l6;
	JTextField tf1,tf2,tf3,tf4,tf5,tf6;
	JButton b,b1; 
	PatientForm()
	{
		frame=new JFrame("City Hospital");
		frame.setIconImage(new ImageIcon("logo.jpg").getImage());
		frame.getContentPane().setBackground(new Color(167, 194, 174));
		frame.setSize(600,400);
		frame.setLayout(null);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		// Label and TextField
		l=new JLabel("Patient Form");
		l.setBounds(200,30,200,20);
		l.setFont(new Font("Arial",Font.BOLD,25));
		frame.add(l);
		l1=new JLabel("Name :");
		l1.setBounds(100,100,100,20);
		l1.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l1);
		l2=new JLabel("Age :");
		l2.setBounds(100,130,100,20);
		l2.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l2);
		l3=new JLabel("Gender :");
		l3.setBounds(100,160,100,20);
		l3.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l3);
		l4=new JLabel("ID Proof:");
		l4.setBounds(100,190,100,20);
		l4.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l4);
		l5=new JLabel("Disease :");
		l5.setBounds(100,220,100,20);
		l5.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l5);
		l6=new JLabel("PhoneNo:");
		l6.setBounds(100,250,100,20);
		l6.setFont(new Font("Arial",Font.BOLD,15));
		frame.add(l6);
		
		tf1=new JTextField();
		tf1.setBounds(180,100,150,20);
		frame.add(tf1);
		tf2=new JTextField();
		tf2.setBounds(180,130,150,20);
		frame.add(tf2);
		tf3=new JTextField();
		tf3.setBounds(180,160,150,20);
		frame.add(tf3);
		tf4=new JTextField();
		tf4.setBounds(180,190,150,20);
		frame.add(tf4);
		tf5=new JTextField();
		tf5.setBounds(180,220,150,20);
		frame.add(tf5);	
		tf6=new JTextField();
		tf6.setBounds(180,250,150,20);
		frame.add(tf6);
		b=new JButton("Submit");
		b.setBounds(140,300,100,30);
		frame.add(b);
		b1=new JButton("Clear");
		b1.setBounds(260,300,100,30);
		frame.add(b1);
		b.addActionListener(this);
		b1.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b)
		{
			String name=tf1.getText();
			int age=Integer.parseInt(tf2.getText());
			String gender=tf3.getText();
			String disease=tf4.getText();
			String phone=tf5.getText();
			try
			{
				Connection con=HospitalDBConnection.getConnection();
				String query = "insert into patients(name,age,gender,disease,phone)values(?,?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(query);
				ps.setString(1,name);
				ps.setString(2,"" + age);
				ps.setString(3,gender);
				ps.setString(4,disease);
				ps.setString(5,phone);
				
			ps.executeUpdate();
			}
			catch(Exception ex)
			{
				 ex.printStackTrace();
			}
			JOptionPane.showMessageDialog(null,"Patients Form fill Sucessfully");
		}
	}
	public static void main(String[] args)
	{
		new PatientForm();
	}
}