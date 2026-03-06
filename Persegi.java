/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum2;

/**
 *
 * @author nuwfa
 */
public class Persegi {
    private int p;
    private int l;

    public Persegi (int p, int l) {
        this.p = p;
        this.l = l;
    }
    
    public int getP(){
        return p;
    }
    
     public int getL(){
        return l;
    }
     
      public int getLuas(){
        return p * l;
    }
      
       public int getLuas(int sisi){
        this.p = sisi;
        return sisi * sisi;
    }
      
       public int getKeliling(){
        return 2 * (p + l);
    }
       
       public int getKeliling(int sisi){
        this.p = sisi;
        return 4 * sisi;
    }
}
