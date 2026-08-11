import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Students_Course_Report extends JFrame implements ActionListener {

    JLabel lbtitle, lbdate;
    JButton butback;
    JTable mytable;

    Students_Course_Report() {
        setSize(1000, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("View Students Course & Project Details");

        Font f1 = new Font("Arial Black", Font.PLAIN, 24);
        Font f2 = new Font("Arial", Font.BOLD, 14);

        // --- Count number of records ---
        int rows = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("Student_Courses_Data.txt"))) {
            while (br.readLine() != null) {
                rows++;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading course data: " + e.getMessage());
        }

        // --- Define column headings ---
        String heading[] = {
            "Student PRN", "Student Name", "Branch", "Year",
            "Course Title", "Duration", "Key Contents", "Result (%)"
        };

        // --- Data array (avoid IndexOutOfBounds) ---
        String report_data[][] = new String[rows][8];

        try (BufferedReader br = new BufferedReader(new FileReader("Student_Courses_Data.txt"))) {
            String filedata;
            int r = 0;

            while ((filedata = br.readLine()) != null) 
            {
                String[] data = filedata.split("\\$");

                if (data.length < 5) continue; // skip invalid line

                String prn = data[0];
                String courseTitle = data[1];
                String duration = data[2];
                String contents = data[3];
                String result = data[4];

                // Default placeholders
                String studName = "N/A";
                String branch = "N/A";
                String year = "N/A";

                // --- Link PRN with registration file ---
                try (BufferedReader br2 = new BufferedReader(new FileReader("Students_registration_data.txt"))) {
                    String regLine;
                    while ((regLine = br2.readLine()) != null) {
                        String[] regData = regLine.split("\\$");
                        if (regData.length > 8 && prn.equals(regData[0])) {
                            studName = regData[2]; // Student Name
                            branch = regData[7];   // Branch
                            year = regData[8];     // Year
                            break;
                        }
                    }
                } catch (Exception e2) {
                    JOptionPane.showMessageDialog(this, "Error reading registration data: " + e2.getMessage());
                }

                // --- Fill row in report data ---
                report_data[r][0] = prn;
                report_data[r][1] = studName;
                report_data[r][2] = branch;
                report_data[r][3] = year;
                report_data[r][4] = courseTitle;
                report_data[r][5] = duration;
                report_data[r][6] = contents;
                report_data[r][7] = result;

                r++;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading course data: " + e.getMessage());
        }
        

       int i,j;
       String v0,v1,v2,v3,v4,v5,v6,v7;
       for(i=0;i<rows;i++)
       {
    for(j=i+1;j<rows;j++)
    {
      if(Integer.parseInt(report_data[i][0])>Integer.parseInt(report_data[j][0]))
      {
        v0=report_data[i][0];
        v1=report_data[i][1];
        v2=report_data[i][2];
        v3=report_data[i][3];
        v4=report_data[i][4];
        v5=report_data[i][5];
        v6=report_data[i][6];
        v7=report_data[i][7];
        report_data[i][0]=report_data[j][0];
        report_data[i][1]=report_data[j][1];
        report_data[i][2]=report_data[j][2];
        report_data[i][3]=report_data[j][3];
        report_data[i][4]=report_data[j][4];
        report_data[i][5]=report_data[j][5];
        report_data[i][6]=report_data[j][6];
        report_data[i][7]=report_data[j][7];
        report_data[j][0]=v0;
        report_data[j][1]=v1;
        report_data[j][2]=v2;
        report_data[j][3]=v3;
        report_data[j][4]=v4;
        report_data[j][5]=v5;
        report_data[j][6]=v6;
        report_data[j][7]=v7;

      }  
    }
       }


      if(rows>=2)
      {
        for(i=0;i<rows;i++)
        {
            for(j=i+1;j<rows;j++)
            {
            if(report_data[i][0].equals(report_data[j][0]))
            {
                report_data[j][0]="";
                report_data[j][1]="";
                report_data[j][2]="";
                report_data[j][3]="";

            }
            else{
                break;
            }
        }
        }
      }

        // --- Create JTable ---
        mytable = new JTable(report_data, heading);
        mytable.setFont(f2);
        mytable.setRowHeight(25);
        mytable.setEnabled(false);
        JScrollPane jsp = new JScrollPane(mytable);

        // --- Title and Date ---
        lbtitle = new JLabel("Students Certified Courses & Projects Completed Report", SwingConstants.CENTER);
        lbtitle.setFont(f1);

        Date dt = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM, yyyy");
        lbdate = new JLabel("Report Date: " + sdf.format(dt));
        lbdate.setFont(f2);

        // --- Back Button ---
        butback = new JButton("Back To Menu");
        butback.setFont(f2);
        butback.addActionListener(this);

        // --- Add components ---
        add(lbtitle);
        add(lbdate);
        add(jsp);
        add(butback);

        // --- Set bounds ---
        lbtitle.setBounds(50, 40, 900, 40);
        lbdate.setBounds(50, 100, 300, 30);
        jsp.setBounds(30, 140, 940, 570);
        butback.setBounds(760, 720, 200, 35);

        getContentPane().setBackground(new Color(255, 204, 204)); // light pink
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        dispose();
        // new Project_Menu(); // Uncomment if your main menu exists
    }

    public static void main(String[] args) {
        new Students_Course_Report();
    }
}
