import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class Billing implements ActionListener
{
    JFrame frame;
    JLabel l,l1,l2,l3,l4,l5;
    JTextField tf1,tf2,tf3,tf4,tfDate;
    JComboBox<String> cb;
    JButton b,b1;

    Billing()
    {
        frame = new JFrame("Billing");
        frame.setSize(500,400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new Color(200, 230, 255));
        frame.setVisible(true);

        l = new JLabel("Billing System");
        l.setBounds(150,20,200,30);
        l.setFont(new Font("Arial",Font.BOLD,22));
        frame.add(l);

        l1 = new JLabel("Patient:");
        l1.setBounds(80,80,120,25);
        frame.add(l1);

        cb = new JComboBox<>();
        cb.setBounds(200,80,150,25);
        frame.add(cb);

        l2 = new JLabel("Doctor Fee:");
        l2.setBounds(80,120,120,25);
        frame.add(l2);

        tf1 = new JTextField();
        tf1.setBounds(200,120,150,25);
        frame.add(tf1);

        l3 = new JLabel("Medicine:");
        l3.setBounds(80,160,120,25);
        frame.add(l3);

        tf2 = new JTextField();
        tf2.setBounds(200,160,150,25);
        frame.add(tf2);

        l4 = new JLabel("Room Charge:");
        l4.setBounds(80,200,120,25);
        frame.add(l4);

        tf3 = new JTextField();
        tf3.setBounds(200,200,150,25);
        frame.add(tf3);

        l5 = new JLabel("Total:");
        l5.setBounds(80,240,120,25);
        frame.add(l5);

        tf4 = new JTextField();
        tf4.setBounds(200,240,150,25);
        tf4.setEditable(false);
        frame.add(tf4);

        JLabel l6 = new JLabel("Date:");
        l6.setBounds(80,280,120,25);
        frame.add(l6);

        tfDate = new JTextField();
        tfDate.setBounds(200,280,150,25);
        frame.add(tfDate);

        b = new JButton("Calculate");
        b.setBounds(80,320,120,25);
        frame.add(b);

        b1 = new JButton("Generate Bill");
        b1.setBounds(230,320,140,25);
        frame.add(b1);

        b.addActionListener(this);
        b1.addActionListener(this);

        // Load Patients
        loadPatients();
    }

    // Load Patient Dropdown
    public void loadPatients()
    {
        try
        {
            Connection con = HospitalDBConnection.getConnection();
            String query = "SELECT id, name FROM patients";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while(rs.next())
            {
                cb.addItem(rs.getInt("id") + "-" + rs.getString("name"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        //  Calculate
        if(e.getSource() == b)
        {
            double doctor = Double.parseDouble(tf1.getText());
            double medicine = Double.parseDouble(tf2.getText());
            double room = Double.parseDouble(tf3.getText());

            double total = doctor + medicine + room;
            tf4.setText("" + total);
        }

        //  Generate Bill (DB Insert)
        if(e.getSource() == b1)
        {
            try
            {
                // Patient ID extract
                String patient = cb.getSelectedItem().toString();
                int patient_id = Integer.parseInt(patient.split("-")[0]);

                double doctor = Double.parseDouble(tf1.getText());
                double medicine = Double.parseDouble(tf2.getText());
                double room = Double.parseDouble(tf3.getText());

                double total = Double.parseDouble(tf4.getText());

                String date = tfDate.getText();

                Connection con = HospitalDBConnection.getConnection();

                String query = "INSERT INTO billing(patient_id, doctor_fee, medicine_charge, room_charge, total_amount, date) VALUES(?,?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, patient_id);
                ps.setDouble(2, doctor);
                ps.setDouble(3, medicine);
                ps.setDouble(4, room);
                ps.setDouble(5, total);
                ps.setString(6, date);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Bill Generated Successfully");
			 // BILL DISPLAY (NEW WINDOW)
        	String bill =
        	"        HOSPITAL BILL\n" +
        	"------------------------------\n" +
        	"Patient: " + patient_id + "\n\n" +
        	"Doctor Fee: " + doctor + "\n" +
        	"Medicine: " + medicine + "\n" +
        	"Room Charge: " + room + "\n" +
        	"------------------------------\n" +
        	"Total: " + total + "\n\n" +
        	"Date: " + date + "\n" +
        	"------------------------------";

        	JFrame billFrame = new JFrame("Bill Receipt");
        	billFrame.setSize(400,400);

        	JTextArea area = new JTextArea();
        	area.setText(bill);
        	area.setFont(new Font("Monospaced", Font.BOLD, 14));

        	billFrame.add(area);
        	billFrame.setLocationRelativeTo(null);
        	billFrame.setVisible(true);

            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args)
    {
        new Billing();
    }
}