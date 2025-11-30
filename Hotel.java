/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author jhens
 */
public class Hotel {
static Scanner sc = new Scanner(System.in);
    /**
     */
    public static ArrayList<Client> clients = new ArrayList<>();
    public static ArrayList<Habitacio> habitacions = new ArrayList<>();
    public static ArrayList<Estada> estades = new ArrayList<>();
    public static ArrayList<Servei> serveis = new ArrayList<>();
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        serveis.add(new Servei("BUG", "Bugaderia", 20.0));
        serveis.add(new Servei("ESM", "Esmorzar", 7.0));
        serveis.add(new Servei("DIN", "Dinar", 15.0));
        serveis.add(new Servei("SOP", "Sopar", 25.0));
        
        int opcio = 0;
        
        while (opcio !=8){
            
            System.out.println("1. Alta nou Client");
            System.out.println("2. Llistar Clients");
            System.out.println("3. Modificar dades Clients");
            System.out.println("4. Submenu per Client");
            System.out.println("5. Alta habitacio");
            System.out.println("6. Llistar habitacions");
            System.out.println("7. Modificar habitacion");
            System.out.println("8. Sortir del sistema");
            
            if (sc.hasNextInt()) {
                opcio = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Introdueix un numero");
                sc.nextLine();
                opcio = 0;
            }
            
            switch (opcio) {
                case 1 -> altaClient();
                case 2 -> llistarClient();
                case 3 -> modificarClient();
                case 4 -> subMenuEstades();
                case 5 -> altaHabitacio();
                case 6 -> llistarHabitacio();
                case 7 -> modificarHabitacio();
                case 8 -> System.out.println("ADEU!!");
                default -> System.out.println("Num no encontrat! ");
            }
        }
      }
    //case 1
    public static void altaClient() {
        System.out.println("Entra NIF: ");
        String NIF = sc.nextLine();
        
        if (buscarClient(NIF) != null) {
            System.out.println("Ja existeix un client amb aquest NIF! ");
            return;
        }
        
        System.out.println("Entra nom: ");
        String nom = sc.nextLine();
        
        System.out.println("Entra edat: ");
        int edat = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Entra nacionalitat: ");
        String nacionalitat = sc.nextLine();
        
        Client nouClient = new Client (NIF, nom, edat, nacionalitat);
        clients.add(nouClient);
        
        System.out.println("Client afegit" + nouClient.toString());
  }
    //case 2
    public static void llistarClient() {
        
        for (Client c : clients){
            System.out.println(c.toString());
        }
      }
    //case 3
    public static void modificarClient() {
        System.out.println("Posa el NIF del client per Buscar");
        String NIF = sc.nextLine();
        
        Client clientModificat = null;
        
        boolean trobat = false;
        
        for (Client c : clients) {
            if (c.getNIF().equalsIgnoreCase(NIF)) {
                clientModificat = c;
                trobat = true;
                break;
            }
        }
            if (trobat) {
                System.out.println("Client trobat: ");
                System.out.println(clientModificat.toString());
                
                System.out.println("Introdueix novas dades: ");
                             
                System.out.println("Introdueix el nou nom");
                String nouNom = sc.nextLine();
                
                clientModificat.setNom(nouNom);
                
                System.out.println("Introdueix nou edat");
                int nouEdat = sc.nextInt();
                
                clientModificat.setEdad(nouEdat);
                
                System.out.println("Dades actualizades");
            }else {
                System.out.println("Client no trobat");
            }
  }
    //case 4
    public static void subMenuEstades(){
        int opcioSubmenu = 0;
        
        while (opcioSubmenu != 8) {
            System.out.println("----SUBMENU----");
            System.out.println("1. Checkin");
            System.out.println("2. Servei Bugaderia");
            System.out.println("3. Servei Esmorzar");
            System.out.println("4. Servei Dinar");
            System.out.println("5. Servei Sopar");
            System.out.println("6. Consultar import actual");
            System.out.println("7. Chekout");
            System.out.println("8. Sortir del SUBMENU");
            
            if (sc.hasNextInt()) {
                opcioSubmenu = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Error, si us plau introdueix un num");
                sc.nextLine();
                opcioSubmenu = 0;
                continue;
            }
            switch (opcioSubmenu) {
                case 1 -> checkin(); 
                case 2 -> serveiBugaderia(); 
                case 3 -> serveiEsmorzar(); 
                case 4 -> serveiDinar(); 
                case 5 -> serveiSopar(); 
                case 6 -> importGastat(); 
                case 7 -> checkout(); 
                case 8 -> System.out.println("Sortir del SUBMENU");
                default -> System.out.println("Num no encontrat ");
            }
        }
                
    }
    
    //4.1 Checkin
    public static void checkin() {
        System.out.println("Introdueix el NIF del client: ");
        String NIF = sc.nextLine();
        Client client = buscarClient(NIF);
        
        if (client == null) {
            System.out.println("Client no trobat.");
            return;
        }
        
        System.out.println("Introdueix el num d'habitació: ");
        int numHab = sc.nextInt();
        sc.nextLine();
        Habitacio habitacio = buscarHabitacio(numHab);
        
        if (habitacio == null) {
            System.out.println("Habitació no trobada.");
            return;
        }
        
        if (habitacio.isLluire() == true) {
            System.out.println("Aquesta habitacio ja està ocupada.");
            return;
        }
        
        habitacio.setLluire(true);
        
        
        Estada nouEstade = new Estada(client, numHab, habitacio.getPreuxnit());
        estades.add(nouEstade);
        
        System.out.println("Check-in realitzat amb exit! Habitacio " + numHab + " assignada a " + client.getNom());
        System.out.println("Hora d'entrada: " + nouEstade.getDataHoraEntrada());
    }
    
    //4.2 Bugaderia
    public static void serveiBugaderia() {
        System.out.println("Introdueix el número d'habitació de l'estada: ");
        int numHab = sc.nextInt();
        sc.nextLine();
        
        Estada estada = buscarEstada(numHab);
        Servei servei = buscarServei("BUG"); 
        
        if (estada == null) {
            System.out.println("No hi ha cap estada activa a l'habitació " + numHab);
            return;
        }
        
        if (servei == null) {
            System.out.println("Error: Servei de Bugaderia no trobat. Revisa la inicialització.");
            return;
        }
        
        estada.getServeis().add(servei);
        estada.setImportActualGastat(estada.getImportActualGastat() + servei.getPreu());
        
        System.out.println("Servei 'Bugaderia' afegit a l'habitació " + numHab);
        System.out.println("Import actualitzat: " + estada.getImportActualGastat() + "€");
    
    }
    
    //4.3 Esmorzar
    public static void serveiEsmorzar() {
        System.out.println("Introdueix el número d'habitacio de l'estada: ");
        int numHab = sc.nextInt();
        sc.nextLine();
        
        Estada estada = buscarEstada(numHab);
        Servei servei = buscarServei("ESM"); 
        
        if (estada == null) {
            System.out.println("No hi ha cap estada activa a l'habitació " + numHab);
            return;
        }
        
        if (servei == null) {
            System.out.println("Error: Servei d'Esmorzar no trobat. Revisa la inicialització.");
            return;
        }
        
        estada.getServeis().add(servei);
        estada.setImportActualGastat(estada.getImportActualGastat() + servei.getPreu());
        
        System.out.println("Servei 'Esmorzar' afegit a l'habitacio " + numHab);
        System.out.println("Import actualitzat: " + estada.getImportActualGastat() + "€");
    }
    
    //4.4 Dinar
    public static void serveiDinar() {
        System.out.println("Introdueix el numero d'habitació de l'estada: ");
        int numHab = sc.nextInt();
        sc.nextLine();
        
        Estada estada = buscarEstada(numHab);
        Servei servei = buscarServei("DIN"); 
        
        if (estada == null) {
            System.out.println("No hi ha cap estada activa a l'habitacio " + numHab);
            return;
        }
        
        if (servei == null) {
            System.out.println("Error: Servei de Dinar no trobat. Revisa la inicialitzacio.");
            return;
        }
        
        estada.getServeis().add(servei);
        estada.setImportActualGastat(estada.getImportActualGastat() + servei.getPreu());
        
        System.out.println("Servei 'Dinar' afegit a l'habitacio " + numHab);
        System.out.println("Import actualitzat: " + estada.getImportActualGastat() + "€");
    
    }
    
    //4.5 Sopar
    public static void serveiSopar() {
        System.out.println("Introdueix el num d'habitació de l'estada: ");
        int numHab = sc.nextInt();
        sc.nextLine();
        
        Estada estada = buscarEstada(numHab);
        Servei servei = buscarServei("SOP"); 
        
        if (estada == null) {
            System.out.println("No hi ha cap estada activa a l'habitacio " + numHab);
            return;
        }
        
        if (servei == null) {
            System.out.println("Error: Servei de Sopar no trobat. Revisa la inicialitzacio.");
            return;
        }
        
        estada.getServeis().add(servei);
        estada.setImportActualGastat(estada.getImportActualGastat() + servei.getPreu());
        
        System.out.println("Servei 'Sopar' afegit a l'habitacio " + numHab);
        System.out.println("Import actualitzat: " + estada.getImportActualGastat() + "€");
    
    }
    
    //4.6 Import Gastat
    public static void importGastat() {
    System.out.println("Introdueix el num d'habitacio de l'estada: ");
    int numHab = sc.nextInt();
    sc.nextLine();
    
    Estada estada = buscarEstada(numHab);
    
    if (estada == null) {
        System.out.println("No hi ha cap estada activa a l'habitacio " + numHab);
        return;
    }
    
    Habitacio habitacio = buscarHabitacio(numHab);
    double preuNit = (habitacio != null) ? habitacio.getPreuxnit() : 0.0;
            
    double costServeis = estada.getImportActualGastat() - preuNit; 
        
    double totalActual = preuNit + costServeis; 
    
    System.out.println("--- DETALLS D'ESTADA ACTIVA (Habitacio " + numHab + ") ---");
    System.out.println("Client: " + estada.getClient().getNom());
    System.out.println("Cost Habitacio: " + preuNit + "€"); 
    System.out.println("Cost Serveis Addicionals: " + costServeis + "€");
    System.out.println("IMPORT TOTAL ACTUAL: " + totalActual + "€");
}
    
    //4.7 Checkout
    public static void checkout() {
    System.out.println("Introdueix el num d'habitació per finalitzar l'estada: ");
    int numHab = sc.nextInt();
    sc.nextLine();
    
    Estada estada = buscarEstada(numHab);
    Habitacio habitacio = buscarHabitacio(numHab);
    
    if (estada == null) {
        System.out.println("No hi ha cap estada activa a l'habitacio " + numHab);
        return;
    }
    
    double preuNit = (habitacio != null) ? habitacio.getPreuxnit() : 0.0;
    
    LocalDateTime entrada = estada.getDataHoraEntrada();
    LocalDateTime sortida = LocalDateTime.now();
    estada.setDataHoraSalida(sortida);
    
    
    double costHabitacio = preuNit; 
    double costServeis = estada.getImportActualGastat() - preuNit; 
    double facturaFinal = costHabitacio + costServeis;
    
    estada.setFacturaFinal(facturaFinal);
    estada.setImportActualGastat(0.0); 
    estada.setPagada(true); 
        
    if (habitacio != null) {
         habitacio.setLluire(false);
    }
    
    System.out.println(" FACTURA FINAL ");
    System.out.println("Client: " + estada.getClient().getNom() + " (NIF: " + estada.getClient().getNIF() + ")");
    System.out.println("Habitacio: " + numHab);
    System.out.println("Entrada: " + entrada);
    System.out.println("Sortida: " + sortida);
    System.out.println("Cost habitacio: " + costHabitacio + "€ (" + preuNit + "€ per una nit)"); 
    System.out.println("Cost Serveis: " + costServeis + "€");
    System.out.println("======================================");
    System.out.println("TOTAL A PAGAR: " + facturaFinal + "€");
    System.out.println("Checkout realitzat. Habitacio " + numHab + " alliberada.");
}
   
    //case 5
    public static void altaHabitacio(){
        System.out.println("Escriu num de habitacio");
        int numHab = sc.nextInt();
        
        if (buscarHabitacio(numHab) != null){
            System.out.println("Habitacio ocupat");
            sc.nextLine();
            return;
        }
            System.out.println("Posa el preu per nit: ");
            double preuHab = sc.nextDouble();
            sc.nextLine();
            
            Habitacio novaHabitacio = new Habitacio(numHab, preuHab);
            habitacions.add(novaHabitacio);
            System.out.println(novaHabitacio.toString());
    }
    //case 6
    public static void llistarHabitacio(){
        for (Habitacio h : habitacions){
            System.out.println(h.toString());
        }
    }
    //case 7
    public static void modificarHabitacio(){
        System.out.println("Posa el num de habitacio per buscar");
        int numHab = sc.nextInt();
        sc.nextLine();
        
        Habitacio habModificat = buscarHabitacio(numHab);
        
        boolean trobat = false;

            for (Habitacio H : habitacions) {
            if (H.getNumHabitacio() == numHab) 
                habModificat = H;
                trobat = true;
                break;
                }
                                    
            if (trobat) {
              System.out.println("Habitacio trobat");
              System.out.println(habModificat.toString());
                        
              System.out.println("Introduir nuevas dades: ");
                                    
              System.out.println("Introdueix nou num de habitacio");
              int nouNum = sc.nextInt();
                        
              habModificat.setNumHabitacio(nouNum);
                        
              System.out.println("Introdueix nou preu x nit ");
              double nouPreu = sc.nextDouble();
                        
              habModificat.setPreuxnit(nouPreu);
                        
              System.out.println("Dades actualizadades");
                        
            } else {
              System.out.println("habitacio no trobat");
            }
    }
    
    
    
    public static Client buscarClient(String NIF) {
        for (Client c : clients) {
            if (c.getNIF().equalsIgnoreCase(NIF)) {
                return c;
            }
        }
        return null;
    }
    
    
    public static Habitacio buscarHabitacio(int numHab){
        for (Habitacio h : habitacions) {
            if (h.getNumHabitacio() == numHab) {
                return h;
            }
        }
        return null;
    }
    
    
    public static Estada buscarEstada(int numHab) {
        for (Estada e : estades) {
            if (e.getNumHabitacio() == numHab) {
                return e;
            }
        }
        return null;
    }
    public static Servei buscarServei(String idServei) {
        for (Servei s : serveis) {
            if (s.getIdServei().equalsIgnoreCase(idServei)) {
                return s;
            }
        }
        return null;
    }
    
}
