/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dialog;

import interface_noyau_fonctionnel.InterfaceNoyauFonctionnel;
import java.awt.EventQueue;
import java.time.LocalDate;
import presentation.FrameReservation;

public class DialogReservation {

    private FrameReservation frameReservation;
    private InterfaceNoyauFonctionnel inf;

    public DialogReservation(InterfaceNoyauFonctionnel inf) {
        this.inf = inf;
    }
    
    public void initDialog() {
        frameReservation = new FrameReservation();
        frameReservation.initFrame();
        frameReservation.setDialog(this);
        frameReservation.setVisible(true);
    }

    public void handleDateSelectedEvent(LocalDate selecteDate) {
//        inf.;
        frameReservation.enableTimeSelector();
    }

    public void handleTimeSelectedEvent(String time) {
//        inf.;
        frameReservation.enableNumberOfPeopleSelector();
    }

    public void handleNumOfPeopleSelectedEvent(int nbPeople) {
        LocalDate selectedDate = frameReservation.getSelectedDate();
        String selectedTime = frameReservation.getSelectedTime();
//        inf.;
        frameReservation.enableTableSelector();           
 
    }

    public void handleTableSelectedEvent(String selectedTable) {
        Boolean available = tableIsAvailable(selectedTable);
        
        LocalDate selectedDate = frameReservation.getSelectedDate();
        String selectedTime = frameReservation.getSelectedTime();
        int numOfPeople = frameReservation.getNumOfPeople(); 
        
        if (available) {
            frameReservation.enableValidateButton();            
        } else {
            // pop-up pour dire que la table est non dispo et choisir une autre
            System.out.println("La table " + selectedTable + " n'est pas disponible le " + selectedDate + " à " + selectedTime + " pour " + numOfPeople + " personnes.");
        }
    }

    public boolean tableIsAvailable(String selectedTable) {
        LocalDate selectedDate = frameReservation.getSelectedDate();
        String selectedTime = frameReservation.getSelectedTime();
        int numOfPeople = frameReservation.getNumOfPeople(); 
        
        String[] availableTables = inf.trouverTableDisponible(selectedDate.getDayOfMonth(), selectedDate.getMonthValue(), numOfPeople, selectedTime);
    
        boolean tableIsAvailable = false;
        for (String table : availableTables) {
            if (table.equals(selectedTable)) {
                tableIsAvailable = true;
                break;
            }
        }
        return tableIsAvailable;
    }
    
    public void handleCancelEvent() {
        frameReservation.disableEverySelector();
    }

    public String handleValidationEvent() {
        LocalDate selectedDate = frameReservation.getSelectedDate();
        String selectedTime = frameReservation.getSelectedTime();
        int numOfPeople = frameReservation.getNumOfPeople(); 
        String selectedTable = frameReservation.getSelectedTable();
        
        String message = ("Réservation effectuée pour la table " + selectedTable + " le " + selectedDate + " à " + selectedTime + " pour " + numOfPeople + " personnes.");
        return message;
    }

    /*---------------------------------------------------------------------------------------------------------------------------*/
    
    public static void main(String[] args) {
        DialogReservation dialog = new DialogReservation(new InterfaceNoyauFonctionnel());
        EventQueue.invokeLater(() -> {
            dialog.initDialog();
        });
    }

}
