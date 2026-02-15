/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import model.Slovo;
import transfer.KlijentskiZahtev;

/**
 *
 * @author admin
 */
public class Controller {
    
    private List<String> reci = new ArrayList<>();
    String odabranaRec = "";
    private static Controller instance; 
            
    private Controller(){
        
        reci.add("PETAO");
        reci.add("LOPTA");
        reci.add("TRAVA");
        reci.add("STARO");
        reci.add("KAMEN");
    }
    
    public static Controller getInstance(){
        if(instance == null)
            instance = new Controller();
        return instance;
    }

    public List<String> vratiListuReci() {
        return reci;
    }

    public void setOdabranaRec(String odabranaRec) {
        this.odabranaRec = odabranaRec;
    }

    public Slovo pogadjaj(Slovo s) {
      for(int i = 0 ;i<odabranaRec.length();i++){
          if(odabranaRec.charAt(i)==s.getSlovo()){
              s.setPozicija(i+1);
          }
      }
      return s;
    }
    
    
    
}
