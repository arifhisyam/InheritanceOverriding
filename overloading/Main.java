/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package overloading;

import inheritance.SegitigaSamaKaki;

/**
 *
 * @author Asus
 */
public class Main {

  public static void main(String []args) {
      inheritance.Lingkaran l = new inheritance.Lingkaran(14);
      l.hitungLuas();
      l.hitungKeliling();
      l.tampilData();
      System.out.println("------------------------");
      
      SegitigaSamaKaki sg = new SegitigaSamaKaki(8,3);
      sg.hitungLuas();
      sg.hitungKeliling();
      sg.tampilData();
      System.out.println("------------------------");
      
      inheritance.SegiEmpat se = new inheritance.SegiEmpat(5,8);
      se.hitungLuas();
      se.hitungKeliling();
      se.tampilData();
   
  }
    
}
