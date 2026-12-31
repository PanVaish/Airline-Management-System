//ab add cutomer details banaynge
package airlinemanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//actionalistener interface hai toh uske liye abstract method lagana parega
//jagar tm  interface ko class m implenet krte  toh us interface k sabhi methods ko 
//class m override krna parega  nh tho abstarct class bana do ..par abstract class k object nh ban pata
public  class AddCustomer extends JFrame implements ActionListener{ //frame banta hai jframe se . 
     //textfiield k andar se ab values chhaiye toh waha par locally declared h(constr. k andar)isliye ab globally declared krenge
        JTextField tfname,tfphone,tfaadhar,tfnationality,tfaddress;
        JRadioButton rbmale,rbfemale ; //button ko v globally delcare krenge
    public AddCustomer(){ //constructor called
        getContentPane().setBackground(Color.WHITE);//FRAME K BG
        setLayout(null);  //null wrna ye defualt border layout rkh dega
        JLabel heading=new JLabel("ADD CUSTOMER DETAILS"); //isse frame k upar kch v likh skte
        heading.setBounds(220,20,500,35);//frame k upar heading k size kya dikhna chhaiye left,upar,width,height
        heading.setFont(new Font("Tahome",Font.PLAIN,32)); //FONT KA shape size
        heading.setForeground(Color.BLUE); //text ka color
        add(heading);
        
        JLabel lblname=new JLabel("Name");
        lblname.setBounds(60,80,150,25);
        lblname.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblname);
        
        //user apna name textfiled par enter karega tho JTextfield banate h 
        //input field deti h textfield
        tfname=new JTextField();
        tfname.setBounds(220,80,150,25); //150 is text field ki length
        add(tfname);
        
        JLabel lblnationality=new JLabel("Nationality");
        lblnationality.setBounds(60,130,150,25);
        lblnationality.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblnationality); 
 
        tfnationality=new JTextField();
        tfnationality.setBounds(220,130,150,25);
        add(tfnationality);
        
        JLabel lblaadhar=new JLabel("Aadhar Number");
        lblaadhar.setBounds(60,180,150,25);
        lblaadhar.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblaadhar); 
 
        tfaadhar=new JTextField();  //yaha parJTextfield tfaadhar tha par jftextfield ko global declaed kiye hai hamne isliye yaha se hata diye likha hua 
        tfaadhar.setBounds(220,180,150,25);
        add(tfaadhar);
        
        JLabel lbladdress=new JLabel("Address");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lbladdress); 
 
        tfaddress=new JTextField();
        tfaddress.setBounds(220,230,150,25);
        add(tfaddress);
        
        //button grp(class) h taaki ek time ek hi gender seelct ho dono ek saath nh
        ButtonGroup gendergroup=new ButtonGroup();
        //yaha ab ham radio button bana rhe hai
        JLabel lblgender=new JLabel("Gender"); //radio button ka label banan parega 
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblgender); 
         
        rbmale=new JRadioButton("Male");
        rbmale.setBounds(220,280,70,25);
        rbmale.setBackground(Color.WHITE); //BG hatane k liye radio button se
        add(rbmale);
        
        rbfemale=new JRadioButton("Female");
        rbfemale.setBounds(300,280,70,25);
        rbfemale.setBackground(Color.WHITE);
        add(rbfemale);
        
        gendergroup.add(rbmale);
        gendergroup.add(rbfemale); //ab ek time par ek hi select hoga
        
        JLabel lblphone=new JLabel("Phone");
        lblphone.setBounds(60,330,150,25);
        lblphone.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblphone); 
 
        tfphone=new JTextField();
        tfphone.setBounds(220,330,150,25);
        add(tfphone);
       
        JButton save=new JButton("SAVE");
        save.setBackground(Color.BLACK);
        save.setForeground(Color.WHITE);
        save.addActionListener(this);
        save.setBounds(220,380,150,30);
        add(save);
        
        ImageIcon image=new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/emp.png"));
        //imageicon ko directly add nh kt skte isliye jlabel kr andar dalna parega
        JLabel lblimage=new JLabel(image);
        lblimage.setBounds(450,80,280,400);
        add(lblimage);
        
        //ab savebutton par clickevent lagane ke liye actionlistener interface lagana parega 
        setSize(900,600); //length width
        setLocation(300,150); // frame kaise dikhega -left se , upar se 
        setVisible(true); //frame dikhane ke liye true likhna parta
     
    }
     @Override
     public void actionPerformed(ActionEvent ae){
         //text ko nikalna hai name phone nationality uske loye ye try catch krte h
         String name=tfname.getText();
         String nationality=tfnationality.getText();
         String phone=tfphone.getText();
         String aadhar=tfaadhar.getText();
         String address=tfaddress.getText();
         String gender=null;
         if(rbmale.isSelected()){
             gender="Male";
         }else{
             gender="Female";
         }
     
         try{
             //conn class k obj bnaynge
          Conn conn=new Conn(); //dataabse se connection k liye
          String query="insert into passenger values('"+name+"','"+nationality+"','"+phone+"','"+address+"','"+aadhar+"','"+gender+"')";
          //dml command h value inseet kr rhe database modify kr rhe 
          conn.s.executeUpdate(query);
          JOptionPane.showMessageDialog(null,"Customer Details Added Successfully");//hm isko kisi jframe se associate nh kr rhe
          setVisible(false);
    } catch(Exception e){
        e.printStackTrace();
     }
   }
        public static void main(String[] args){
            new AddCustomer(); //customer k object banate iska construcot bante
        }
}
