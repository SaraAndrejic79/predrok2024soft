/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */
public class Prevod {
    private int id;
    private Jezik jezik;
    private Srb_rec rec;
    private String prevod;

    public Prevod() {
    }

    public Prevod(int id, Jezik jezik, Srb_rec rec, String prevod) {
        this.id = id;
        this.jezik = jezik;
        this.rec = rec;
        this.prevod = prevod;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Jezik getJezik() {
        return jezik;
    }

    public void setJezik(Jezik jezik) {
        this.jezik = jezik;
    }

    public Srb_rec getRec() {
        return rec;
    }

    public void setRec(Srb_rec rec) {
        this.rec = rec;
    }

    public String getPrevod() {
        return prevod;
    }

    public void setPrevod(String prevod) {
        this.prevod = prevod;
    }

    @Override
    public String toString() {
        return prevod; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
     
    
}
