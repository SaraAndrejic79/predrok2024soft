/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */
public class Jezik {
    private int id;
    private String naziv;
    private String skraceniN;

    public Jezik() {
    }

    public Jezik(int id, String naziv, String skraceniN) {
        this.id = id;
        this.naziv = naziv;
        this.skraceniN = skraceniN;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getSkraceniN() {
        return skraceniN;
    }

    public void setSkraceniN(String skraceniN) {
        this.skraceniN = skraceniN;
    }

    @Override
    public String toString() {
        return naziv; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
