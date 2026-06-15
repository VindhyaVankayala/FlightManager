package com.airline.manager.model.seat;

import java.util.HashSet;
import java.util.Set;

public class SeatsGenerator {

	public Set<Seat> createSeats(int rows, int seatsInRow, int firstRowNumber) {
		//return new HashSet<>(); // TODO: Implement
		Set<Seat> seats = new HashSet<>();
		for(int i = firstRowNumber; i < firstRowNumber + rows; i++) {
			for (int j = 0; j < seatsInRow; j++) {
				char seatLetter = (char) ('A' + j);
				seats.add(new Seat(i + String.valueOf(seatLetter)));
			}
		}
		return seats;

	}
}
