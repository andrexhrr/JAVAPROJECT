/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objetos;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class RegistroVenta {
    
    private String vendedor;
    private String nombre;
    private String apellido;
    private String cedula;
    private String telefono;
    private String marca;
    private String modelo;
    private String año;
    private int precio;
    private String formaPago;
    private String fecha;

    public RegistroVenta(String nombre, String apellido, String cedula, String telefono,
                         String marca, String modelo, String año, int precio, String formaPago, String vendedor) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.telefono = telefono;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precio = precio;
        this.formaPago = formaPago;
        this.fecha = new SimpleDateFormat("dd/MM/yyyy").format(Calendar.getInstance().getTime());
        this.vendedor = vendedor;
    }


    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getAño() {
        return año;
    }

    public int getPrecio() {
        return precio;
    }

    public String getFormaPago() {
        return formaPago;
    }

    public String getFecha() {
        return fecha;
    }
    
    public String getVendedor() {
        return vendedor;
    }
}

