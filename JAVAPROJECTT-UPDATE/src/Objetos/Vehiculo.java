/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objetos;

/**
 *
 * @author Arce
 */

public class Vehiculo {
    private int idVehiculo;
    private int idMarca;
    private String modelo;
    private int año;
    private String color;
    private double precio;
    private String foto;
    private int stock;

    // 🔹 Constructor vacío
  
    // 🔹 Constructor completo
    public Vehiculo(int idVehiculo, int idMarca, String modelo, int año, 
                    String color, double precio, String foto, int stock) {
        this.idVehiculo = idVehiculo;
        this.idMarca = idMarca;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
        this.precio = precio;
        this.foto = foto;
        this.stock = stock;
    }

    // 🔹 Getters y Setters
    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public int getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}

