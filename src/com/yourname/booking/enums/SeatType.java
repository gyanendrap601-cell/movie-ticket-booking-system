package com.yourname.booking.enums;

public enum SeatType {
    REGULAR(1.0), PREMIUM(1.5), RECLINER(2.2);

    private final double multiplier;

    SeatType(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }
}