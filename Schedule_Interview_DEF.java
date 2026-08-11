import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Schedule_Interview_DEF extends JFrame implements ActionListener,ItemListener
{
  
JLabel lbtitle,lbinterview_idno,lbinterview_date,lbcompany_idno,lbcompany_name,lbcompany_city,lbdrive_type,lbbranches,lbcriteria,lbpackage,lbvaccancies,lbadditional_info;
JTextField tfinterview_idno,tfinterview_date,tfcompany_idno,tfcompany_name,tfcompany_city,tfbranches,tfcriteria,tfpackage,tfvaccancies,tfadditional_info;
ButtonGroup bgdrive_type;
JRadioButton rboncampus,rboffcampus,rbonline;
JButton butadd,butsave,butback,butvalidate;
  JComboBox jcbcompany;
  Schedule_Interview_DEF()
  {
    setSize(1250,800);
    setLayout(null);
    setTitle("Scheduling the campus interviews");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(Color.GRAY);
       
   Font f1=new Font("arial black",Font.PLAIN,  30);  
   Font f2=new Font("arial",Font.BOLD,18);         
   Font f3=new Font("times new roman",Font.BOLD,14);         
  
  lbtitle=new JLabel("Scheduled of Company Interview for Campus Placement");
  lbinterview_idno=new JLabel("Scheduled Interview's ID no.");
  lbinterview_date=new JLabel("Scheduled Interview Date");
  lbcompany_idno=new JLabel("Job Provider Company's ID no.");
  lbcompany_name=new JLabel("Name of Company");
  lbcompany_city=new JLabel("City");
  lbdrive_type=new JLabel("Drive (interview) Type");
  lbbranches=new JLabel("Eligible Branch Names");
  lbcriteria=new JLabel("Applicable Criteria");
  lbpackage=new JLabel("Offered Package (in LPA)");
  lbvaccancies=new JLabel("Approx. no. of Vaccancies ");
  lbadditional_info=new JLabel("Any, Additional information");



  jcbcompany=new JComboBox(); 



  tfinterview_idno=new JTextField();
  tfinterview_date=new JTextField();
  tfcompany_idno=new JTextField();
  tfcompany_name=new JTextField();
  tfcompany_city=new JTextField();
  tfbranches=new JTextField();
  tfcriteria=new JTextField();
  tfpackage=new JTextField();
  tfvaccancies=new JTextField();
  tfadditional_info=new JTextField();
 
  bgdrive_type =new ButtonGroup(); 
  rboncampus=new JRadioButton("ONCampus") ;  
   rboffcampus=new JRadioButton("OffCampus");   
   rbonline=new JRadioButton("Online");   
   
   bgdrive_type.add(rboncampus);
   bgdrive_type.add(rboffcampus);
   bgdrive_type.add(rbonline);
   



 jcbcompany = new JComboBox();

   butadd=new JButton("Add new Schedule");
   butsave=new JButton("Save Schedule Data ");
   butback=new JButton("Back to Menu");
   butvalidate=new JButton("Validate");
butadd.addActionListener(this);
butsave.addActionListener(this);
butback.addActionListener(this);
butvalidate.addActionListener(this);

lbtitle.setFont(f1);
lbinterview_idno.setFont(f2);
lbinterview_date.setFont(f2);
lbcompany_idno.setFont(f2);
lbcompany_name.setFont(f2);
lbcompany_city.setFont(f2);
lbdrive_type.setFont(f2);
lbbranches.setFont(f2);
lbcriteria.setFont(f2);
lbpackage.setFont(f2);
lbvaccancies.setFont(f2);
lbadditional_info.setFont(f2);


rboncampus.setFont(f3);
rboffcampus.setFont(f3);
rbonline.setFont(f3);


jcbcompany.setFont(f3);

tfinterview_idno.setFont(f3);
tfinterview_date.setFont(f3);
tfcompany_idno.setFont(f3);
tfcompany_name.setFont(f3);
tfcompany_city.setFont(f3);
tfbranches.setFont(f3);
tfcriteria.setFont(f3);
tfpackage.setFont(f3);
tfvaccancies.setFont(f3);
tfadditional_info.setFont(f3);

butadd.setFont(f3);
butsave.setFont(f3);
butback.setFont(f3);
butvalidate.setFont(f3);

add(lbtitle);
add(lbinterview_idno);
add(tfinterview_idno);
add(lbinterview_date);
add(tfinterview_date);
add(lbcompany_idno);
add(tfcompany_idno);
add(butvalidate);
add(jcbcompany);
add(lbcompany_name);
add(tfcompany_name);
add(lbcompany_city);
add(tfcompany_city);
add(lbdrive_type);
add(rboncampus);
add(rboffcampus);
add(rbonline);
add(lbbranches);
add(tfbranches);
add(lbcriteria);
add(tfcriteria);
add(lbpackage);
add(tfpackage);
add(lbvaccancies);
add(tfvaccancies);
add(lbadditional_info);
add(tfadditional_info);
add(butadd);
add(butsave);
add(butback);


lbtitle.setBounds(125,50,950,40);
lbinterview_idno.setBounds(40,200,260,25);
tfinterview_idno.setBounds(320,200,150,25);
lbinterview_date.setBounds(600,200,250,25);
tfinterview_date.setBounds(870,200,200,25);
lbcompany_idno.setBounds(20,260,280,25);
tfcompany_idno.setBounds(320,260,150,25);
butvalidate.setBounds(500,260,150,25);
jcbcompany.setBounds(680,260,300,25);
lbcompany_name.setBounds(70,295,230,25);
tfcompany_name.setBounds(320,295,500,25);
lbcompany_city.setBounds(70,330,230,25);
tfcompany_city.setBounds(320,330,250,25);
lbdrive_type.setBounds(70,390,230,25);
rboncampus.setBounds(320,390,150,25);
rboffcampus.setBounds(490,390,150,25);
rbonline.setBounds(660,390,150,25);
lbbranches.setBounds(70,440,230,25);
tfbranches.setBounds(320,440,500,25);
lbcriteria.setBounds(70,490,230,25);
tfcriteria.setBounds(320,490,300,25);
lbpackage.setBounds(70,540,230,25);
tfpackage.setBounds(320,540,150,25);
lbvaccancies.setBounds(600,540,230,25);
tfvaccancies.setBounds(870,540,150,25);
lbadditional_info.setBounds(40,590,260,25);
tfadditional_info.setBounds(320,590,500,25);
butadd.setBounds(350,700,150,30);
butsave.setBounds(528,700,180,30);
butback.setBounds(750,700,180,30);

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
tfinterview_date.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfinterview_date.getText().length()>=10)
    ke.consume();
    }
  }
);

