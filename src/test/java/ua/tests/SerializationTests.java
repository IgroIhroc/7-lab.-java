package ua.tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import ua.serialization.Serializer;
import ua.model.Player;
import ua.enums.PlayerPosition;

import java.nio.file.*;
import java.util.List;

public class SerializationTests {

    @Test
    public void testJsonRoundTrip() throws Exception {

        Serializer serializer = new Serializer();

        List<Player> players = List.of(
                new Player("Test1", "Lastname1", PlayerPosition.GOALKEEPER, 1),
                new Player("Test2", "Lastname2", PlayerPosition.DEFENDER, 5)
        );

        Path path = Path.of("players_test.json");

        serializer.writeJson(players, path, Player.class);
        List<Player> restored = serializer.readJson(path, Player.class);

        assertEquals(players.size(), restored.size());
        Files.deleteIfExists(path);
    }

    @Test
    public void testYamlRoundTrip() throws Exception {

        Serializer serializer = new Serializer();

        List<Player> players = List.of(
                new Player("Test3", "Lastname3", PlayerPosition.FORWARD, 9)
        );

        Path path = Path.of("players_test.yaml");

        serializer.writeYaml(players, path, Player.class);
        List<Player> restored = serializer.readYaml(path, Player.class);

        assertEquals(players.size(), restored.size());
        Files.deleteIfExists(path);
    }
}
