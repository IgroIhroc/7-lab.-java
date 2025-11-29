package ua.repository;

import ua.model.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PlayerRepository {
    private final List<Player> items = new ArrayList<>();

    public void add(Player p) { items.add(p); }

    public List<Player> getAll() { return Collections.unmodifiableList(items); }

    public int size() { return items.size(); }
}
