package com.yourname.booking.model;

import com.yourname.booking.enums.SeatType;

public class PremiumSeat extends Seat {
    public PremiumSeat(String seatId) {
        super(seatId, SeatType.PREMIUM);
    }

    @Override
    public double getPrice(double basePrice) {
        return basePrice * getType().getMultiplier();
    }
}