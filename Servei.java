/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

/**
 *
 * @author jhens
 */
public class Servei {
    
    private String idServei;
    private String descripcio;
    private double preu;

    public Servei(String idServei, String descripcio, double preu) {
        this.idServei = idServei;
        this.descripcio = descripcio;
        this.preu = preu;
    }

    public String getIdServei() {
        return idServei;
    }

    public void setIdServei(String idServei) {
        this.idServei = idServei;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public double getPreu() {
        return preu;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    @Override
    public String toString() {
        return "Servei{" + "idServei=" + idServei + ", descripcio=" + descripcio + ", preu=" + preu + '}';
    }
    
    
    
}
