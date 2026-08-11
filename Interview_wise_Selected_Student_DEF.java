import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class Interview_wise_Selected_Student_DEF extends JFrame implements ActionListener,ItemListener
{
  
JLabel lbtitle,lbinterview_idno,lbinterview_date,lbdrive_type,lbcompany_idno,lbcompany_name,lbcompany_city;
JLabel lbstudent_prn,lbstudent_name,lbbranch,lbyear,lbpackage,lbdesignation,lbjob_role;
JTextField tfinterview_idno,tfinterview_date,tfdrive_type,tfcompany_idno,tfcompany_name,tfcompany_city;
JTextField tfstudent_prn,tfstudent_name,tfbranch,tfyear,tfpackage,tfdesignation,tfjob_role;
JButton butadd,butsave,butback,butvalidate_interview,butvalidate_student,butaddstud;
  JComboBox<String> jcbinterview,jcbstudent;
  int check=0;
  Interview_wise_Selected_Student_DEF()
  {
    setSize(1250,800);
    setLayout(null);
    setTitle("Interview wise Selected Student's data entry form");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(Color.GRAY);
       
   Font f1=new Font("arial black",Font.PLAIN,  30);  
   Font f2=new Font("arial",Font.BOLD,18);         
   Font f3=new Font("times new roman",Font.BOLD,14);         
  
  lbtitle=new JLabel("Interview wise Selected Student's data entry form");
  lbinterview_idno=new JLabel("Scheduled Interview's ID no.");
  lbinterview_date=new JLabel("Scheduled Interview Date");
  lbcompany_idno=new JLabel("Job Provider Company's ID no.");
  lbcompany_name=new JLabel("Name of Company");
  lbcompany_city=new JLabel("Company City");
  lbdrive_type=new JLabel("Drive (interview) Type");
 
  lbstudent_prn=new JLabel("Appeared Student's PRN");
  lbstudent_name=new JLabel("Name of Student");
  lbbranch=new JLabel("Branch");
  lbyear=new JLabel("Year");
  lbpackage=new JLabel("Selected, fot the Package(in LPA)");
lbdesignation=new JLabel("Selected, fot the Designation");
lbjob_role=new JLabel("Job Role, Duties");

    



 



  tfinterview_idno=new JTextField();
  tfinterview_date=new JTextField();
  tfcompany_idno=new JTextField();
  tfcompany_name=new JTextField();
  tfcompany_city=new JTextField();
  tfdrive_type=new JTextField();

  tfstudent_prn=new JTextField();
  tfstudent_name=new JTextField();
  tfbranch=new JTextField();
  tfyear=new JTextField();
   tfdesignation=new JTextField();
   tfjob_role=new JTextField();
   tfpackage=new JTextField();


 
   
   
 

   



 jcbinterview= new JComboBox<String>();
 jcbstudent= new JComboBox<String>();

   butadd=new JButton("Add new Schedule");
   butaddstud=new JButton("Add More Student");
   butsave=new JButton("Save Appeared Data");
   butback=new JButton("Back to Menu");
   butvalidate_interview=new JButton("Validate");
   butvalidate_student=new JButton("Validate");
butadd.addActionListener(this);
butaddstud.addActionListener(this);
butsave.addActionListener(this);
butback.addActionListener(this);
butvalidate_interview.addActionListener(this);
butvalidate_student.addActionListener(this);

lbtitle.setFont(f1);
lbinterview_idno.setFont(f2);
lbinterview_date.setFont(f2);
lbcompany_idno.setFont(f2);
lbcompany_name.setFont(f2);
lbcompany_city.setFont(f2);
lbdrive_type.setFont(f2);

lbstudent_prn.setFont(f2);
lbstudent_name.setFont(f2);
lbbranch.setFont(f2);
lbyear.setFont(f2);
lbpackage.setFont(f2);
lbdesignation.setFont(f2);
lbjob_role.setFont(f2);








jcbinterview.setFont(f3);
jcbstudent.setFont(f3);

tfinterview_idno.setFont(f3);
tfinterview_date.setFont(f3);
tfcompany_idno.setFont(f3);
tfcompany_name.setFont(f3);
tfcompany_city.setFont(f3);
tfdrive_type.setFont(f3);

tfstudent_prn.setFont(f3);
tfstudent_name.setFont(f3);
tfbranch.setFont(f3);
tfyear.setFont(f3);
tfpackage.setFont(f3);
tfjob_role.setFont(f3);
tfdesignation.setFont(f3);




butadd.setFont(f3);
butaddstud.setFont(f3);
butsave.setFont(f3);
butback.setFont(f3);
butvalidate_interview.setFont(f3);
butvalidate_student.setFont(f3);

add(lbtitle);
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
add(lbstudent_prn);
add(tfstudent_prn);
add(butvalidate_student);
add(jcbstudent);
add(lbstudent_name);
add(tfstudent_name);
add(lbbranch);
add(tfbranch);
add(lbyear);
add(tfyear);
add(lbpackage);
add(tfpackage);

add(lbdesignation);
add(tfdesignation);
add(lbjob_role);
add(tfjob_role);
add(butadd);
add(butaddstud);
add(butsave);
add(butback);


lbtitle.setBounds(150,50,950,40);
lbinterview_idno.setBounds(40,170,260,25);
tfinterview_idno.setBounds(320,170,150,25);
butvalidate_interview.setBounds(500,170,150,25);
jcbinterview.setBounds(680,170,400,25);
lbinterview_date.setBounds(70,205,250,25);
tfinterview_date.setBounds(320,205,200,25);
lbdrive_type.setBounds(600,205,200,25);
tfdrive_type.setBounds(830,205,150,25);
lbcompany_idno.setBounds(20,240,280,25);
tfcompany_idno.setBounds(320,240,150,25);
lbcompany_name.setBounds(70,275,230,25);
tfcompany_name.setBounds(320,275,500,25);
lbcompany_city.setBounds(70,310,230,25);
tfcompany_city.setBounds(320,310,250,25);
lbstudent_prn.setBounds(70,370,230,25);
tfstudent_prn.setBounds(320,370,150,25);
butvalidate_student.setBounds(500,370,150,25);
jcbstudent.setBounds(680,370,400,25);
lbstudent_name.setBounds(70,405,230,25);
tfstudent_name.setBounds(320,405,500,25);
lbbranch.setBounds(70,440,230,25);
tfbranch.setBounds(320,440,200,25);
lbyear.setBounds(680,440,100,25);
tfyear.setBounds(830,440,150,25);
lbpackage.setBounds(20,520,300,25);
tfpackage.setBounds(320,520,150,25);
lbdesignation.setBounds(70,570,250,25);
tfdesignation.setBounds(320,570,300,25);
lbjob_role.setBounds(70,620,300,25);
tfjob_role.setBounds(320,620,300,25);



butadd.setBounds(225,700,150,30);
butaddstud.setBounds(425,700,150,30);
butsave.setBounds(625,700,180,30);
butback.setBounds(825,700,180,30);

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
tfstudent_prn.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfstudent_prn.getText().length()>=4)
    ke.consume();
    if(ke.getKeyChar()>='0' && ke.getKeyChar()<='9')
    return;
    else 
    ke.consume();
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

tfdesignation.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfdesignation.getText().length()>=20)
    ke.consume();
    }
  }
);
tfjob_role.addKeyListener(
  new KeyAdapter()
  {
   public void keyTyped(KeyEvent ke)
   {
    if(tfjob_role.getText().length()>=40)
    ke.consume();
    }
  }
);
  

