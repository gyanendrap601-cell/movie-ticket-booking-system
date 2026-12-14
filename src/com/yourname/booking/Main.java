package com.yourname.booking;

import com.yourname.booking.model.*;

public class Main {
    public static void main(String[] args) {
        Seat[] seats = { new RegularSeat("A1"), new PremiumSeat("D1"), new RecliningSeat("F1") };
        for (Seat s : seats) {
            System.out.printf("%s -> %.2f%n", s, s.getPrice(200.0));
        }
    }
}