package airlinemanagementsystem;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser; //jdatechoose classs se object banana parwga for calnder 
import java.util.*;

public class BookFlight extends JFrame implements ActionListener{
     JTextField tfaadhar;
     JLabel tfname,tfnationality,tfaddress,labelgender,labelfname,labelfcode;
     JButton fetchButton,bookflight,flight;
     Choice source, destination ; //isko globally isliye delcare kiye kyuki jab ham source par click krenge or destination par  
     JDateChooser dcdate;
     
     
    public BookFlight(){ 
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading=new JLabel("Book Flight"); 
        heading.setBounds(420,20,500,35);//frame k upar heading k size kya dikhna chhaiye left,upar,width,height
        heading.setFont(new Font("Tahome",Font.PLAIN,32)); //FONT KA shape size
        heading.setForeground(Color.BLUE); //text ka color
        add(heading);

        JLabel lblaadhar=new JLabel("Aadhar");
        lblaadhar.setBounds(60,80,150,25);
        lblaadhar.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblaadhar); 
 
        tfaadhar=new JTextField();  //yaha parJTextfield tfaadhar tha par jftextfield ko global declaed kiye hai hamne isliye yaha se hata diye likha hua 
        tfaadhar.setBounds(220,80,150,25);
        add(tfaadhar);
        
        //aadhar se user details fetch krenge
        fetchButton=new JButton("Fetch User");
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
        
