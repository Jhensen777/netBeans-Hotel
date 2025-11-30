/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;

/**
 *
 * @author jhens
 */
public class Habitacio {
    
    private int numHabitacio;
    private double preuxnit;
    private boolean lluire = false;

    public Habitacio(int numHabitacio, double preuxnit) {
        this.numHabitacio = numHabitacio;
        this.preuxnit = preuxnit;
    }

    public int getNumHabitacio() {
        return numHabitacio;
    }

    public void setNumHabitacio(int numHabitacio) {
        this.numHabitacio = numHabitacio;
    }

    public double getPreuxnit() {
        return preuxnit;
    }

    public void setPreuxnit(double preuxnit) {
        this.preuxnit = preuxnit;
    }

    public boolean isLluire() {
        return lluire;
    }

    public void setLluire(boolean lluire) {
        this.lluire = lluire;
    }

    @Override
    public String toString() {
        return "Habitacio{" + "numHabitacio=" + numHabitacio + ", preuxnit=" + preuxnit + ", lluire=" + lluire + '}';
    }
    
    
    
}
