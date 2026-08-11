import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Job_Provider_Company_Report extends JFrame implements ActionListener {

    JLabel lbtitle, lbdate;
    JButton butback;
    JTable mytable;

    Job_Provider_Company_Report() {
        setSize(1200, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("View Associated Job Provider Company Details");

        Font f1 = new Font("Arial Black", Font.PLAIN, 28);
        Font f2 = new Font("Arial", Font.BOLD, 16);

        // Count number of records (rows)
        int rows = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"))) {
            while (br.readLine() != null) {
                rows++;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
        }

        // Define column headings (now includes City)
        String heading[] = {
            "Company ID",
            "Company Name",
            "Office Address",
            "City",
            "Contact Person 1 (Name)",
            "Designation",
            "Email",
            "Mobile No",
            "Contact Person 2 (Name)",
            "Designation",
            "Email",
            "Mobile No"
        };

        // Data array (12 columns now)
        String report_data[][] = new String[rows][12];

        try (BufferedReader br = new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"))) {
            String filedata;
            int r = 0;

            while ((filedata = br.readLine()) != null) {
                String[] data = filedata.split("\\$");

                for (int c = 0; c < 12; c++) {
                    if (c < data.length)
                        report_data[r][c] = data[c];
                    else
                        report_data[r][c] = "";
                }
                r++;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading company data: " + e.getMessage());
        }

        // Create JTable
        mytable = new JTable(report_data, heading);
        mytable.setFont(f2);
        mytable.setRowHeight(25);
        mytable.setEnabled(false);
        JScrollPane jsp = new JScrollPane(mytable);

        // Title and Date
        lbtitle = new JLabel("Associated Job Provider Companies Information Report", SwingConstants.CENTER);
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
        new Job_Provider_Company_Report();
    }
}
