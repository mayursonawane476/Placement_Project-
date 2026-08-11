import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class unplaced_students_report extends JFrame implements ActionListener 
{

    JLabel lbtitle, lbdate;
    JButton butback;
    JTable mytable;

    unplaced_students_report() {
        setSize(1200, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Unplaced students report");

        Font f1 = new Font("Arial Black", Font.PLAIN, 28);
        Font f2 = new Font("Arial", Font.BOLD, 16);

        // Count number of records (rows)
        int rows = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader("Students_registration_data.txt")) ;
            String student,student_data[];
            String shortlisted,shortlisted_data[];
            String placed,placed_data[];
            int check1,check2;
            while((student=br.readLine())!=null)
            {
                student_data=student.split("\\$");
                check1=0;
            BufferedReader br2 = new BufferedReader(new FileReader("Shortlisted_students.txt")) ;
            while ((shortlisted=br2.readLine() )!= null) {
                         shortlisted_data=shortlisted.split("\\$");
                         if(student_data[0].equals(shortlisted_data[2]))
                         {
                            check1=1;
                            break;
                         }
            }
            br2.close();
            if(check1==0)
            {
                check2=0;
                        BufferedReader br3 = new BufferedReader(new FileReader("Selected_students.txt")) ;
            while ((placed=br3.readLine() )!= null) {
                         placed_data=placed.split("\\$");
                         if(student_data[0].equals(placed_data[2]))
                         {
                            check2=1;
                            break;
                         }
            }
            br3.close(); 
            if(check2==0)
            {
                rows++;
            }
            }
        }
        br.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error while reading file: " + e.getMessage());
        }

        // Define column headings (now includes City)
        String heading[] = {
    "Unplaced student's PRN",
    "Registration date",
    "Students name",
    "Branch",
    "Year"
    
        };
        // Data array (12 columns now)
        String report_data[][] = new String[rows][5];

          try {
            int r=0;
            BufferedReader br = new BufferedReader(new FileReader("Students_registration_data.txt")) ;
            String student,student_data[];
            String shortlisted,shortlisted_data[];
            String placed,placed_data[];
            int check1,check2;
            while((student=br.readLine())!=null)
            {
                student_data=student.split("\\$");
                check1=0;
            BufferedReader br2 = new BufferedReader(new FileReader("Shortlisted_students.txt")) ;
            while ((shortlisted=br2.readLine() )!= null) {
                         shortlisted_data=shortlisted.split("\\$");
                         if(student_data[0].equals(shortlisted_data[2]))
                         {
                            check1=1;
                            break;
                         }
            }
            br2.close();
            if(check1==0)
            {
                check2=0;
                        BufferedReader br3 = new BufferedReader(new FileReader("Selected_students.txt")) ;
            while ((placed=br3.readLine() )!= null) {
                         placed_data=placed.split("\\$");
                         if(student_data[0].equals(placed_data[2]))
                         {
                            check2=1;
                            break;
                         }
            }
            br3.close(); 
            if(check2==0)
            {
                report_data[r][0]=student_data[0];
                report_data[r][1]=student_data[1];
                report_data[r][2]=student_data[2];
                report_data[r][3]=student_data[7];
                report_data[r][4]=student_data[8];
                r++;
            }
            }
        }
        br.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error while reading file: " + e.getMessage());
        }

        // Create JTable
        mytable = new JTable(report_data, heading);
        mytable.setFont(f2);
        mytable.setRowHeight(25);
        mytable.setEnabled(false);
        JScrollPane jsp = new JScrollPane(mytable);

        // Title and Date
        lbtitle = new JLabel("Unplaced & unshortlisted students information report", SwingConstants.CENTER);
        lbtitle.setFont(f1);

        Date dt = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM, yyyy");
        String current_date = sdf.format(dt);
        lbdate = new JLabel("Report Date: " + current_date);
        lbdate.setFont(f2);

        // Back button
        butback = new JButton("Back To Menu");
        butback.setFont(f2);
        butback.addActionListener(this);

        // Add components
        add(lbtitle);
        add(lbdate);
        add(jsp);
        add(butback);

        // Set bounds
        lbtitle.setBounds(120, 50, 930, 40);
        lbdate.setBounds(50, 110, 300, 30);
        jsp.setBounds(30, 150, 1120, 550);
        butback.setBounds(880, 720, 200, 35);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        dispose();
        // new Project_Menu(); // Uncomment when menu window is ready
    }

    public static void main(String[] args) {
        new unplaced_students_report();
    }
}
