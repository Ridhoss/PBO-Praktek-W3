/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.model;

/**
 *
 * @author RIDHO
 */
public class Pegawai {

    private String nama;
    private int idpekerja;
    private int gaji;
    private String departement;

    public Pegawai(int idpekerja, String nama, String departement, int gaji) {
        this.idpekerja = idpekerja;
        this.nama = nama;
        this.gaji = gaji;
        this.departement = departement;
    }

    public String getNama() {
        return nama;
    }

    public String getDepartement() {
        return departement;
    }

    public int getId() {
        return idpekerja;
    }

    public int getGaji() {
        return gaji;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public void setId(int idpekerja) {
        this.idpekerja = idpekerja;
    }

    public void setGaji(int gaji) {
        this.gaji = gaji;
    }
}
