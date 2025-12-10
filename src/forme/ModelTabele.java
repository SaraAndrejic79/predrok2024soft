/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Prevod;
import model.Srb_rec;

/**
 *
 * @author User
 */
class ModelTabele extends AbstractTableModel {
    List<Prevod> prevodi = new ArrayList();
    String[] kolone={"jezik","prevod"};

    public ModelTabele(List<Prevod> prevodi){
       this.prevodi=prevodi;
    }

    public List<Prevod> getPrevodi() {
        return prevodi;
    }

    public void setPrevodi(List<Prevod> prevodi) {
        this.prevodi = prevodi;
    }
    
    @Override
    public int getRowCount() {
        return prevodi.size();
    }

    @Override
    public int getColumnCount() {
         return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Prevod p= prevodi.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.getJezik();
            case 1:
                return p.getPrevod();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column]; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
