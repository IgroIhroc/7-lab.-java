package ua.model;

import java.util.List;

public class Team {

    private String name;
    private String sport;
    private List<Player> players;

    public Team() {}

    public Team(String name, String sport, List<Player> players) {
        this.name = name;
        this.sport = sport;
        this.players = players;
    }

    // Додатковий конструктор для Main
    public Team(String name, String sport) {
        this(name, sport, List.of());
    }

    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }

    public List<Player> getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        return name + " (" + sport + ")";
    }
}
