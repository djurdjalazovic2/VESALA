/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class PokreniServer extends Thread{
    
    private List<ObradaKlijentskihZahteva> klijenti = new ArrayList<>();
    ServerSocket serverskiSoket;

    public List<ObradaKlijentskihZahteva> getKlijenti() {
        return klijenti;
    }

    
    @Override
    public void run() {
        try {
            serverskiSoket = new ServerSocket(9000);
            System.out.println("SOKET JE OTVOREN");
            
            while(true){
                Socket s = serverskiSoket.accept();
                System.out.println("KLIJENT JE POVEZAN");
                
                ObradaKlijentskihZahteva nit = new ObradaKlijentskihZahteva(s);
                nit.start();
                
            }
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
}
