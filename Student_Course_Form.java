import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Student_Course_Form extends JFrame implements ActionListener, ItemListener {

    JLabel lbtitle, lbprn, lbcoursetitle, lbduration, lbcontents, lbresult, 
           lbstudname, lbbranch, lbyear;
    JTextField tfprn, tfcoursetitle, tfduration, tfcontents, tfresult, 
               tfstudname, tfbranch, tfyear;
    JButton butadd, butsave, butback, butvalidate;
    JComboBox jcbprn;

    Student_Course_Form() {
        setTitle("Registered Student's: Additional Courses Done and Projects Completed");
        setSize(1000, 700);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 153, 153)); // light reddish

        Font f1 = new Font("Arial Black", Font.PLAIN, 24);
        Font f2 = new Font("Arial", Font.BOLD, 18);

        // Labels
        lbtitle = new JLabel("Registered Student's: Additional Courses and Projects");
        lbprn = new JLabel("Student's PRN:");
        lbstudname = new JLabel("Student's Name:");
        lbbranch = new JLabel("Branch:");
        lbyear = new JLabel("Year:");
        lbcoursetitle = new JLabel("Course Title:");
        lbduration = new JLabel("Course Duration:");
        lbcontents = new JLabel("Highlighted Key Contents:");
        lbresult = new JLabel("Result in %:");

        // TextFields
        tfprn = new JTextField();
        tfstudname = new JTextField();
        tfbranch = new JTextField();
        tfyear = new JTextField();
        tfcoursetitle = new JTextField();
        tfduration = new JTextField();
        tfcontents = new JTextField();
        tfresult = new JTextField();

        // ComboBox
        jcbprn = new JComboBox();

        // Buttons
        butadd = new JButton("Add New Record");
        butsave = new JButton("Save Course Data");
        butback = new JButton("Back to Menu");
        butvalidate = new JButton("Validate");

        // Font settings
        lbtitle.setFont(f1);
        lbprn.setFont(f2);
        lbstudname.setFont(f2);
        lbbranch.setFont(f2);
        lbyear.setFont(f2);
        lbcoursetitle.setFont(f2);
        lbduration.setFont(f2);
        lbcontents.setFont(f2);
        lbresult.setFont(f2);

        butadd.setFont(f2);
        butsave.setFont(f2);
        butback.setFont(f2);
        butvalidate.setFont(f2);

        // Add components
        add(lbtitle);
        add(lbprn);
        add(lbstudname);
        add(lbbranch);
        add(lbyear);
        add(lbcoursetitle);
        add(lbduration);
        add(lbcontents);
        add(lbresult);

        add(tfprn);
        add(tfstudname);
        add(tfbranch);
        add(tfyear);
        add(tfcoursetitle);
        add(tfduration);
        add(tfcontents);
        add(tfresult);
        add(jcbprn);

        add(butadd);
        add(butsave);
        add(butback);
        add(butvalidate);

        // Layout
        lbtitle.setBounds(100, 60, 850, 60);

        lbprn.setBounds(100, 200, 200, 30);
        tfprn.setBounds(300, 200, 150, 30);
        butvalidate.setBounds(470, 200, 150, 30);
        jcbprn.setBounds(630, 200, 200, 30);

        lbstudname.setBounds(100, 240, 200, 30);
        tfstudname.setBounds(300, 240, 500, 30);

        lbbranch.setBounds(100, 280, 200, 30);
        tfbranch.setBounds(300, 280, 200, 30);
        lbyear.setBounds(550, 280, 100, 30);
        tfyear.setBounds(630, 280, 170, 30);

        lbcoursetitle.setBounds(100, 350, 200, 30);
        tfcoursetitle.setBounds(300, 350, 500, 30);

        lbduration.setBounds(100, 400, 200, 30);
        tfduration.setBounds(300, 400, 300, 30);

        lbresult.setBounds(100, 450, 250, 30);
        tfresult.setBounds(300, 450, 150, 30);

        lbcontents.setBounds(100, 500, 250, 30);
        tfcontents.setBounds(350, 500, 500, 30);

        butadd.setBounds(200, 600, 200, 40);
        butsave.setBounds(420, 600, 220, 40);
        butback.setBounds(660, 600, 180, 40);

        // Initial states
        tfprn.setEditable(false);
        tfstudname.setEditable(false);
        tfbranch.setEditable(false);
        tfyear.setEditable(false);
        tfcoursetitle.setEditable(false);
        tfduration.setEditable(false);
        tfcontents.setEditable(false);
        tfresult.setEditable(false);
        butsave.setEnabled(false);
        butvalidate.setEnabled(false);
        jcbprn.setEnabled(false);

        // Action Listeners
        butadd.addActionListener(this);
        butsave.addActionListener(this);
        butback.addActionListener(this);
        butvalidate.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent ie) {
        if (ie.getSource() == jcbprn && ie.getStateChange() == ItemEvent.SELECTED) {
            String studitem = (String) jcbprn.getSelectedItem();
            String studdata[] = studitem.split("\\$");
            tfprn.setText(studdata[0]);
            tfstudname.setText(studdata[2]);
            tfbranch.setText(studdata[7]);
            tfyear.setText(studdata[8]);
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == butadd) {
            // Enable fields
            tfprn.setEditable(true);
            butsave.setEnabled(true);
            butvalidate.setEnabled(true);
            jcbprn.setEnabled(true);

            tfcoursetitle.setEditable(true);
            tfduration.setEditable(true);
            tfcontents.setEditable(true);
            tfresult.setEditable(true);

            // Reset
            tfprn.setText("");
            tfstudname.setText("");
            tfbranch.setText("");
            tfyear.setText("");
            tfcoursetitle.setText("");
            tfduration.setText("");
            tfresult.setText("");
            tfcontents.setText("");
            
            // Load student data into ComboBox
            jcbprn.removeAllItems();
            try {
                File myfile = new File("Students_registration_data.txt");
                if (myfile.exists() && myfile.length() > 0) {
                    BufferedReader br = new BufferedReader(new FileReader(myfile));
                    String stud, studdata[], studitem;
                    while ((stud = br.readLine()) != null) {
                        studdata = stud.split("\\$");
                        if (studdata.length >= 9) {
                            studitem = studdata[0] + "$" + studdata[2] + "$" + studdata[7] + "$" + studdata[8];
                            jcbprn.addItem(studitem);
                        }
                    }
                    br.close();
                    jcbprn.addItemListener(this);
                } else {
                    JOptionPane.showMessageDialog(this, "No registered students found!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error loading student data: " + e.getMessage());
            }
            tfprn.requestFocus();

        } else if (ae.getSource() == butsave) {
            if (tfprn.getText().length() == 0 ) {
                tfprn.requestFocus();
                JOptionPane.showMessageDialog(this, "Please enter Student's PRN");
            }
            else if(tfstudname.getText().length()==0 || tfbranch.getText().length()==0 || tfyear.getText().length()==0)
    { 
     tfprn.requestFocus();
      JOptionPane.showMessageDialog(this,"Students PRN is not validate, please validate students PRN");
    } else if (tfcoursetitle.getText().length() == 0) {
        tfcoursetitle.requestFocus();
                JOptionPane.showMessageDialog(this, "Please enter Course Title");
            } else if (tfduration.getText().length() == 0) {
                JOptionPane.showMessageDialog(this, "Please enter Course Duration");
            } else if (tfcontents.getText().length() == 0) {
                JOptionPane.showMessageDialog(this, "Please enter Key Contents");
            } else if (tfresult.getText().length() == 0) {
                JOptionPane.showMessageDialog(this, "Please enter Result in %");
            } 
            else {
                try {
                    String data = tfprn.getText() + "$" + tfcoursetitle.getText() + "$" + 
                                  tfduration.getText() + "$" + tfresult.getText()+ "$" + tfcontents.getText() ;

                    BufferedWriter bw = new BufferedWriter(new FileWriter("Student_Courses_Data.txt", true));
                    bw.write(data);
                    bw.newLine();
                    bw.close();

                    JOptionPane.showMessageDialog(this, "Course data saved successfully!");
                    butsave.setEnabled(false);
                    butvalidate.setEnabled(false);
                    jcbprn.setEnabled(false);
                            tfprn.setEditable(false);
        tfstudname.setEditable(false);
        tfbranch.setEditable(false);
        tfyear.setEditable(false);
        tfcoursetitle.setEditable(false);
        tfduration.setEditable(false);
        tfcontents.setEditable(false);
        tfresult.setEditable(false);
    
     
     
                    

                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
                }
            }
        } else if (ae.getSource() == butvalidate) {
            if (tfprn.getText().length() > 0) {
                int chk = 0;
                try {
                    BufferedReader br = new BufferedReader(new FileReader("Students_registration_data.txt"));
                    String stud, studdata[];
                    while ((stud = br.readLine()) != null) {
                        studdata = stud.split("\\$");
                        if (studdata[0].equals(tfprn.getText())) {
                            tfstudname.setText(studdata[2]);
                            tfbranch.setText(studdata[7]);
                            tfyear.setText(studdata[8]);
                            chk = 1;
                            break;
                        }
                    }
                    br.close();
                    if (chk == 0) {
                        JOptionPane.showMessageDialog(this, "Invalid PRN! Please enter a registered PRN.");
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error during validation: " + e.getMessage());
                }
            }
            butvalidate.setEnabled(false);
        } else if (ae.getSource() == butback) {
            dispose();
        }
    }

    public static void main(String args[]) {
        new Student_Course_Form();
    }
}
