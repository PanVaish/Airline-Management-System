
package airlinemanagementsystem;
import java.awt.Color;
import javax.swing.*; //j swing package se aat hai 
import java.awt.event.*; 
import java.sql.*;


public class Login extends JFrame implements ActionListener{ //J means- swingPACKAGE ki class
    //buuton locally declared hai globally declared karenge taaki dusre fucntion mein use kr paaye
    JButton submit,reset,close;
     //input field locall declare thi JTextfiled globall karna parega taaki reset par click 
        //kre toh ye buttons empty ho jaaye
    JTextField tfusername;
    JPasswordField tfpassword;
    public Login(){ //ye hamne login k construcotr banaya hai 
           getContentPane().setBackground(Color.WHITE); 
           setLayout(null); //default layout nh chhaiye
           
           JLabel lblusername=new JLabel("Username"); //jlabel text likhne k liye
           lblusername.setBounds(20,20,100,20); //lblusername ban gaya login k element ban gaya
           add(lblusername);     //add function se screen par dikhega apletwindow par
           
            tfusername =new JTextField();   //  JTextField  //dibba input banan eke liye 
            tfusername.setBounds(130,20,200,20);
            add(tfusername);
           
           JLabel lblpassword=new JLabel("Password");
           lblpassword.setBounds(20,60,100,20); //lblusername ban gaya
           add(lblpassword);
           
            tfpassword =new JPasswordField();
            tfpassword.setBounds(130,60,200,20); //left top widht height 
            add(tfpassword); 
            
            reset =new JButton("Reset"); //jbutton likha hata diye global inistalise kr diye
            reset.setBounds(40,120,120,20);
            reset.addActionListener(this);
            add(reset);
            
            submit=new JButton("Submit");
            submit.setBounds(190,120,120,20);
            submit.addActionListener(this);
            add(submit);
            
            close=new JButton("Close");
            close.setBounds(140,160,120,20);
            close.addActionListener(this);
            add(close);
            
            // button action mein laane ke liye we implement buttonlistenser
             //events k package mein rhta hai ye 
            
            
            
            
           setSize(400,250); //horizontal and vertical
           setLocation(600,250); //left and top 
           setVisible(true); // frame ko dikahne ke liye 
           
       }
      @Override
        public void actionPerformed(ActionEvent ae){ //method overrinding (for implements actionlistener
             //button kya action formar kr rha hai isliye button par listender lagana parega 
             //taaki action perfrm ho paaye
         if(ae.getSource()==submit){ // get source bolta action kon se button se trigger hua hai
               //iske baad submit buton ke liye mujhe java ko database se connect krna paeega using jdbc
               String username=tfusername.getText(); //read krta hai value 
               String password=tfpassword.getText();
             try{ //ye walaham connection kholne  ke liye kar rahe hai database par call maar rhe h 
                 Conn c=new Conn(); //connection object banana parega
                   String query ="select * from login where username='"+username+"' and password='"+password+"'"; 
                   // query chalana parega jisse username or password dono likh paaaye ..table ka data fetch hoga
                  // username or password dono-- admin hai 
                  //ddl coommadn hai vlaues ko db se nikal rhe h 
                   ResultSet rs=c.s.executeQuery(query);
                   // database se records  result mein store kr diye resultsetclass mein
                   if(rs.next()){ //kya username password reutnr hua hau 
                       //agar ye sqlquery chal gaya username password wala toh home page par redirect krdo 
                       new Home();
                       setVisible(false);
                       
                   }else{
                       JOptionPane.showMessageDialog(null,"Inalid username or password");
                     // falase raha toh ye wala dialougue box appear krwa do
                     //Jopton pane class hai 
                       setVisible(false);
                       //or phir band kr dena
                   }
             }
             catch(Exception e){
                e.printStackTrace(); //console mein errork details print krdo
                }
             }
         else if(ae.getSource()==close){
             setVisible(false); //frame close ho jaayega ye buton press k baad
        }
          else if(ae.getSource()==reset){
             tfusername.setText("");
             tfpassword.setText("");

       }
}
      
        
  
    public static void main(String[] args){
        new Login();
    }

}

