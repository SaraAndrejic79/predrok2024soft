/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import kontroler.Kontroler;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author User
 */
public class Konekcija {
    Connection conn;
    private static Konekcija inst;
    public static Konekcija getInst(){
      if(inst == null) inst= new Konekcija();
      return inst;
    }

    private Konekcija() {
        String url="jdbc:mysql://localhost:3306/saraPredrok2024";
        try {
            conn = DriverManager.getConnection(url, "root", "sara");      
            conn.setAutoCommit(false);

        } catch (SQLException ex) {
            Logger.getLogger(Konekcija.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    public Connection getConn() {
        return conn;
    }

    public void setConn(Connection conn) {
        this.conn = conn;
    }
    
}
