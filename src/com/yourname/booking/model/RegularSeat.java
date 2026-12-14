package com.yourname.booking.model;

import com.yourname.booking.enums.SeatType;

public class RegularSeat extends Seat {
    public RegularSeat(String seatId) {
        super(seatId, SeatType.REGULAR);
    }

    @Override
    public double getPrice(double basePrice) {
        return basePrice * getType().getMultiplier();
    }
}