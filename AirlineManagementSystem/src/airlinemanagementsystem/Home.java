package airlinemanagementsystem;
//home page par acton after clicking on submit buuton
import java.awt.Color;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.sql.*;
import java.io.File;


public class Home extends JFrame implements ActionListener{  //method overrinding -child class jo banaye 
    // hai neehche sabka apna apna kaam kya hai 
    public Home(){ //ye hamne home k construcotr banaya hai 
           setLayout(null); //default layout nh chhaiye  m khud se jbutton jlabel seacrh krungi
           
          ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/front.jpg"));
        // image load karne ke liye ye imageclass ImgeIcon lagana parta
           JLabel image=new JLabel(i1);
           //jlabl isliye kyuki image ko ham add function se add nh lr skte 
           //toh ikso label krke add krte h 
           image.setBounds(0,0,1600,800); //image ko set kr diye 
           add(image);
           JLabel heading=new JLabel("AIR INDIA WELCOMES YOU "); //ye heading chahiye
           heading.setBounds(500,40,1000,40); //left se,upar se , width , height
           heading.setForeground(Color.blue);
           heading.setFont(new Font("Tahoma",Font.PLAIN,36)); 
           //font obj banan parta takes three argument -- font family,font type, font szie
           image.add(heading); //image.add isliye kyuki image ke upar mujhe ye chahiye isliye sirf add nh likhe  
           
           //ab banaynge menu bar - menu- menuitem
           JMenuBar menubar=new JMenuBar(); //object creation
           setJMenuBar(menubar); //methodcall
           
           JMenu details=new JMenu("Details:"); //obj bana
           menubar.add(details); //details menubar k andar add karna hota hai
           
           JMenuItem flightDetails=new JMenuItem("Flight Details");
           flightDetails.addActionListener(this); //home page pr fliht detaisl par click kre toh flightinfo.java k frame show ho
           details.add(flightDetails);
           
           JMenuItem customerDetails=new JMenuItem("Add Customer Details"); //deatils ke andar mujee menu items pass krne hai 
           customerDetails.addActionListener(this);
           details.add(customerDetails);
           
            JMenuItem bookFlight=new JMenuItem("Book Flight");
            bookFlight.addActionListener(this);
            details.add(bookFlight);
            
            JMenuItem journeyDetails=new JMenuItem("Journey Details");
            journeyDetails.addActionListener(this);
            details.add(journeyDetails);
            
            JMenuItem ticketCancellation=new JMenuItem("Cancel Ticket");
            ticketCancellation.addActionListener(this);
            details.add(ticketCancellation);
            
            //ab banega ticket k mneu jaha par aap apna boarding pass wagera check kr skte ho
           JMenu ticket=new JMenu("Ticket:"); //obj bana
           menubar.add(ticket);
           
           JMenuItem boardingPass=new JMenuItem("Boarding pass");
           boardingPass.addActionListener(this);
           ticket.add(boardingPass);
            
           setExtendedState(JFrame.MAXIMIZED_BOTH); //full screen khol dega 
           setVisible(true); // frame ko dikahne ke liye     
       }
      @Override
        public void actionPerformed(ActionEvent ae){ //method overrinding (for implements actionlistener
         String text=ae.getActionCommand(); //user ne kis button par click kiyahaio
         //ye aare sttring pehle upar likhe hue string se same hone chhaiye 
         if(text.equals("Add Customer Details")){
             new AddCustomer(); //constructor call
         }else if(text.equals("Flight Details")){
             new FlightInfo();
         }else if(text.equals("Book Flight")){
             new BookFlight();
         }else if(text.equals("Journey Details")){
             new JourneyDetails();
         }else if(text.equals("Cancel Ticket")){
             new Cancel();
         }else if(text.equals("Boarding pass")){
             new BoardingPass();
         }
}
       
  
    public static void main(String[] args){
        new Home();
    }

}