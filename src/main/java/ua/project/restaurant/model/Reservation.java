package ua.project.restaurant.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {

    private static int counter = 1;

    private int id;
    private int tableNumber;
    private String customerName;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean active;

    public Reservation(int tableNumber,
                       String customerName,
                       LocalDate date,
                       LocalTime startTime,
                       LocalTime endTime) {

        this.id = counter++;
        this.tableNumber = tableNumber;
        this.customerName = customerName;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        active = false;
    }

    // 🔥 Перевірка перетину часу
    public boolean overlaps(LocalTime start, LocalTime end) {
        return start.isBefore(endTime) && end.isAfter(startTime);
    }

    @Override
    public String toString() {
        return "ID " + id +
                " | Столик " + tableNumber +
                " | " + customerName +
                " | " + date +
                " " + startTime + "-" + endTime +
                (active ? " ✅" : " ❌");
    }
}
