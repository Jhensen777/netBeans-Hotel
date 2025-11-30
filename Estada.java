/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *
 * @author jhens
 */
public class Estada {
    
    private Client client;
    private int numHabitacio;
    private LocalDateTime dataHoraEntrada;
    private LocalDateTime dataHoraSalida;
    private ArrayList<Servei> serveis = new ArrayList<>();
    private double importActualGastat;
    private double facturaFinal;
    private boolean pagada;
    
    //String str = "2025-11-25 9:30"; DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-mm-dd"); LocalDateTime dateTime = LocalDateTime.parse(str, formatter);
    
    LocalDateTime horaEntrada;

    public Estada(Client client, int numHabitacio, double importActualGastat) {
        this.client = client;
        this.numHabitacio = numHabitacio;
        this.dataHoraEntrada = LocalDateTime.now();
        this.dataHoraSalida = LocalDateTime.now();
        this.importActualGastat = importActualGastat;
        this.facturaFinal = facturaFinal;
        this.pagada = pagada;
        this.horaEntrada = horaEntrada;
        
        
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public int getNumHabitacio() {
        return numHabitacio;
    }

    public void setNumHabitacio(int numHabitacio) {
        this.numHabitacio = numHabitacio;
    }

    public LocalDateTime getDataHoraEntrada() {
        return dataHoraEntrada;
    }

    public void setDataHoraEntrada(LocalDateTime dataHoraEntrada) {
        this.dataHoraEntrada = dataHoraEntrada;
    }

    public LocalDateTime getDataHoraSalida() {
        return dataHoraSalida;
    }

    public void setDataHoraSalida(LocalDateTime dataHoraSalida) {
        this.dataHoraSalida = dataHoraSalida;
    }

    public ArrayList<Servei> getServeis() {
        return serveis;
    }

    public void setServeis(ArrayList<Servei> serveis) {
        this.serveis = serveis;
    }

    public double getImportActualGastat() {
        return importActualGastat;
    }

    public void setImportActualGastat(double importActualGastat) {
        this.importActualGastat = importActualGastat;
    }

    public double getFacturaFinal() {
        return facturaFinal;
    }

    public void setFacturaFinal(double facturaFinal) {
        this.facturaFinal = facturaFinal;
    }

    public boolean isPagada() {
        return pagada;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalDateTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    

    @Override
    public String toString() {
        return "Estada{" + "client=" + client + ", numHabitacio=" + numHabitacio + ", dataHoraEntrada=" + dataHoraEntrada + ", dataHoraSalida=" + dataHoraSalida + ", servei=" + serveis + ", importActualGastat=" + importActualGastat + ", facturaFinal=" + facturaFinal + ", pagada=" + pagada + '}';
    }
    
    
    
    
    
}
