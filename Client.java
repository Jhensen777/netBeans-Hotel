/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

/**
 *
 * @author jhens
 */
public class Client {
    
    private String NIF;
    private String nom;
    private int edad;
    private String nacionalidad;

    public Client(String NIF, String nom, int edad, String nacionalidad) {
        this.NIF = NIF;
        this.NIF = NIF;
        this.nom = nom;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
    }

    public String getNIF() {
        return NIF;
    }

    public void setNIF(String NIF) {
        this.NIF = NIF;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    @Override
    public String toString() {
        return "Client{" + "NIF=" + NIF + ", nom=" + nom + ", edad=" + edad + ", nacionalidad=" + nacionalidad + '}';
    }
    
    
    
    
}
