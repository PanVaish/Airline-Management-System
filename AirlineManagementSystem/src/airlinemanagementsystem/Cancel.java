package airlinemanagementsystem;

import java.awt.*; //choice v issi  mein aat hai
import java.awt.event.*;
import java.sql.*;
import java.util.Random;
import javax.swing.*;


public class Cancel extends JFrame implements ActionListener{
    JTextField tfpnr;
    JLabel tfname,tfcancellationno,lblflightCode,lbldate;
    JButton fetchButton,cancel;
    
    public Cancel(){ 
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        Random random=new Random(); //canclearion number k liye generate hoga 
        JLabel heading=new JLabel("CANCELLATION"); 
        heading.setBounds(180,20,250,35);
        heading.setFont(new Font("Tahome",Font.PLAIN,32)); 
        add(heading);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/cancel.jpg"));
        
        //image bari h toh sacle karna parega
        //image aise set nh kr skte jlabel m ..uske liye image se imageicon m jana parega ..imgicon k object baanke daal denge
        Image i2=i1.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(470,120,250,250);
        add(image);
        
        //pnr k basis par ticket cancel krenge
        JLabel lblpnrno=new JLabel("PNR Number");
        lblpnrno.setBounds(60,80,150,25);
        lblpnrno.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblpnrno); 
 
        tfpnr=new JTextField();    
        tfpnr.setBounds(220,80,150,25);
        add(tfpnr);
        
       
        fetchButton=new JButton("Show Detais");
        fetchButton.setBackground(Color.BLACK);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setBounds(380,80,120,25);
        fetchButton.addActionListener(this);
        add(fetchButton);

        JLabel lblname=new JLabel("Name");
        lblname.setBounds(60,130,150,25);
        lblname.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblname);
          
        tfname=new JLabel();
        tfname.setBounds(220,130,150,25); 
        add(tfname);
        
        JLabel lblcancellation=new JLabel("Cancellation Number");
        lblcancellation.setBounds(60,180,150,25);
        lblcancellation.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblcancellation); 
 
        tfcancellationno=new JLabel(""+random.nextInt(1000000));//random number 6 digit k generate aage "" for typecase in string 
        tfcancellationno.setBounds(220,180,150,25);
        add(tfcancellationno);
        
       
        lblflightCode=new JLabel("Flight Code");
        lblflightCode.setBounds(60,230,150,25);
        lblflightCode.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblflightCode); 
 
        lblflightCode=new JLabel();
        lblflightCode.setBounds(220,230,150,25);
        add(lblflightCode);
        
        //konse date k cancellation
        lbldate=new JLabel("Date of Travel");
        lbldate.setBounds(60,280,150,25);
        lbldate.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lbldate); 
 
        lbldate=new JLabel();
        lbldate.setBounds(220,280,150,25);
        add(lbldate); //this is date of travel


        cancel=new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setBounds(220,330,120,25);
        add(cancel);

        setSize(800,450);
        setLocation(350,150); 
        setVisible(true); 
     
    }
     @Override
     public void actionPerformed(ActionEvent ae){
        //pnr se fetch karenge
         if(ae.getSource()==fetchButton){
         String pnr=tfpnr.getText();
         
         try{
             
          Conn conn=new Conn(); 
          String query="select * from reservation where PNR = '"+pnr+"'";
            //ddl coomand h toh resultset mein store karwana parega
          ResultSet rs=conn.s.executeQuery(query);
          if(rs.next()){
              tfname.setText(rs.getString("name"));
              lblflightCode.setText(rs.getString("flightCode"));
              lbldate.setText(rs.getString("ddate"));
          }else{
               JOptionPane.showMessageDialog(null,"Please enter correct PNR");
          }
    } catch(Exception e){
        e.printStackTrace();
        }
    }    
         else if (ae.getSource()==cancel){
         String name=tfname.getText();
         String pnr=tfpnr.getText();
         String cancelno=tfcancellationno.getText();
         String fcode=lblflightCode.getText();
         String date=lbldate.getText();
    
         try{
          Conn conn=new Conn(); 
          String query="insert into cancel values('"+pnr+"','"+name+"','"+cancelno+"','"+fcode+"','"+date+"')";//db mein jaise jaise likha hoga ewaise likhna hai
         conn.s.executeUpdate(query);
         //ticket cncel ho jaygea toh reservation table k data se usko hatan parega
         //uske liye ek or query chalana parega
         conn.s.executeUpdate("delete from reservation where PNR='"+pnr+"'");
         JOptionPane.showMessageDialog(null,"Ticket Cancelled");
         
       } catch(Exception e){
         e.printStackTrace();
        }
     } 
  }
        public static void main(String[] args){
            new Cancel(); //customer k object banate iska construcot bante
        }
 
}


