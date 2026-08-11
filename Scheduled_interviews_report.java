import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Scheduled_interviews_report extends JFrame implements ActionListener 
{

    JLabel lbtitle, lbdate;
    JButton butback;
    JTable mytable;

    Scheduled_interviews_report() {
        setSize(1200, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("View Scheduled interviews Information");

        Font f1 = new Font("Arial Black", Font.PLAIN, 28);
        Font f2 = new Font("Arial", Font.BOLD, 16);

        // Count number of records (rows)
        int rows = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader("Scheduled_interviews.txt")) ;
            while (br.readLine() != null) {
                rows++;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error while reading file: " + e.getMessage());
        }

        // Define column headings (now includes City)
        String heading[] = {
            "Interview ID no.", "Interview date",
            "Company ID",
            "Company Name",
            "City",
            "Drive type",
            "Eligible branch names",
            "Applicable Criteria",
            "Offered packege",
            "Approx. Vacancies"
        };
        // Data array (12 columns now)
        String report_data[][] = new String[rows][10];

        try {
        BufferedReader br = new BufferedReader(new FileReader("Scheduled_interviews.txt"));
            String filedata;
            String data[];
            int r= 0;
        String company,company_data[];
            while ((filedata = br.readLine()) != null) {
                 data= filedata.split("\\$");
                        report_data[r][0] = data[0];  
report_data[r][0] = data[0];              
report_data[r][1] = data[1];              
report_data[r][2] = data[2];              
BufferedReader br2 = new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"));
            while ((company = br2.readLine()) != null) {
           company_data= company.split("\\$");
           if(data[2].equals(company_data[0]))
           {
                       report_data[r][3] = company_data[1];              
                       report_data[r][4] = company_data[2];              
                      break;
           }
            }
            br2.close();
report_data[r][5] = data[3];
report_data[r][6] = data[4];
 report_data[r][7] = data[5];
 report_data[r][8] = data[6];
 report_data[r][9] = data[7];
                r++;
            }
     br.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error when loading company data: " + e.getMessage());
        }

        // Create JTable
        mytable = new JTable(report_data, heading);
        mytable.setFont(f2);
        mytable.setRowHeight(25);
        mytable.setEnabled(false);
        JScrollPane jsp = new JScrollPane(mytable);

        // Title and Date
        lbtitle = new JLabel("Scheduled interviews information report", SwingConstants.CENTER);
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
        new Scheduled_interviews_report();
    }
}
