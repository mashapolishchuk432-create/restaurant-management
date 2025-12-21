package ua.project.restaurant.service;

import ua.project.restaurant.model.Reservation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private List<Reservation> reservations = new ArrayList<>();

    public boolean reserveTable(int tableNumber,
                                String customerName,
                                LocalDate date,
                                LocalTime startTime,
                                LocalTime endTime) {

        // ❌ Некоректний час
        if (endTime.isBefore(startTime) || endTime.equals(startTime)) {
            return false;
        }

        // ❌ Перетин з існуючими резерваціями
        for (Reservation r : reservations) {
            if (r.getTableNumber() == tableNumber &&
                    r.getDate().equals(date) &&
                    r.isActive() &&
                    r.overlaps(startTime, endTime)) {
                return false;
            }
        }

        reservations.add(
                new Reservation(
                        tableNumber,
                        customerName,
                        date,
                        startTime,
                        endTime
                )
        );

        return true;
    }

    public void cancelReservation(int id) {
        reservations.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .ifPresent(Reservation::cancel);
    }

    public List<Reservation> getAllReservations() {
        return reservations;
    }
}
