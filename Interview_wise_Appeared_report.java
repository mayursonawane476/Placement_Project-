import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Interview_wise_Appeared_report extends JFrame implements ActionListener 
{

    JLabel lbtitle, lbdate,lbinterview_idno,lbinterview_date,lbcompany_idno,lbcompany_name;   

    JButton butback;
    JTable mytable;

    Interview_wise_Appeared_report(String iid, String idate, String idt, String cid, String cname, String city) {
        setSize(1200, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Appeared students information");

        Font f1 = new Font("Arial Black", Font.PLAIN, 28);
        Font f2 = new Font("Arial", Font.BOLD, 16);

        // Count number of records (rows)
        int rows = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader("Interview_appeared_students.txt")) ;
            String interview,interview_data[];
            while ((interview=br.readLine()) != null) {
                interview_data=interview.split("\\$");
                if(interview_data[0].equals(iid))
                {
             rows++;
                }
            }
            br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error while reading file: " + e.getMessage());
        }

        // Define column headings (now includes City)
        String heading[] = {
    "Appeared student's PRN",
    "Students name",
    "Branch",
    "Year",
         
            "Appeared date",
            "Round title",
            "Student's Peformance",
            "Qualify Status"    
        };
        // Data array (12 columns now)
        String report_data[][] = new String[rows][8];

        try {
        BufferedReader br = new BufferedReader(new FileReader("Interview_appeared_students.txt"));
            String filedata,data[];
            int r= 0;

        String student,student_data[];
        String interview,interview_data[];

            while ((filedata = br.readLine()) != null) {
                 data= filedata.split("\\$");
                 if(data[0].equals(iid))
                 {

                 
                    report_data[r][0] = data[2];               

       
BufferedReader br2 = new BufferedReader(new FileReader("Students_registration_data.txt"));
            while ((student = br2.readLine()) != null) {
            student_data= student.split("\\$");
            if(data[2].equals(student_data[0]))
            {
                       report_data[r][1] = student_data[2];              
                       report_data[r][2] = student_data[7];              
                       report_data[r][3] = student_data[8];              
                                   
                       break;
            }
            }
            br2.close();
       

report_data[r][4] = data[3];

report_data[r][5] = data[4];
report_data[r][6] = data[5];
report_data[r][7] = data[6];

                r++;
                                     
        }
            }

     br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error while loading shortlisted student's data: " + e.getMessage());
        }

        // Create JTable
        mytable = new JTable(report_data, heading);
        mytable.setFont(f2);
        mytable.setRowHeight(25);
        mytable.setEnabled(false);
        JScrollPane jsp = new JScrollPane(mytable);

        // Title and Date
        lbtitle = new JLabel("Interview wise appeared Students performance Report", SwingConstants.CENTER);
        lbtitle.setFont(f1);

        Date dt = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM, yyyy");
        String current_date = sdf.format(dt);
        lbdate = new JLabel("Report Date: " + current_date);
        lbinterview_idno = new JLabel("Interview ID No.: "+iid);
        lbinterview_date = new JLabel("Interview date: "+idate+" "+"Drive type: "+idt);
        lbinterview_date = new JLabel("Interview date: "+idate+" "+"Drive type: "+idt);
        lbcompany_idno = new JLabel("Company ID no.: "+cid);
        lbcompany_name = new JLabel("Company name: "+cname+" "+"City :"+city);
                lbdate.setFont(f2);
                lbinterview_idno.setFont(f2);
                lbinterview_date.setFont(f2);
                lbcompany_idno.setFont(f2);
                lbcompany_name.setFont(f2);


        // Back button
        butback = new JButton("Back To Menu");
        butback.setFont(f2);
        butback.addActionListener(this);

        // Add components
        add(lbtitle);
        add(lbdate);
        add(jsp);
        add(lbinterview_idno);
        add(lbinterview_date);
        add(lbcompany_idno);
        add(lbcompany_name);
        add(butback);

        // Set bounds
        lbtitle.setBounds(120, 50, 930, 40);
        
        lbinterview_idno.setBounds(50, 110, 300, 30);
        lbinterview_date.setBounds(50, 145 , 500, 30);
        lbcompany_idno.setBounds(50, 180, 300, 30);
        lbcompany_name.setBounds(50, 215, 600, 30);
        lbdate.setBounds(50, 275, 300, 30);
        jsp.setBounds(30, 325, 1120, 375);
        butback.setBounds(880, 720, 200, 35);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        dispose();
        // new Project_Menu(); // Uncomment when menu window is ready
    }

    public static void main(String[] args) {
        new Interview_wise_Appeared_report("1","01/12/2025","onCampus","11","Ascenture India ltd","Pune");
    }
}