tfcompany_idno.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfcompany_idno.getText().length()>=4)
    ke.consume();
    if(ke.getKeyChar()>='0' && ke.getKeyChar()<='9')
    return;
    else 
    ke.consume();
   }
  }
);
tfbranches.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfbranches.getText().length()>=40)
    ke.consume();
    else
    return;
    }
  }
);
tfcriteria.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfcriteria.getText().length()>=20)
    ke.consume();
    else
    return;
    }
  }
);
tfpackage.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfpackage.getText().length()>=5)
    ke.consume();
    if(ke.getKeyChar()>='0' && ke.getKeyChar()<='9' || ke.getKeyChar()=='.')
    return;
    else 
    ke.consume();
   }
  }
);
tfvaccancies.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfvaccancies.getText().length()>=3)
    ke.consume();
    if(ke.getKeyChar()>='0' && ke.getKeyChar()<='9')
    return;
    else 
    ke.consume();
   }
  }
);
tfadditional_info.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfadditional_info.getText().length()>=40)
    ke.consume();
    }
  }
);
  

tfinterview_idno.setEditable(false);
tfinterview_date.setEditable(false);
tfcompany_idno.setEditable(false);
tfcompany_name.setEditable(false);
tfcompany_city.setEditable(false);
tfbranches.setEditable(false);
tfcriteria.setEditable(false);
tfpackage.setEditable(false);
tfvaccancies.setEditable(false);
tfadditional_info.setEditable(false);

