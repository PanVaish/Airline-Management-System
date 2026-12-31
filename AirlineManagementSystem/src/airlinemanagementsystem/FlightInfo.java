
package airlinemanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;


public class FlightInfo extends JFrame{
    
    public FlightInfo(){ //constuctor
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JTable table=new JTable();//screen kupar run krne  k liye jtable class
        //ab mujhe yaha neeche par action chhaiye ki jaise hi ye table hit karega ye class chlha 
        //mujhe table ka value chhaiye jo databse se hai 
        try{
            Conn conn=new Conn();
         //ddl command(s.executeQuery) query lene ke liye 
            ResultSet rs=conn.s.executeQuery("Select * from flight");
            //ab flighttable k jo table data h woh yaha insert krna h  manually withoutman dono kr skte h 
            table.setModel(DbUtils.resultSetToTableModel(rs)); //resultset k tabledata ban gaya par isko hamko jtable mein dalnahai 
            //uske liye hm setmodel k use krteh  ye jar se hua 
           //manually aise kr skteh aise yaa ham jarfileki madad se krnenge
//        2darray=[rows][cols];
//        rows,col=0; 
//        for(){
//        for(){
//            arr[row][col]=data;
//            col++
//        }
//        row++;} 
    }
        catch(Exception e){
            e.printStackTrace();
        }
        
        //scroll bar add krne k liye table mein
        JScrollPane jsp=new JScrollPane(table);   
        table.setBounds(0,0,800,500);
        add(table);
        add(jsp);
        
        setSize(800,500);
        setLocation(400,200);
        setVisible(true);
    }

    public static void main(String[] args){
         new FlightInfo();//class k object called as anynymous aboject(jaha futue mein uska jajrurat na ho ) 
        
    
    
    
    
    }
}