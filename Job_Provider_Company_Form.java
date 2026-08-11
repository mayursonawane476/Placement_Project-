import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Job_Provider_Company_Form extends JFrame implements ActionListener {

    JLabel lbtitle, lbcompid, lbcompname, lbaddress, lbcity;
    JLabel lbcp1name, lbcp1desig, lbcp1email, lbcp1mobile;
    JLabel lbcp2name, lbcp2desig, lbcp2email, lbcp2mobile;

    JTextField tfcompid, tfcompname, tfaddress, tfcity;
    JTextField tfcp1name, tfcp1desig, tfcp1email, tfcp1mobile;
    JTextField tfcp2name, tfcp2desig, tfcp2email, tfcp2mobile;

    JButton butadd, butsave, butback;

    Job_Provider_Company_Form() {
        setTitle("Associated Job Provider Company's Data Form");
        setSize(1100, 680);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 178, 153));

        Font f1 = new Font("Arial Black", Font.BOLD, 26);
        Font f2 = new Font("Arial", Font.BOLD, 18);

        lbtitle = new JLabel("Associated Job Provider Company's Data Form", SwingConstants.CENTER);
        lbtitle.setFont(f1);
        lbtitle.setBounds(150, 40, 800, 40);
        add(lbtitle);

        // Labels
        lbcompid = new JLabel("Company ID No.:");
        lbcompid.setFont(f2);
        lbcompid.setBounds(120, 130, 200, 30);
        add(lbcompid);

        lbcompname = new JLabel("Company's Name:");
        lbcompname.setFont(f2);
        lbcompname.setBounds(120, 180, 200, 30);
        add(lbcompname);

        lbaddress = new JLabel("Office Address:");
        lbaddress.setFont(f2);
        lbaddress.setBounds(120, 230, 200, 30);
        add(lbaddress);

        lbcity = new JLabel("City:");
        lbcity.setFont(f2);
        lbcity.setBounds(120, 280, 200, 30);
        add(lbcity);

        lbcp1name = new JLabel("Contact Person-1: Name");
        lbcp1name.setFont(f2);
        lbcp1name.setBounds(120, 330, 250, 30);
        add(lbcp1name);

        lbcp1desig = new JLabel("Designation");
        lbcp1desig.setFont(f2);
        lbcp1desig.setBounds(610, 330, 120, 30);
        add(lbcp1desig);

        lbcp1email = new JLabel("Email ID");
        lbcp1email.setFont(f2);
        lbcp1email.setBounds(120, 380, 120, 30);
        add(lbcp1email);

        lbcp1mobile = new JLabel("Mobile No.");
        lbcp1mobile.setFont(f2);
        lbcp1mobile.setBounds(610, 380, 120, 30);
        add(lbcp1mobile);

        lbcp2name = new JLabel("Contact Person-2: Name");
        lbcp2name.setFont(f2);
        lbcp2name.setBounds(120, 430, 250, 30);
        add(lbcp2name);

        lbcp2desig = new JLabel("Designation");
        lbcp2desig.setFont(f2);
        lbcp2desig.setBounds(610, 430, 120, 30);
        add(lbcp2desig);

        lbcp2email = new JLabel("Email ID");
        lbcp2email.setFont(f2);
        lbcp2email.setBounds(120, 480, 120, 30);
        add(lbcp2email);

        lbcp2mobile = new JLabel("Mobile No.");
        lbcp2mobile.setFont(f2);
        lbcp2mobile.setBounds(610, 480, 120, 30);
        add(lbcp2mobile);

        // Text fields
        tfcompid = new JTextField();
        tfcompid.setBounds(330, 130, 150, 30);
        add(tfcompid);

        tfcompname = new JTextField();
        tfcompname.setBounds(330, 180, 650, 30);
        add(tfcompname);

        tfaddress = new JTextField();
        tfaddress.setBounds(330, 230, 650, 30);
        add(tfaddress);

        tfcity = new JTextField();
        tfcity.setBounds(330, 280, 250, 30);
        add(tfcity);

        tfcp1name = new JTextField();
        tfcp1name.setBounds(370, 330, 220, 30);
        add(tfcp1name);

        tfcp1desig = new JTextField();
        tfcp1desig.setBounds(740, 330, 240, 30);
        add(tfcp1desig);

        tfcp1email = new JTextField();
        tfcp1email.setBounds(250, 380, 340, 30);
        add(tfcp1email);

        tfcp1mobile = new JTextField();
        tfcp1mobile.setBounds(740, 380, 240, 30);
        add(tfcp1mobile);

        tfcp2name = new JTextField();
        tfcp2name.setBounds(370, 430, 220, 30);
        add(tfcp2name);

        tfcp2desig = new JTextField();
        tfcp2desig.setBounds(740, 430, 240, 30);
        add(tfcp2desig);

        tfcp2email = new JTextField();
        tfcp2email.setBounds(250, 480, 340, 30);
        add(tfcp2email);

        tfcp2mobile = new JTextField();
        tfcp2mobile.setBounds(740, 480, 240, 30);
        add(tfcp2mobile);

        // Buttons
        butadd = new JButton("Add New Company");
        butadd.setFont(f2);
        butadd.setBounds(240, 550, 220, 40);
        add(butadd);

        butsave = new JButton("Save Company's Data");
        butsave.setFont(f2);
        butsave.setBounds(480, 550, 220, 40);
        add(butsave);

        butback = new JButton("Back to Menu");
        butback.setFont(f2);
        butback.setBounds(720, 550, 180, 40);
        add(butback);

        // Initial states
        tfcompid.setEditable(false);
        tfcompname.setEditable(false);
        tfaddress.setEditable(false);
        tfcity.setEditable(false);
        tfcp1name.setEditable(false);
        tfcp1desig.setEditable(false);
        tfcp1email.setEditable(false);
        tfcp1mobile.setEditable(false);
        tfcp2name.setEditable(false);
        tfcp2desig.setEditable(false);
        tfcp2email.setEditable(false);
        tfcp2mobile.setEditable(false);
        butsave.setEnabled(false);

        butadd.addActionListener(this);
        butsave.addActionListener(this);
        butback.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == butadd) {
            // Enable all fields
            tfcompname.setEditable(true);
            tfaddress.setEditable(true);
            tfcity.setEditable(true);
            tfcp1name.setEditable(true);
            tfcp1desig.setEditable(true);
            tfcp1email.setEditable(true);
            tfcp1mobile.setEditable(true);
            tfcp2name.setEditable(true);
            tfcp2desig.setEditable(true);
            tfcp2email.setEditable(true);
            tfcp2mobile.setEditable(true);

            // Clear fields
            tfcompname.setText("");
            tfaddress.setText("");
            tfcity.setText("");
            tfcp1name.setText("");
            tfcp1desig.setText("");
            tfcp1email.setText("");
            tfcp1mobile.setText("");
            tfcp2name.setText("");
            tfcp2desig.setText("");
            tfcp2email.setText("");
            tfcp2mobile.setText("");

            // Auto-generate Company ID
            int id = 1;
            File f = new File("Job_Provider_Company_Data.txt");
            if (f.exists() && f.length() > 0) {
                try {
                    BufferedReader br = new BufferedReader(new FileReader(f));
                    String line = "", last = "";
                    while ((line = br.readLine()) != null) {
                        last = line;
                    }
                    br.close();
                    if (!last.equals("")) {
                        String data[] = last.split("\\$");
                        id = Integer.parseInt(data[0]) + 1;
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error reading ID: " + e.getMessage());
                }
            }
            tfcompid.setText(String.valueOf(id));

            butsave.setEnabled(true);

        } else if (ae.getSource() == butsave) {
            try {
                BufferedWriter bw = new BufferedWriter(new FileWriter("Job_Provider_Company_Data.txt", true));
                bw.write(tfcompid.getText() + "$" + tfcompname.getText() + "$" + tfaddress.getText() + "$" + tfcity.getText() + "$"
                        + tfcp1name.getText() + "$" + tfcp1desig.getText() + "$" + tfcp1email.getText() + "$" + tfcp1mobile.getText() + "$"
                        + tfcp2name.getText() + "$" + tfcp2desig.getText() + "$" + tfcp2email.getText() + "$" + tfcp2mobile.getText());
                bw.newLine();
                bw.close();

                JOptionPane.showMessageDialog(this, "Company data saved successfully!");
                butsave.setEnabled(false);

                // Lock fields again
                tfcompname.setEditable(false);
                tfaddress.setEditable(false);
                tfcity.setEditable(false);
                tfcp1name.setEditable(false);
                tfcp1desig.setEditable(false);
                tfcp1email.setEditable(false);
                tfcp1mobile.setEditable(false);
                tfcp2name.setEditable(false);
                tfcp2desig.setEditable(false);
                tfcp2email.setEditable(false);
                tfcp2mobile.setEditable(false);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
            }

        } else if (ae.getSource() == butback) {
            dispose();
            // new Main_Menu(); // uncomment when main menu exists
        }
    }

    public static void main(String args[]) {
        new Job_Provider_Company_Form();
    }
}
