package com.yourname.booking.model;

import com.yourname.booking.enums.SeatType;

public class RecliningSeat extends Seat {
    private static final double SERVICE_FEE = 50.0; // blanket + snack

    public RecliningSeat(String seatId) {
        super(seatId, SeatType.RECLINER);
    }

    @Override
    public double getPrice(double basePrice) {
        return basePrice * getType().getMultiplier() + SERVICE_FEE;
    }
}