        JLabel lblnationality=new JLabel("Nationality");
        lblnationality.setBounds(60,180,150,25);
        lblnationality.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblnationality); 
 
        tfnationality=new JLabel();
        tfnationality.setBounds(220,180,150,25);
        add(tfnationality);
        
       
        JLabel lbladdress=new JLabel("Address");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lbladdress); 
 
        tfaddress=new JLabel();
        tfaddress.setBounds(220,230,150,25);
        add(tfaddress);
        

        JLabel lblgender=new JLabel("Gender");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblgender); 
 
        labelgender=new JLabel("Gender");
        labelgender.setBounds(220,280,150,25);
        add(labelgender);
            
       //mujhe yaha ab ye chhaiye ki flight kaha se kaha tk ka book krni hai      
        JLabel lblsource=new JLabel("Source");
        lblsource.setBounds(60,330,150,25);
        lblsource.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblsource);
        
        JLabel lbldest=new JLabel("Destination");
        lbldest.setBounds(60,380,150,25);
        lbldest.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lbldest); 
         //yaha ab source and destination add krenge or hardcode nh lrenge 
         //matlab ki agar source k dropdown par click kre toh db mein jitna kch v sgored hai woh apne aap aajaye details
         source =new Choice();
         source.setBounds(220,330,150,25);
         //soruce.add(delhi) //aise hardcode nh krna chhati 
         add(source);
         
         destination =new Choice();
         destination.setBounds(220,380,150,25);
         add(destination);
         
         //ab db mein call maarni hai jiiise ki soruce+dest ka woh aajaye
         try{ //db mein call maarne k liye always conn class k object bana do + query bana do           
             Conn c=new Conn();
             String query="select * from flight";
             ResultSet rs=c.s.executeQuery(query);
             
             while(rs.next()){//next har row par check maarta hai 
                 source.add(rs.getString("source"));
                 destination.add(rs.getString("destination"));
       
             }   
         }catch(Exception e){
             e.printStackTrace();
         }


        flight=new JButton("Fetch Flights");
        flight.setBackground(Color.BLACK);
        flight.setForeground(Color.WHITE);
        flight.addActionListener(this);
        flight.setBounds(380,380,120,25);
        add(flight);
        
        JLabel lblfname=new JLabel("Flight Name");
        lblfname.setBounds(60,430,150,25);
        lblfname.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblfname);
          
        labelfname=new JLabel();
        labelfname.setBounds(220,430,150,25); 
        add(labelfname);
        
        JLabel lblfcode=new JLabel("Flight Code");
        lblfcode.setBounds(60,480,150,25);
        lblfcode.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lblfcode);
          
        labelfcode=new JLabel();
        labelfcode.setBounds(220,480,150,25); 
        add(labelfcode);
        
        //mujhe ab date of travel k click se calender laana h uske liye ek jar file laana parega
        JLabel lbldate=new JLabel("Date of Travel");
        lbldate.setBounds(60,530,150,25);
        lbldate.setFont(new Font("Tahome",Font.PLAIN,16)); 
        add(lbldate);
      
        dcdate=new JDateChooser();
        dcdate.setBounds(220,530,150,25); 
        add(dcdate);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg")); 
        Image i2=i1.getImage().getScaledInstance(450,320,Image.SCALE_DEFAULT); //WIDTH+HEIGHT+SCALE
        ImageIcon image=new ImageIcon(i2); //image class ko direct jlabel  icon mein nh daal skte isliye object banake phir dalenge 
        JLabel lblimage=new JLabel(image); //image obj banakedaaldiye
        lblimage.setBounds(500,80,500,410);
        add(lblimage);
        
        bookflight=new JButton("Book Flight");
        bookflight.setBackground(Color.BLACK);
        bookflight.setForeground(Color.WHITE);
        bookflight.addActionListener(this);
        bookflight.setBounds(220,580,150,25);
        add(bookflight);
        
        //ab savebutton par clickevent lagane ke liye actionlistener interface lagana parega 
        setSize(1100,700); //length width
        setLocation(200,50); // frame kaise dikhega -left se , upar se 
        setVisible(true); //frame dikhane ke liye true likhna parta
     
    }
     @Override
     public void actionPerformed(ActionEvent ae){
        //agar aadhar daalenge toh user k details fecth ho jaaygea
         if(ae.getSource()==fetchButton){
         String aadhar=tfaadhar.getText();
         
         try{
             //conn class k obj bnaynge
          Conn conn=new Conn(); 
          String query="select * from passenger where aadhar = '"+aadhar+"'";
            //ddl coomand h toh resultset mein store karwana parega
          ResultSet rs=conn.s.executeQuery(query);
          if(rs.next()){
              tfname.setText(rs.getString("name"));
              tfnationality.setText(rs.getString("nationality"));
              tfaddress.setText(rs.getString("address"));
              labelgender.setText(rs.getString("gender"));
          }else{
               JOptionPane.showMessageDialog(null,"Please enter correct aadhar");
          }
    } catch(Exception e){
        e.printStackTrace();
        }
    }   //isse ye hoga ki fetch flight karenge agar koi flight available hua toh show karega ya bolega no flighs found
         else if (ae.getSource()==flight){
         String src=source.getSelectedItem();
         String dest=destination.getSelectedItem();
         
         try{
          Conn conn=new Conn(); 
          String query="select * from flight where source = '"+src+"' and destination='"+dest+"'";
          ResultSet rs=conn.s.executeQuery(query);
          if(rs.next()){
              labelfname.setText(rs.getString("f_name"));
              labelfcode.setText(rs.getString("f_code"));
          }else{
               JOptionPane.showMessageDialog(null,"No Flights Found");
          }
    } catch(Exception e){
        e.printStackTrace();
     }
   } else{
          //ab saari information nikalni hai jo frame par dikh rhi hai 
          //or ye saari information ko databse mein save karwana hai
          Random random=new Random();//random number pnr ke liye chhaiye from util class it comes
          String aadhar=tfaadhar.getText();
          String name=tfname.getText();
          String nationality=tfnationality.getText();
          String flightname=labelfname.getText();
          String flightcode=labelfcode.getText();
          String src=source.getSelectedItem();
          String des=destination.getSelectedItem();
          //ab mujhe yaha jtextfield mein typecast karna parega kyuki date aise getetxt() karke nh dikhta hai
          String ddate=((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
          
          try{
          Conn conn=new Conn(); 
          String query="insert into reservation values('PNR-"+random.nextInt(100000)+"', 'TIC-"+random.nextInt(10000)+"','"+aadhar+"','"+name+"','"+nationality+"', '"+flightname+"','"+flightcode+"','"+src+"','"+des+"','"+ddate+"')"; 
          conn.s.executeUpdate(query);

          JOptionPane.showMessageDialog(null,"Ticket Booked Successfully");
               setVisible(false);
          }
     catch(Exception e){
        e.printStackTrace();
        }
     }
 }
        public static void main(String[] args){
            new BookFlight(); //customer k object banate iska construcot bante
        }
 
}

    
    
    
 
   
