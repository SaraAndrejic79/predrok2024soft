/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import baza.DBB;
import java.util.List;
import model.Jezik;
import model.Prevod;
import model.Srb_rec;

/**
 *
 * @author User
 */
public class Kontroler {
    DBB dbb;
    private static Kontroler inst;
    public static Kontroler getInst(){
      if(inst == null) inst= new Kontroler();
      return inst;
    }

    private Kontroler() {
        dbb= new DBB();
    }

    public List<Srb_rec> ucitajReci() {
         return dbb.ucitajReci();
    }

    public List<Jezik> ucitajJezike() {
         return dbb.ucitajJezike();
    }

    public List<Prevod> ucitajPrevode(Srb_rec rec) {
           return dbb.ucitajPrevode(rec);
    }

    public void obrisiPrevode(List<Prevod> lista) {
            dbb.obrisiPrevode(lista);
    }
    
    
}
