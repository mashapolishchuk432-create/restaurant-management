package ua.project.restaurant.service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ua.project.restaurant.model.Reservation;

public class ReservationService {
    private ObservableList<Reservation> reservations = FXCollections.observableArrayList();

    public void addReservation(String name, int table) {
        reservations.add(new Reservation(name, table));
    }

    public ObservableList<Reservation> getReservations() {
        return reservations;
    }
}