tfinterview_idno.setEditable(false);
tfinterview_date.setEditable(false);
tfdrive_type.setEditable(false);
tfcompany_idno.setEditable(false);
tfcompany_name.setEditable(false);
tfcompany_city.setEditable(false);
tfstudent_prn.setEditable(false);
tfstudent_name.setEditable(false);
tfbranch.setEditable(false);
tfyear.setEditable(false);
tfpackage.setEditable(false);
tfdesignation.setEditable(false);
tfjob_role.setEditable(false);








butvalidate_interview.setEnabled(false);
jcbinterview.setEnabled(false);


butvalidate_student.setEnabled(false);
jcbstudent.setEnabled(false);

butaddstud.setEnabled(false);
butsave.setEnabled(false);
 
 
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
  tfstudent_prn.requestFocus();
}
   
    else if(ie.getSource()==jcbstudent) 
{
  String student_item=(String)jcbstudent.getSelectedItem();
  String student_data[]=student_item.split("\\$");
  tfstudent_prn.setText(student_data[0]);
  tfstudent_name.setText(student_data[1]);
  tfbranch.setText(student_data[2]);
  tfyear.setText(student_data[3]);
  try{
   int chk2=0;
     File myfile3=new File("Shortlisted_students.txt");
      if(myfile3.length()>0)
      {
         BufferedReader br2=new BufferedReader(new FileReader("Shortlisted_students.txt"));  
       String shortlisted,shortlisted_data[];
       while((shortlisted=br2.readLine())!=null)
       {
        shortlisted_data=shortlisted.split("\\$");
        if(tfinterview_idno.getText().equals(shortlisted_data[0]) && tfstudent_prn.getText().equals(shortlisted_data[2]))
        {
          tfpackage.setText(shortlisted_data[3]);
          tfdesignation.setText(shortlisted_data[4]);
             tfpackage.requestFocus();
          chk2=1;
          butvalidate_student.setEnabled(false);
          break;
        }
       }
       br2.close();
      }
       if(chk2==0)
       {
        tfstudent_prn.requestFocus();
                JOptionPane.showMessageDialog(this, "This student PRN is not shortlisted please check PRN number");
       }
      }catch(IOException e3){}
    tfpackage.requestFocus();

 
}

  }

  public void actionPerformed(ActionEvent ae)
  {
   
    if(ae.getSource()==butadd)
    {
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
 try
             {
                         
                    BufferedReader br3=new BufferedReader(new FileReader("Students_registration_data.txt"));
                       String stud,studdata[],studitem="";
                while((stud=br3.readLine())!=null){
studdata=stud.split("\\$");
studitem=studdata[0]+"$"+studdata[2]+"$"+studdata[7]+"$"+studdata[8];
jcbstudent.addItem(studitem);
}
br3.close();
jcbstudent.addItemListener(this);
tfpackage.requestFocus();
       }catch(Exception e2)
       {}

    tfinterview_idno.setEditable(true);
    tfstudent_prn.setEditable(true);
  
   



butvalidate_interview.setEnabled(true);
jcbinterview.setEnabled(true);


butvalidate_student.setEnabled(true);
jcbstudent.setEnabled(true);
tfpackage.setEditable(true);
tfdesignation.setEditable(true);
tfjob_role.setEditable(true);

butsave.setEnabled(true);
 
  tfinterview_idno.setText("");
  tfinterview_date.setText("");
  tfdrive_type.setText("");
  tfcompany_idno.setText("");
  tfcompany_name.setText("");
  tfcompany_city.setText("");
  tfstudent_prn.setText("");
  tfstudent_name.setText("");
  tfbranch.setText("");
  tfyear.setText("");
  tfpackage.setText("");
  tfdesignation.setText("");
  tfjob_role.setText("");

 



     
      tfinterview_idno.requestFocus();

     
    }

   else if(ae.getSource()==butaddstud)
    {
    tfstudent_prn.setEditable(true);





butvalidate_student.setEnabled(true);
jcbstudent.setEnabled(true);


  tfpackage.setEditable(true);
    tfdesignation.setEditable(true);
    tfjob_role.setEditable(true);

butsave.setEnabled(true);
 
  tfstudent_prn.setText("");
  tfstudent_name.setText("");
  tfbranch.setText("");
  tfyear.setText("");
  tfpackage.setText("");
  tfdesignation.setText("");
  tfjob_role.setText("");
 



     
     tfstudent_prn.requestFocus();

     
    }
    else if(ae.getSource()==butsave)
    {
      
         if(tfinterview_idno.getText().length()==0){
          tfinterview_idno.requestFocus();
         JOptionPane.showMessageDialog(this, "Interview ID number should not be empty"); 
         }
         else if(tfinterview_date.getText().length()==0 || tfdrive_type.getText().length()==0 || tfcompany_idno.getText().length()==0 || tfcompany_name.getText().length()==0 || tfcompany_city.getText().length()==0 )
         {
            JOptionPane.showMessageDialog(this,"Interview id number is not validate, please va;idate");
         } 
     else if(tfstudent_prn.getText().length()==0){
          tfstudent_prn.requestFocus();
         JOptionPane.showMessageDialog(this, "Student PRN should not be empty"); 
         }
         else if(tfstudent_name.getText().length()==0 || tfbranch.getText().length()==0 || tfyear.getText().length()==0)
         {
            JOptionPane.showMessageDialog(this,"Student's PRN is not validate, please validate");
         } 
           else if(tfpackage.getText().length()==0){
          tfpackage.requestFocus();
         JOptionPane.showMessageDialog(this, "Selected for package should not be empty"); 
         }
           else if(tfdesignation.getText().length()==0){
          tfdesignation.requestFocus();
         JOptionPane.showMessageDialog(this, "Selected for Designation should  should not be empty"); 
         }
           else if(tfjob_role.getText().length()==0){
          tfjob_role.requestFocus();
         JOptionPane.showMessageDialog(this, "Job role should  should not be empty"); 
         }
         
         
         else{
          try{
            int chk3=0;
            File myfile1=new File("Selected_students.txt");
            if(myfile1.length()>0)
            {
           
                      BufferedReader br3=new BufferedReader(new FileReader("Selected_students.txt"));  
       String selected,selected_data[];
       while((selected=br3.readLine())!=null)
       {
        selected_data=selected.split("\\$");
        if(tfinterview_idno.getText().equals(selected_data[0]) && tfstudent_prn.getText().equals(selected_data[2]))
        {
          tfstudent_prn.requestFocus();
          JOptionPane.showMessageDialog(this, "Record of this student is already exists in selected student file please check"); 
          chk3=1;
          break;
        }
       }
       br3.close();
            }
       if(chk3==0)
       {
            String selected_data2="";
            selected_data2=tfinterview_idno.getText()+"$"+tfcompany_idno.getText()+"$"+tfstudent_prn.getText()+"$"+tfpackage.getText()+"$"+tfdesignation.getText()+"$"+tfjob_role.getText();
            BufferedWriter bw=new BufferedWriter(new FileWriter("Selected_students.txt",true));
            bw.write(selected_data2);
            bw.newLine();
            bw.close();
             JOptionPane.showMessageDialog(this," selected student's  data/record is added,saved  successfullly");
             if(check==0)
      butaddstud.setEnabled(true);
   check++;
             butsave.setEnabled(false);
             tfinterview_idno.setEditable(false);


tfstudent_prn.setEditable(false);

tfpackage.setEditable(false);
tfdesignation.setEditable(false);
tfjob_role.setEditable(false);

butvalidate_interview.setEnabled(false);
jcbinterview.setEnabled(false);
butvalidate_student.setEnabled(false);
jcbstudent.setEnabled(false);



       
       }
      
          }catch(IOException e2)
          {
            JOptionPane.showMessageDialog(this,"Problems occured while saving the selected students data ");
          }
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
          tfstudent_prn.requestFocus();
                break;
                  }
                  }
                    br2.close();

         

          chk=1;
          butvalidate_interview.setEnabled(false);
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
       else if(ae.getSource()==butvalidate_student)
      {
       if(tfstudent_prn.getText().length()>0)
       {
       int chk=0;
       try{
       BufferedReader br=new BufferedReader(new FileReader("Students_registration_data.txt"));  
       String stud,studdata[];
       while((stud=br.readLine())!=null)
       {
        studdata=stud.split("\\$");
        if(tfstudent_prn.getText().equals(studdata[0]))
        {
          tfstudent_name.setText(studdata[2]);
          tfbranch.setText(studdata[7]);
          tfyear.setText(studdata[8]);
             tfpackage.requestFocus();
          chk=1;
          butvalidate_student.setEnabled(false);
          break;
        }
       }
       br.close();
       if(chk==0)
       {
        JOptionPane.showMessageDialog(this, "Invalid students PRN, Please enter correct PRN");
       }
       else
       {
        int chk2=0;
      File myfile2=new File("Shortlisted_students.txt");
      if(myfile2.length()>0)
      {

      
         BufferedReader br2=new BufferedReader(new FileReader("Shortlisted_students.txt"));  
       String shortlisted,shortlisted_data[];
       while((shortlisted=br2.readLine())!=null)
       {
        shortlisted_data=shortlisted.split("\\$");
        if(tfinterview_idno.getText().equals(shortlisted_data[0]) && tfstudent_prn.getText().equals(shortlisted_data[2]))
        {
          tfpackage.setText(shortlisted_data[3]);
          tfdesignation.setText(shortlisted_data[4]);
             tfpackage.requestFocus();
          chk2=1;
          butvalidate_student.setEnabled(false);
          break;
        }
       }
       br2.close();
      }
       if(chk2==0)
       {
        tfstudent_prn.requestFocus();
                JOptionPane.showMessageDialog(this, "This student PRN is not shortlisted please check PRN number");
       }
       }
       }catch(IOException e)
       {}
      }
    }
  }  

  public static void main(String args[])
  {
    new Interview_wise_Selected_Student_DEF();
  }
}
