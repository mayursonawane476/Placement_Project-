import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class read_interview extends JFrame implements ActionListener,ItemListener
{
  
JLabel lbtitle1,lbtitle2,lbinterview_idno,lbinterview_date,lbdrive_type,lbcompany_idno,lbcompany_name,lbcompany_city;

JTextField tfinterview_idno,tfinterview_date,tfdrive_type,tfcompany_idno,tfcompany_name,tfcompany_city;

JButton butreport,butback,butvalidate_interview;
  JComboBox<String> jcbinterview;
String rep2="";
  read_interview(String rep)
  {
    rep2=rep;
    setSize(1050,600);
    setLayout(null);
    setTitle("Reading interview id number");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(Color.GRAY);
       
   Font f1=new Font("arial black",Font.PLAIN,  30);  
   Font f2=new Font("arial",Font.BOLD,18);         
   Font f3=new Font("times new roman",Font.BOLD,14);         
  
  lbtitle1=new JLabel("Reading interview Id number to produce");
  if(rep.equals("jmi39"))
  lbtitle2=new JLabel("Interview/company wise Shortlisted students report");
  else if(rep.equals("jmi310"))
    lbtitle2=new JLabel("Interview/Company wise Placed students report");
    else
      lbtitle2=new JLabel("Interview wise Appeared Student performance report");

  lbinterview_idno=new JLabel("Scheduled Interview's ID no.");
  lbinterview_date=new JLabel("Scheduled Interview Date");
  lbcompany_idno=new JLabel("Job Provider Company's ID no.");
  lbcompany_name=new JLabel("Name of Company");
  lbcompany_city=new JLabel("Company City");
  lbdrive_type=new JLabel("Drive (interview) Type");

    



 



  tfinterview_idno=new JTextField();
  tfinterview_date=new JTextField();
  tfcompany_idno=new JTextField();
  tfcompany_name=new JTextField();
  tfcompany_city=new JTextField();
  tfdrive_type=new JTextField();



 
   
   
 

   



 jcbinterview= new JComboBox<String>();


   butback=new JButton("Back to Menu");
   butreport=new JButton("Produce the Report");
   butvalidate_interview=new JButton("Validate");

butback.addActionListener(this);
butreport.addActionListener(this);
butvalidate_interview.addActionListener(this);


lbtitle1.setFont(f1);
lbtitle2.setFont(f1);
lbinterview_idno.setFont(f2);
lbinterview_date.setFont(f2);
lbcompany_idno.setFont(f2);
lbcompany_name.setFont(f2);
lbcompany_city.setFont(f2);
lbdrive_type.setFont(f2);










jcbinterview.setFont(f3);


tfinterview_idno.setFont(f3);
tfinterview_date.setFont(f3);
tfcompany_idno.setFont(f3);
tfcompany_name.setFont(f3);
tfcompany_city.setFont(f3);
tfdrive_type.setFont(f3);





butback.setFont(f3);
butreport.setFont(f3);
butvalidate_interview.setFont(f3);

add(lbtitle1);
add(lbtitle2);
add(lbinterview_idno);
add(tfinterview_idno);
add(lbinterview_date);
add(tfinterview_date);
add(lbdrive_type);
add(tfdrive_type);
add(lbcompany_idno);
add(tfcompany_idno);
add(lbcompany_name);
add(tfcompany_name);
add(lbcompany_city);
add(tfcompany_city);
add(butvalidate_interview);
add(jcbinterview);


add(butreport);
add(butback);


lbtitle1.setBounds(190,50,700,40);
lbtitle2.setBounds(130,110,800,40);
lbinterview_idno.setBounds(40,250,260,25);
tfinterview_idno.setBounds(320,250,150,25);
butvalidate_interview.setBounds(500,250,150,25);
jcbinterview.setBounds(680,250,400,25);
lbinterview_date.setBounds(70,285,250,25);
tfinterview_date.setBounds(320,285,200,25);
lbdrive_type.setBounds(600,285,200,25);
tfdrive_type.setBounds(830,285,150,25);
lbcompany_idno.setBounds(20,320,280,25);
tfcompany_idno.setBounds(320,320,150,25);
lbcompany_name.setBounds(70,355,230,25);
tfcompany_name.setBounds(320,355,500,25);
lbcompany_city.setBounds(70,390,230,25);
tfcompany_city.setBounds(320,390,250,25);






butreport.setBounds(300,500,200,30);
butback.setBounds(550,500,200,30);

  setVisible(true);



tfinterview_idno.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfinterview_idno.getText().length()>=4)
    ke.consume();
    if(ke.getKeyChar()>='0' && ke.getKeyChar()<='9')
    return;
    else 
    ke.consume();
   }
  }
);
  


