/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SQL.Models;

/**
 *
 * @author PC
 */
public class Empleado {
    
    private int EmpleadoID;
    private String Name;
    private String Paternal_Surname;
    private String Maternal_Surname;
    private int Old;
    private String DNI;
    private String Cargo;
    private Double Sueldo;
    
    public Empleado(){}
    
    public Empleado(String Name, 
            String Paternal_Surname, 
            String Maternal_Surname, 
            int Old, 
            String DNI, 
            String Cargo, 
            Double sueldo
    ){
        this.Name = Name;
        this.Paternal_Surname = Paternal_Surname;
        this.Maternal_Surname = Maternal_Surname;
        this.Old = Old;
        this.DNI = DNI;
        this.Cargo = Cargo;
        this.Sueldo = Sueldo;
    }

    public int getEmpleadoID() {
        return EmpleadoID;
    }

    public void setEmpleadoID(int EmpleadoID) {
        this.EmpleadoID = EmpleadoID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getPaternal_Surname() {
        return Paternal_Surname;
    }

    public void setPaternal_Surname(String Paternal_Surname) {
        this.Paternal_Surname = Paternal_Surname;
    }

    public String getMaternal_Surname() {
        return Maternal_Surname;
    }

    public void setMaternal_Surname(String Maternal_Surname) {
        this.Maternal_Surname = Maternal_Surname;
    }

    public int getOld() {
        return Old;
    }

    public void setOld(int Old) {
        this.Old = Old;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getCargo() {
        return Cargo;
    }

    public void setCargo(String Cargo) {
        this.Cargo = Cargo;
    }

    public Double getSueldo() {
        return Sueldo;
    }

    public void setSueldo(Double Sueldo) {
        this.Sueldo = Sueldo;
    }
    
    
}
