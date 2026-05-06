import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class Appointment implements ActionListener
{
    JFrame frame;
    JLabel l,l1,l2,l3;
    JTextField tf;    
    JComboBox<String> cb,cb1;
    JButton b,b1;

    Appointment()
    {
        frame =new JFrame("Appointment");
        frame.setIconImage(new ImageIcon("logo.jpg").getImage());
        frame.getContentPane().setBackground(new Color(167, 194, 174));
        frame.setSize(500,300);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        l=new JLabel("Appointment");
        l.setBounds(150,30,200,30);
        l.setFont(new Font("Arial",Font.BOLD,25));
        frame.add(l);

        l1=new JLabel("Patient Select :");
        l1.setBounds(100,100,200,20);
        frame.add(l1);

        l2=new JLabel("Doctor Select :");
        l2.setBounds(100,130,200,20);
        frame.add(l2);

        l3=new JLabel("Date :");
        l3.setBounds(100,160,200,20);
        frame.add(l3);

        cb = new JComboBox<>();
        cb.setBounds(230, 100, 150, 25);
        frame.add(cb);

        cb1 = new JComboBox<>();
        cb1.setBounds(230, 130, 150, 25);
        frame.add(cb1);

        tf=new JTextField();
        tf.setBounds(230,160,150,25);
        frame.add(tf);

        b=new JButton("Book");
        b.setBounds(120,200,100,25);
        frame.add(b);

        b1=new JButton("Back");
        b1.setBounds(250,200,100,25);
        frame.add(b1);

        b.addActionListener(this);

        //Load dropdown data
        loadPatients();
        loadDoctors();
    }

    // Load Patients
    public void loadPatients() {
        try {
            Connection con = HospitalDBConnection.getConnection();
            String query = "SELECT id, name FROM patients";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                cb.addItem(rs.getInt("id") + "-" + rs.getString("name"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Load Doctors
    public void loadDoctors() {
        try {
            Connection con = HospitalDBConnection.getConnection();
            String query = "SELECT id, name FROM doctors";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                cb1.addItem(rs.getInt("id") + "-" + rs.getString("name"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        try
        {
            // Extract ID from "id-name"
            String patient = cb.getSelectedItem().toString();
            String doctor = cb1.getSelectedItem().toString();

            int patient_id = Integer.parseInt(patient.split("-")[0]);
            int doctor_id = Integer.parseInt(doctor.split("-")[0]);

            String date = tf.getText(); // simple string

            Connection con = HospitalDBConnection.getConnection();

            String query = "INSERT INTO appointments(patient_id,doctor_id,date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patient_id);
            ps.setInt(2, doctor_id);
            ps.setString(3, date);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Appointment Booked Successfully");

        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        new Appointment();
    }
}