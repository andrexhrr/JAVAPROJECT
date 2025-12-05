/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objetos;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Marca {
    private int id;
    private String marca;
    

    public Marca(int id,String marca) {
        this.id=id;
        this.marca = marca;
      
    }

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }
    
}