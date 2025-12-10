/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Jezik;
import model.Prevod;
import model.Srb_rec;

/**
 *
 * @author User
 */
public class DBB {

    public List<Srb_rec> ucitajReci() {
        List<Srb_rec> lista= new ArrayList<>();
        String upit="SELECT * FROM srb_rec";
        try {
            Statement st= Konekcija.getInst().getConn().createStatement();
            
            ResultSet rs= st.executeQuery(upit);
            while(rs.next()){
             int id= rs.getInt("id");
             String naziv= rs.getString("naziv");
             
             Srb_rec rec= new Srb_rec(id, naziv);
             lista.add(rec);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DBB.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return lista;

    }

    public List<Jezik> ucitajJezike() {
  List<Jezik> lista= new ArrayList<>();
        String upit="SELECT * FROM jezik";
        try {
            Statement st= Konekcija.getInst().getConn().createStatement();
            
            ResultSet rs= st.executeQuery(upit);
            while(rs.next()){
             int id= rs.getInt("id");
             String naziv= rs.getString("naziv");
             String skrac= rs.getString("skraceniN");
             Jezik jezik= new Jezik(id, naziv,skrac);
             lista.add(jezik);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DBB.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return lista;    }

    public List<Prevod> ucitajPrevode(Srb_rec rec) {
          List<Prevod> lista = new ArrayList<>();
          String upit="SELECT * FROM prevod p JOIN  jezik j ON jezik_id= j.id JOIN srb_rec sr ON srb_id=sr.id WHERE sr.id=?";
          PreparedStatement ps;
        try {
            ps = Konekcija.getInst().getConn().prepareStatement(upit);     
            ps.setInt(1, rec.getId());
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
             int idP= rs.getInt("p.id");
             String prevod= rs.getString("prevod");
             
              int idJ= rs.getInt("j.id");
             String naziv= rs.getString("j.naziv");
             String skrac= rs.getString("skraceniN");
             Jezik jezik= new Jezik(idJ, naziv,skrac);
             
              int id= rs.getInt("sr.id");
             String nazivR= rs.getString("sr.naziv");
             
             Srb_rec recS= new Srb_rec(id, nazivR);
             Prevod p = new Prevod(idP, jezik, rec, prevod);
             lista.add(p);
            }

        } catch (SQLException ex) {
            Logger.getLogger(DBB.class.getName()).log(Level.SEVERE, null, ex);
        }
          
          
          
          return lista;
    }

    public void obrisiPrevode(List<Prevod> lista) {
        
        try { 
           String upit="DELETE FROM prevod WHERE srb_id=? AND jezik_id=?";
           PreparedStatement ps= Konekcija.getInst().getConn().prepareStatement(upit);

          for(Prevod p:lista){
            ps.setInt(1, p.getRec().getId());
            ps.setInt(2, p.getJezik().getId());
            
            ps.addBatch();
          }
           ps.executeBatch();
           Konekcija.getInst().getConn().commit();
        } catch (SQLException ex) {
            Logger.getLogger(DBB.class.getName()).log(Level.SEVERE, null, ex);
        }
          
    }
    
}
