/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package FormulariosInternos;

import Objetos.RegistroVenta;
import Objetos.Marca;
import Objetos.InfoConexion;
import Objetos.Vehiculo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class JiFrmVentaCarro extends javax.swing.JInternalFrame {
    
    ArrayList<Marca> marcas;
    ArrayList<Vehiculo> vehiculos;
    ArrayList<RegistroVenta> registros;
    DefaultTableModel modeloTabla;
    InfoConexion conexion;
    int id;
    public JiFrmVentaCarro(int id) {
        initComponents();
        this.id=id;
        vehiculos=new ArrayList();
        comboMarcas.addActionListener(e -> filtrarModelosPorMarca());
        conexion=new InfoConexion();
        this.registros = registros;
        marcas = new ArrayList();
         comboCarros.removeAllItems();
         comboCarros.addItem("Seleccione...");
        llenarComboMarcas();
       
    }


    

   public void registrarVenta() {
    String nombre = txtNombre.getText();
    String apellido = txtApellido.getText();
    String cedula = txtCedula.getText();
    String telefono = txtTelefono.getText();
    int vehiculo=comboCarros.getSelectedIndex()-1;

    if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty() || telefono.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Complete los datos del cliente");
        return;
    }

    String formaPago = rbContado.isSelected() ? "Contado" :
                       rbCredito.isSelected() ? "Crédito" : "";

    if (formaPago.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Seleccione la forma de pago");
        return;
    }

    try (Connection con = DriverManager.getConnection(
            conexion.getUrl(), conexion.getUsername(), conexion.getPassword())) {

        int cantidad = 1; 
        PreparedStatement pstm = con.prepareCall("CALL registrarVenta(?, ?, ?, ?, ?, ?, ?, ?)");
        pstm.setString(1, nombre);
        pstm.setString(2, apellido);
        pstm.setString(3, cedula);
        pstm.setString(4, telefono);
        pstm.setInt(5, id);
        pstm.setInt(6, vehiculos.get(vehiculo).getIdVehiculo());
        pstm.setInt(7, cantidad);
        pstm.setString(8, formaPago);

        pstm.executeQuery();

        JOptionPane.showMessageDialog(this, "Venta registrada con éxito");

        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtTelefono.setText("");
        comboMarcas.setSelectedIndex(0);
        comboCarros.setSelectedIndex(0);
        rbContado.setSelected(false);
        rbCredito.setSelected(false);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
       
    }
}
   
    public void llenarComboMarcas() {
        try(Connection con = DriverManager.getConnection(conexion.getUrl(),
                conexion.getUsername(), conexion.getPassword())){
            comboMarcas.removeAllItems();
            comboMarcas.addItem("Seleccione");
            marcas.clear();
            Statement stm = con.createStatement();
            String query ="call  ObtenerMarcas()";
            ResultSet rs = stm.executeQuery(query);
            filtrarModelosPorMarca();
            while(rs.next()){
                int id =rs.getInt("id_marca");
                String nombre = rs.getString("nombre_marca");
                marcas.add(new Marca(id,nombre));
                comboMarcas.addItem(nombre);
            }
            
        }catch(SQLException e){
            
        }
}
 
    
public void filtrarModelosPorMarca() {
    try (Connection con = DriverManager.getConnection(conexion.getUrl(),
                conexion.getUsername(), conexion.getPassword())) {
      
        int marca = comboMarcas.getSelectedIndex() - 1;
        if (marca < 0 || marca >= marcas.size()) {
            return;
        }

        comboCarros.removeAllItems();
        comboCarros.addItem("Seleccione...");
        vehiculos.clear(); 

        PreparedStatement pstmn = con.prepareCall("CALL ObtenerModelosPorMarca(?)");
        pstmn.setInt(1, marcas.get(marca).getId());

        ResultSet rs = pstmn.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id_vehiculo");
            String modelo = rs.getString("modelo");
            int año = rs.getInt("año");
            String color = rs.getString("color");
            double precio = rs.getDouble("precio");
            int stock = rs.getInt("stock");

            // guardamos el objeto en la lista
            vehiculos.add(new Vehiculo(id, marcas.get(marca).getId(), modelo, año, color, precio, "", stock));

  
            comboCarros.addItem(modelo + " (" + año + ") - " + color);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar los vehículos: " + e.getMessage());
    }
}


   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGroup = new javax.swing.ButtonGroup();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtCedula = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        rbContado = new javax.swing.JRadioButton();
        comboCarros = new javax.swing.JComboBox<>();
        rbCredito = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        comboMarcas = new javax.swing.JComboBox<>();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        jLabel3.setText("Apellido");

        jLabel4.setText("Cedula");

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        jLabel1.setText("Seleccione un Auto");

        btnGroup.add(rbContado);
        rbContado.setText("Contado");

        comboCarros.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboCarros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboCarrosActionPerformed(evt);
            }
        });

        btnGroup.add(rbCredito);
        rbCredito.setText("Credito");

        jLabel5.setText("Forma de pago");

        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        jLabel2.setText("Nombre");

        jLabel6.setText("Telefono");

        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });

        jLabel7.setText("Seleccione La Marca");

        comboMarcas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboMarcas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboMarcasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46)
                        .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(jLabel2))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(40, 40, 40)
                                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(122, 122, 122)
                                .addComponent(jLabel6)
                                .addGap(119, 119, 119)
                                .addComponent(jLabel4))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(165, 165, 165)
                                .addComponent(jLabel5))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(279, 279, 279)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rbCredito)
                                    .addComponent(rbContado))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(comboCarros, 0, 237, Short.MAX_VALUE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel7)
                    .addComponent(comboMarcas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(68, 68, 68))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(jLabel4)
                    .addComponent(jLabel7))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboMarcas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(rbContado)
                        .addGap(7, 7, 7)
                        .addComponent(rbCredito))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboCarros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))))
                .addContainerGap(99, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
       
        if (txtNombre.getText().isEmpty() ||
            txtApellido.getText().isEmpty() ||
            txtCedula.getText().isEmpty() ||
            txtTelefono.getText().isEmpty()) {

            
            JOptionPane.showMessageDialog(null, "Por favor completa todos los campos antes de continuar.");

        }else {

             registrarVenta();


        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void comboMarcasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboMarcasActionPerformed
        
    }//GEN-LAST:event_comboMarcasActionPerformed

    private void comboCarrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboCarrosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboCarrosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btnGroup;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> comboCarros;
    private javax.swing.JComboBox<String> comboMarcas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JRadioButton rbContado;
    private javax.swing.JRadioButton rbCredito;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