tfinterview_date.setEditable(false);
tfdrive_type.setEditable(false);
tfcompany_idno.setEditable(false);
tfcompany_name.setEditable(false);
tfcompany_city.setEditable(false);


            try
             {
          File myfile=new File("Scheduled_interviews.txt");
           if(myfile.length()>0)
                   {
                    BufferedReader br=new BufferedReader(new FileReader("Scheduled_interviews.txt"));
                        String interview,interview_data[],interview_item="";
                 
                  while((interview=br.readLine())!=null){
interview_data=interview.split("\\$");
                 

interview_item=interview_data[0]+"$"+interview_data[1]+"$"+interview_data[3]+"$"+interview_data[2];
BufferedReader br2=new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"));
                      

                        String company,company_data[],company_item="";
                  while((company=br2.readLine())!=null){           
company_data=company.split("\\$");
if(interview_data[2].equals(company_data[0]))
{
interview_item=interview_item+"$"+company_data[1]+"$"+company_data[3];
break;
}
 }
 br2.close();
jcbinterview.addItem(interview_item);
}
br.close();
jcbinterview.addItemListener(this);
   }
   else{
JOptionPane.showMessageDialog(this,"No interviews are scheduled so cannot add appeared students data");
   }
       }catch(Exception e)
       {}
  }
  public void itemStateChanged(ItemEvent ie)
  {
   
    if(ie.getSource()==jcbinterview) 
{
  String interview_item=(String)jcbinterview.getSelectedItem();
  String interview_data[]=interview_item.split("\\$");
  tfinterview_idno.setText(interview_data[0]);
  tfinterview_date.setText(interview_data[1]);
  tfdrive_type.setText(interview_data[2]);
  tfcompany_idno.setText(interview_data[3]);
  tfcompany_name.setText(interview_data[4]);
  tfcompany_city.setText(interview_data[5]);
}
  }

  public void actionPerformed(ActionEvent ae)
  {
  
     if(ae.getSource()==butreport)
    {
      
         if(tfinterview_idno.getText().length()==0){
          tfinterview_idno.requestFocus();
         JOptionPane.showMessageDialog(this, "Interview ID number should not be empty"); 
         }
         else if(tfinterview_date.getText().length()==0 || tfdrive_type.getText().length()==0 || tfcompany_idno.getText().length()==0 || tfcompany_name.getText().length()==0 || tfcompany_city.getText().length()==0 )
         {
            JOptionPane.showMessageDialog(this,"Interview id number is not validate, please vaidate");
         }
         
         else{
            dispose();
            if(rep2.equals("jmi39"))
            new Interview_wise_shortlisted_report(tfinterview_idno.getText(),tfinterview_date.getText(), tfdrive_type.getText(), tfcompany_idno.getText(), tfcompany_name.getText(), tfcompany_city.getText());
            else if(rep2.equals("jmi310"))
            new Interview_wisw_placed_report(tfinterview_idno.getText(),tfinterview_date.getText(), tfdrive_type.getText(), tfcompany_idno.getText(), tfcompany_name.getText(), tfcompany_city.getText());
            else
            new Interview_wise_Appeared_report(tfinterview_idno.getText(),tfinterview_date.getText(), tfdrive_type.getText(), tfcompany_idno.getText(), tfcompany_name.getText(), tfcompany_city.getText());
            
         }         
    }
    else if(ae.getSource()==butback)
    {
      dispose();
    }
    else if(ae.getSource()==butvalidate_interview)
      {
       if(tfinterview_idno.getText().length()>0)
       {
       int chk=0;
       try{
       BufferedReader br=new BufferedReader(new FileReader("Scheduled_interviews.txt"));  
       String interview,interview_data[];
       while((interview=br.readLine())!=null)
       {
       interview_data=interview.split("\\$");
        if(tfinterview_idno.getText().equals(interview_data[0]))
        {
             tfinterview_date.setText(interview_data[1]);
             tfdrive_type.setText(interview_data[3]);
             tfcompany_idno.setText(interview_data[2]);


             BufferedReader br2=new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"));
                        String company,company_data[];
                  while((company=br2.readLine())!=null){           
              company_data=company.split("\\$");
             if(interview_data[2].equals(company_data[0]))
              {
                tfcompany_name.setText(company_data[1]);
          tfcompany_city.setText(company_data[3]);

                break;
                  }
                  }
                    br2.close();
          chk=1;
          break;
        }
       }
       br.close();
       if(chk==0)
       {
        JOptionPane.showMessageDialog(this, "Invalid interview  Id number Please enter correct id number");
       }
       }catch(IOException e)
       {}
      }
      

      }
        }  

  public static void main(String args[])
  {
    new read_interview("jmi36");
  }
}
