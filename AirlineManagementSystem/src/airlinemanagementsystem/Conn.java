//JDBC CONNECTIVITY AND SuBMIT BUTOON PAR ACTION 
package airlinemanagementsystem;
import java.sql.*;
/**
 *
 * @author vaish
 */
public class Conn { //construcotr banange 
   // jis database ke saath connection chhaiye details daalo
     Connection c; //connection string hi for connection with java-sql
     Statement s;  //ye dono package sql ki hai toh import 
    public Conn(){
        try{ //JDBC conectivity 
            //**1.registerign driver use class and forname method for database connection
            //driver mamanger ko batat hai ki msql driver avaibl h 
            //
         Class.forName("com.mysql.cj.jdbc.Driver"); //yemsqldriver h 
         //2.create the connection string
         c=DriverManager.getConnection("jdbc:mysql://localhost:3306/airlinemanagementSystem","root","Vaishnavi");
         //3 cretae stament for that string Connection 
         s=c.createStatement();
         //4. run mysql query 
         
            
        } catch(Exception e){
        e.printStackTrace(); // connecton mein sql se agar kch issue aaye toh run this 
    }
        
    }
    
}
