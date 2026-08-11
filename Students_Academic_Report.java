import javax.swing.*;
import java.awt.Font;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.awt.event.*;
import java.io.*;
public class Students_Academic_Report extends JFrame implements ActionListener
{
    JLabel lbtitle,lbdate;
    JButton butback;
    JTable mytable;
    Students_Academic_Report()
    {
    setSize(1000,800);
    setLayout(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setTitle("View Students Academic Result");
       

  Font f1=new Font("arial black",Font.PLAIN,  30); 


  int rows=0;
  try
  {
   BufferedReader br=new BufferedReader(new FileReader("Academics_results.txt"));
    String filedata;
    while((filedata=br.readLine())!=null)
    {
        rows++;
    }
br.close();
  }catch(Exception e){}

  String report_data[][]=new String[rows][15];
  String heading[]={"Student PRN","Student name","Branch","Year","SSC Marks","HSC Marks","Sem 1 CGPA","Sem 2 CGPA","Sem 3 CGPA","Sem 4 CGPA","Sem 5 CGPA","Sem 6 CGPA","Sem 7 CGPA","Sem 8 CGPA","Active Backlogs"};
    try
  {
   BufferedReader br=new BufferedReader(new FileReader("Academics_results.txt"));
    String filedata,data[];
    int r=0,c;
    while((filedata=br.readLine())!=null)
    {
      data=filedata.split("\\$");
      report_data[r][0]=data[0];
     // ----------------------------------------------------------
        BufferedReader br2=new BufferedReader(new FileReader("Students_registration_data.txt"));
    String filedata2,data2[];
    while((filedata2=br2.readLine())!=null)
    {
      data2=filedata2.split("\\$");
    if(data[0].equals(data2[0]))
    {
        report_data[r][1]=data2[2];
        report_data[r][2]=data2[7];
        report_data[r][3]=data2[8];
      break;
    }
    }
  br2.close();
   //   -----------------------------------------------------------
      for(c=4;c<15;c++){
        report_data[r][c]=data[c-3];
      }
      r++;
    }
  br.close();
  }catch(Exception e){}
  mytable=new JTable(report_data,heading);
  JScrollPane jsp=new JScrollPane(mytable);

 

   
     lbtitle=new JLabel("Students Academic result information");
     Date dt=new Date();
     SimpleDateFormat sdf=new SimpleDateFormat("dd MMMM, yyyy ");
     String current_date=sdf.format(dt);
     lbdate=new JLabel("Report Date: "+current_date);
     
    
     lbtitle.setFont(f1);
    
     butback=new JButton("Back To Menu");
     butback.addActionListener(this);
    add(lbtitle);
    add(lbdate);
    add(butback);
    add(jsp);
    lbtitle.setBounds(100,75,800,35);
    lbdate.setBounds(10,150,200,20);
    jsp.setBounds(10,180,980,700);
     butback.setBounds(770,840,200,30);
   

     mytable.setEnabled(false);
    
     setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
    dispose();
    }
    public static void main(String[] args) {
      new Students_Academic_Report();
    }
}
