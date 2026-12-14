package com.yourname.booking.model;

import com.yourname.booking.enums.SeatType;

public abstract class Seat {
    private final String seatId;
    private final SeatType type;
    private boolean booked;

    protected Seat(String seatId, SeatType type) {
        this.seatId = seatId;
        this.type = type;
    }

    public abstract double getPrice(double basePrice);

    public String getSeatId() { return seatId; }
    public SeatType getType() { return type; }
    public boolean isBooked() { return booked; }

    public void book() { booked = true; }
    public void release() { booked = false; }

    @Override
    public String toString() {
        return seatId + " (" + type + ")";
    }
}