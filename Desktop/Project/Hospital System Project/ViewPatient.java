import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class ViewPatient implements ActionListener
{
    JFrame frame;
    JLabel l,l1;
    JTextField tf;
    JButton b,b1,b2,b3;
    JTable table;
    DefaultTableModel model;

    ViewPatient()
    {
        frame =new JFrame("ViewPatient");
        frame.setIconImage(new ImageIcon("logo.jpg").getImage());
        frame.getContentPane().setBackground(new Color(167, 194, 174));
        frame.setSize(600,400);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        l=new JLabel("Patients Details ");
        l.setBounds(200,20,250,20);
        l.setFont(new Font("Arial",Font.BOLD,25));
        frame.add(l);

        l1=new JLabel("Patients :");
        l1.setBounds(100,60,150,20);
        frame.add(l1);

        tf=new JTextField();
        tf.setBounds(180,60,100,20);
        frame.add(tf);

        b=new JButton("Search");
        b.setBounds(300,60,100,20);
        frame.add(b);

        b1=new JButton("Update");
        b1.setBounds(120,320,100,20);
        frame.add(b1);

        b2=new JButton("Refresh");
        b2.setBounds(230,320,100,20);
        frame.add(b2);

        b3=new JButton("Delete");
        b3.setBounds(340,320,100,20);
        frame.add(b3);

        b.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        // Table
        String[] col = {"ID", "Name","Age", "Gender", "Disease","Phone"};
        model = new DefaultTableModel(col, 0);
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 100, 500, 200);
        frame.add(sp);

        // Mouse click → ID set
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                tf.setText(model.getValueAt(row, 0).toString());
            }
        });

        //  Load data on start
        loadTable();
    }

    // Load all data
	public void loadTable() 
	{
        	try 
		{
            	Connection con = HospitalDBConnection.getConnection();
            	String query = "SELECT * FROM patients";
            	PreparedStatement ps = con.prepareStatement(query);
           	ResultSet rs = ps.executeQuery();

            	model.setRowCount(0);

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("disease"),
                    rs.getString("phone")
                });
            }

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        // SEARCH (highlight only)
        if(e.getSource()==b)
        {
            int id = Integer.parseInt(tf.getText());

            for (int i = 0; i < table.getRowCount(); i++) {
                int tableId = Integer.parseInt(table.getValueAt(i, 0).toString());

                if (tableId == id) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    break;
                }
            }
        }

        //  UPDATE
        if(e.getSource()==b1)
        {
            try {
                Connection con = HospitalDBConnection.getConnection();
                String query = "UPDATE patients SET disease=? WHERE id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, "Updated");
                ps.setInt(2, Integer.parseInt(tf.getText()));

                ps.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Updated Successfully");

                loadTable();

            } catch(Exception ex) {
                ex.printStackTrace();
            }
        }

        //  REFRESH
        if(e.getSource() == b2)
        {
            loadTable();
        }

        //  DELETE
        if(e.getSource() == b3)
        {
            try {
                Connection con = HospitalDBConnection.getConnection();
                String query = "DELETE FROM patients WHERE id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, Integer.parseInt(tf.getText()));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Deleted Successfully");

                loadTable();

            } catch(Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args)
    {
        new ViewPatient();
    }
}