package ua.repository;

import ua.model.Team;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TeamRepository {
    private final List<Team> items = new ArrayList<>();

    public void add(Team t) { items.add(t); }

    public List<Team> getAll() { return Collections.unmodifiableList(items); }

    public int size() { return items.size(); }
}
