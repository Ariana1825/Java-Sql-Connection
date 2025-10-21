/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SQL.Models;


import SQL.Connection.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
/**
 *
 * @author PC
 */
public class Consultas {

    public static void InsertarDatosProducto(String name, String description, Double price, int stock){
        try(Connection conn = conexion.getConexion()){
            String sql = "INSERT INTO Productos(name, description, price, stock) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            
            int filas = ps.executeUpdate();
            if(filas >0){
                JOptionPane.showMessageDialog(null,"Se agrego un producto.");
            }else{
                JOptionPane.showMessageDialog(null,"No se agrego ningun producto.");
            }
            
            ps.close();
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void EliminarFilaProducto(int id){
        try(Connection conn = conexion.getConexion()){
            String sql = "DELETE FROM Productos WHERE ProductoID = ?";
            try(PreparedStatement ps = conn.prepareStatement(sql)){

                ps.setInt(1,id); 
                
                int filas = ps.executeUpdate();
                
              if(filas >0){
                JOptionPane.showMessageDialog(null,"Se eliminó el producto indicado.");
            }else{
                JOptionPane.showMessageDialog(null,"No se eliminó ningún producto.");
            }
            
            ps.close();
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static void EditarFilaProducto(int Id, String tipoDato){
        try(Connection conn = conexion.getConexion()){
            
            String sql="";
            
            switch(tipoDato.toLowerCase()){
                    case "name":
                        sql= "UPDATE Productos SET Name = ? WHERE ProductoID=?";
                        break;
                    case "description":
                        sql= "UPDATE Productos SET Description = ? WHERE ProductoID=?";
                        break;
                    case "price":
                        sql= "UPDATE Productos SET Price = ? WHERE ProductoID=?";
                        break;
                    case "stock":
                        sql= "UPDATE Productos SET Stock = ? WHERE ProductoID=?";
                        break;
                    default:
                    JOptionPane.showMessageDialog(null, "Tipo de dato no válido.");
                    return;
                }
            
             String nuevoValor = JOptionPane.showInputDialog("Ingresa el nuevo valor para " + tipoDato + ":");
            
            try(PreparedStatement ps = conn.prepareStatement(sql)){
                
                
                if (tipoDato.equalsIgnoreCase("price") || tipoDato.equalsIgnoreCase("stock")) {
                ps.setDouble(1, Double.parseDouble(nuevoValor)); // primer parámetro: nuevo valor
            } else {
                ps.setString(1, nuevoValor);
            }

                ps.setInt(2,Id);
                
                int filas = ps.executeUpdate();
                
              if(filas >0){
                JOptionPane.showMessageDialog(null,"Se editó el producto indicado.");
            }else{
                JOptionPane.showMessageDialog(null,"No se editó ningún producto.");
            }
            
            ps.close();
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
    
    public static void InsertarDatosEmpleado(){
        try(Connection conn = conexion.getConexion()){
            String sql = "INSERT INTO Empleados(Name, Paternal_Surname, Maternal_Surname, Old, DNI, Cargo, Sueldo VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            String nombre = JOptionPane.showInputDialog("Ingresa el nombre del empleado.");
            String ApPaterno = JOptionPane.showInputDialog("Ingresa el apellido paterno del empleado.");
            String ApMaterno = JOptionPane.showInputDialog("Ingresa el apellido materno del empleado.");
            int Edad = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la edad del empleado."));
            String dni = JOptionPane.showInputDialog("Ingresa el DNI del empleado.");
            String cargo = JOptionPane.showInputDialog("Ingresa el cargo del empleado.");
            Double Salario = Double.parseDouble(JOptionPane.showInputDialog("Ingresa el salario del empleado."));
            
            Empleado e = new Empleado(nombre,ApPaterno, ApMaterno, Edad, dni, cargo, Salario);

            ps.setString(1, e.getName());
            ps.setString(2, e.getPaternal_Surname());
            ps.setString(3, e.getMaternal_Surname());
            ps.setInt(4, e.getOld());
            ps.setString(5,e.getDNI());
            ps.setString(6,e.getCargo());
            ps.setDouble(7, e.getSueldo());
            
            int filas = ps.executeUpdate();
            if(filas >0){
                JOptionPane.showMessageDialog(null,"Se agrego un empleado.");
            }else{
                JOptionPane.showMessageDialog(null,"No se agrego ningun empleado.");
            }
            
            ps.close();
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void EliminarFilaEmpleado(){
        try(Connection conn = conexion.getConexion()){
            String sql = "DELETE FROM Empleados WHERE EmpleadoID = ?";
            try(PreparedStatement ps = conn.prepareStatement(sql)){
                
                int empleadoID = Integer.parseInt(JOptionPane.showInputDialog("Agrega el id del empleado que deseas borrar."));
                ps.setInt(1,empleadoID); 
                
                int filas = ps.executeUpdate();
                
              if(filas >0){
                JOptionPane.showMessageDialog(null,"Se borró el empleado indicado.");
            }else{
                JOptionPane.showMessageDialog(null,"No se borró ningún empleado.");
            }
            
            ps.close();
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static void EditarFilaEmpleado(String tipoDato){
        try(Connection conn = conexion.getConexion()){
            
            String sql="";
            
            switch(tipoDato.toLowerCase()){
                    case "name":
                        sql= "UPDATE Empleados SET Name = ? WHERE EmpleadoID=?";
                        break;
                    case "paternal_surname":
                        sql= "UPDATE Empleados SET Paternal_Surname = ? WHERE EmpleadoID=?";
                        break;
                    case "maternal_surname":
                        sql= "UPDATE Empleados SET Maternal_Surname = ? WHERE EmpleadoID=?";
                        break;
                    case "old":
                        sql= "UPDATE Empleados SET Old = ? WHERE EmpleadoID=?";
                        break;
                    case "dni":
                        sql= "UPDATE Empleados SET DNI = ? WHERE EmpleadoID=?";
                        break;
                    case "cargo":
                        sql= "UPDATE Empleados SET Cargo = ? WHERE EmpleadoID=?";
                        break;
                    case "sueldo":
                        sql= "UPDATE Empleados SET Sueldo = ? WHERE EmpleadoID=?";
                        break;
                    default:
                    JOptionPane.showMessageDialog(null, "Tipo de dato no válido.");
                    return;
                }
            
             String nuevoValor = JOptionPane.showInputDialog("Ingresa el nuevo valor para " + tipoDato + ":");
            
            try(PreparedStatement ps = conn.prepareStatement(sql)){
                
                
                if (tipoDato.equalsIgnoreCase("sueldo")) {
                ps.setDouble(1, Double.parseDouble(nuevoValor)); // primer parámetro: nuevo valor
            } else {
                ps.setString(1, nuevoValor);
            }
                
                
                int productoID = Integer.parseInt(JOptionPane.showInputDialog("Agrega el id del producto que deseas editar."));
                ps.setInt(2,productoID);
                
                int filas = ps.executeUpdate();
                
              if(filas >0){
                JOptionPane.showMessageDialog(null,"Se editó el empleado indicado.");
            }else{
                JOptionPane.showMessageDialog(null,"No se editó ningún empleado.");
            }
            
            ps.close();
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void main(String[] args){
        try(Connection conn = conexion.getConexion()){
    
        if(conn != null){
            
            //Acá puedo utilizar los métodos 
           // InsertarDatosProductos();
            //EliminarFilaProducto();
            //EditarFilaProducto("nombre");
            
        }
    }catch(Exception e){
    e.printStackTrace();
}
    }
    
 
}
