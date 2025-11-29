package ua.model;

import ua.enums.PlayerPosition;

public class Player {

    private String firstName;
    private String lastName;
    private PlayerPosition position;
    private int number;

    public Player() {}

    public Player(String firstName, String lastName, PlayerPosition position, int number) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.number = number;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public PlayerPosition getPosition() {
        return position;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + position + "), №" + number;
    }
}