rboncampus.setEnabled(false);
rboffcampus.setEnabled(false);
rbonline.setEnabled(false);



jcbcompany.setEnabled(false);

butvalidate.setEnabled(false);
butsave.setEnabled(false);
 
  
  }
  public void itemStateChanged(ItemEvent ie)
  {
    if(ie.getSource()==jcbcompany)
{
  String company_item=(String)jcbcompany.getSelectedItem();
  String company_data[]=company_item.split("\\$");
  tfcompany_idno.setText(company_data[0]);
  tfcompany_name.setText(company_data[1]);
  tfcompany_city.setText(company_data[2]);
}
  }

  public void actionPerformed(ActionEvent ae)
  {
     
    if(ae.getSource()==butadd)
    {
             try{
   File myfile=new File("Job_Provider_Company_Data.txt");
   if(myfile.length()>0)
   {
BufferedReader br=new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"));
String company,company_data[],company_item="";
while((company=br.readLine())!=null){
company_data=company.split("\\$");
company_item=company_data[0]+"$"+company_data[1]+"$"+company_data[3];
jcbcompany.addItem(company_item);
}
br.close();
jcbcompany.addItemListener(this);
   }
   else{
JOptionPane.showMessageDialog(this,"No one company is register so cannot enter schdeulde interviews");
   }

       }catch(Exception e)
       {
 
       }
    tfinterview_idno.setEditable(true);
tfinterview_date.setEditable(true);
tfcompany_idno.setEditable(true);
tfcompany_name.setEditable(true);
tfcompany_city.setEditable(true);
tfbranches.setEditable(true);
tfcriteria.setEditable(true);
tfpackage.setEditable(true);
tfvaccancies.setEditable(true);
tfadditional_info.setEditable(true);

rboncampus.setEnabled(true);
rboffcampus.setEnabled(true);
rbonline.setEnabled(true);



jcbcompany.setEnabled(true);

butvalidate.setEnabled(true);
butsave.setEnabled(true);

 
  tfinterview_idno.setText("");
  tfinterview_date.setText("");
  tfcompany_idno.setText("");
  tfcompany_name.setText("");
  tfcompany_city.setText("");
  tfbranches.setText("");
  tfcriteria.setText("");
  tfpackage.setText("");
  tfvaccancies.setText("");
  tfadditional_info.setText("");
     bgdrive_type.clearSelection();

     tfcompany_name.setEditable(false);
     tfcompany_city.setEditable(false);
    
    
     int iid=produce_interview_idno();
     tfinterview_idno.setText(String.valueOf(iid));
     tfinterview_idno.setEditable(false);


     Date dt=new Date();
     SimpleDateFormat sdf=new SimpleDateFormat("E dd/MM/yyyy");
     String current_date=sdf.format(dt);
     tfinterview_date.setText(current_date);
     
     tfinterview_date.requestFocus();

     butsave.setEnabled(true);
 

     
    }
    else if(ae.getSource()==butsave)
    {
      
         if(tfinterview_idno.getText().length()==0){
         JOptionPane.showMessageDialog(this, "Schedule interview id number should not be empty"); 
         }
         else if(tfinterview_date.getText().length()==0)
         {
           tfinterview_date.requestFocus();
            JOptionPane.showMessageDialog(this,"Interview date should not be empty, please enter");
         }
          else if(tfcompany_idno.getText().length()==0)
         {
           tfcompany_idno.requestFocus();
            JOptionPane.showMessageDialog(this,"Company id number  should not be empty, please enter");
         }
         else if(tfcompany_name.getText().length()==0 || tfcompany_city.getText().length()==0)
         {
    
            JOptionPane.showMessageDialog(this,"company id number is not validate, pleasse validate company id number");
         } 
             else if(!rboncampus.isSelected() && !rboffcampus.isSelected() && !rbonline.isSelected())
         {
           
            JOptionPane.showMessageDialog(this,"Drive type is not selected, please select the drive type");
         } 
         else if(tfbranches.getText().length()==0)
         {
           tfbranches.requestFocus();
            JOptionPane.showMessageDialog(this,"Eligible branches textfield is empty, please enter eligible branches");
         }
         else if(tfcriteria.getText().length()==0)
         {
           tfcriteria.requestFocus();
            JOptionPane.showMessageDialog(this,"Applicable criteria is not entered, please enter the criteria");
         }
          else if(tfpackage.getText().length()==0)
         {
           tfpackage.requestFocus();
            JOptionPane.showMessageDialog(this,"Offered Package is not enterd, please enter the package");
         }
          else if(tfvaccancies.getText().length()==0)
         {
           tfvaccancies.requestFocus();
            JOptionPane.showMessageDialog(this,"you did not enter vaccancies, please enter vaccancies");
         }
          else if(tfadditional_info.getText().length()==0)
         {
           tfadditional_info.requestFocus();
            JOptionPane.showMessageDialog(this,"Additional information is not entered, please enter additional information");
         }
         else{
          try{
            String int_data="";
            int_data=tfinterview_idno.getText()+"$"+tfinterview_date.getText()+"$"+tfcompany_idno.getText()+"$";
            if(rboncampus.isSelected())
            int_data=int_data+"onCampus"+"$";
            else if(rboffcampus.isSelected())
            int_data=int_data+"offCampus"+"$";
            else
            int_data=int_data+"Online"+"$";
            int_data=int_data+tfbranches.getText()+"$"+tfcriteria.getText()+"$"+tfpackage.getText()+"$"+tfvaccancies.getText()+"$"+tfadditional_info.getText();
            
            BufferedWriter bw=new BufferedWriter(new FileWriter("Scheduled_interviews.txt",true));
            bw.write(int_data);
            bw.newLine();
            bw.close();
             JOptionPane.showMessageDialog(this,"Scheduled interviews data/record is added,saved  successfullly");
             butsave.setEnabled(false);
             tfinterview_idno.setEditable(false);
tfinterview_date.setEditable(false);
tfcompany_idno.setEditable(false);
tfbranches.setEditable(false);
tfcriteria.setEditable(false);
tfpackage.setEditable(false);
tfvaccancies.setEditable(false);
tfadditional_info.setEditable(false);

rboncampus.setEnabled(false);
rboffcampus.setEnabled(false);
rbonline.setEnabled(false);



jcbcompany.setEnabled(false);

butvalidate.setEnabled(false);
 
  

          }catch(IOException e2)
          {
            JOptionPane.showMessageDialog(this,"Problems occured while saving the schedule interview data");
          }
         }
    }
    else if(ae.getSource()==butback)
    {
      dispose();
    }
    else if(ae.getSource()==butvalidate)
      {
       if(tfinterview_idno.getText().length()>0)
       {
       int chk=0;
       try{
       BufferedReader br=new BufferedReader(new FileReader("Job_Provider_Company_Data.txt"));  
       String company,company_data[];
       while((company=br.readLine())!=null)
       {
       company_data=company.split("\\$");
        if(tfcompany_idno.getText().equals(company_data[0]))
        {
          tfcompany_name.setText(company_data[1]);
          tfcompany_city.setText(company_data[3]);

          chk=1;
          break;
        }
       }
       br.close();
       if(chk==0)
       {
        JOptionPane.showMessageDialog(this, "Invalid Company Id number Please enter correct id number");
       }
       }catch(Exception e)
       {

       }
      }
      butvalidate.setEnabled(false);

      }
  }  
  int produce_interview_idno()
  {
    int iid=1;
    try{
      File myfile=new File("Scheduled_interviews.txt");
      if(myfile.length()!=0){
      BufferedReader br=new BufferedReader(new FileReader("Scheduled_interviews.txt"));
      String schedule,schedule_data="";
      while((schedule=br.readLine())!=null)
      {
        schedule_data=schedule;
      }
      if(schedule_data.length()==0)
      iid=1;
      else
      {
        String data[]=schedule_data.split("\\$");
        iid=Integer.parseInt(data[0])+1;
      }
      br.close();
    }
    }catch(IOException e1)
    {
     JOptionPane.showMessageDialog(this,"I/O System might be failure, so problems");
    }
    return iid;
  }

  public static void main(String args[])
  {
    new Schedule_Interview_DEF();
  }
}
