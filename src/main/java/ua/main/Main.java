package ua.main;

import ua.config.SettingsLoader;
import ua.enums.PlayerPosition;
import ua.model.Player;
import ua.model.Team;
import ua.repository.PlayerRepository;
import ua.repository.TeamRepository;
import ua.serialization.Serializer;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        SettingsLoader settings = new SettingsLoader("config.properties");
        Serializer serializer = new Serializer();

        PlayerRepository playerRepository = new PlayerRepository();
        TeamRepository teamRepository = new TeamRepository();

        int count = settings.getInt("generate.count", 3);

        for (int i = 1; i <= count; i++) {
            Player p = new Player("Ім'я" + i, "Прізвище" + i, PlayerPosition.FORWARD, 10 + i);
            playerRepository.add(p);
        }

        teamRepository.add(new Team("Динамо", "Футбол"));
        teamRepository.add(new Team("Шахтар", "Футбол"));

        String playersJsonPath = settings.getString("players.json.path");
        String playersYamlPath = settings.getString("players.yaml.path");
        String teamsJsonPath = settings.getString("teams.json.path");
        String teamsYamlPath = settings.getString("teams.yaml.path");

        serializer.writeJson(playerRepository.getAll(), Path.of(playersJsonPath), Player.class);
        serializer.writeYaml(playerRepository.getAll(), Path.of(playersYamlPath), Player.class);
        serializer.writeJson(teamRepository.getAll(), Path.of(teamsJsonPath), Team.class);
        serializer.writeYaml(teamRepository.getAll(), Path.of(teamsYamlPath), Team.class);

        List<Player> restoredPlayersFromJson = serializer.readJson(Path.of(playersJsonPath), Player.class);
        List<Player> restoredPlayersFromYaml = serializer.readYaml(Path.of(playersYamlPath), Player.class);
        List<Team> restoredTeamsFromJson = serializer.readJson(Path.of(teamsJsonPath), Team.class);
        List<Team> restoredTeamsFromYaml = serializer.readYaml(Path.of(teamsYamlPath), Team.class);

        logger.info("Original players count: " + playerRepository.size());
        logger.info("Restored players from JSON: " + restoredPlayersFromJson.size());
        logger.info("Restored players from YAML: " + restoredPlayersFromYaml.size());

        logger.info("Original teams count: " + teamRepository.size());
        logger.info("Restored teams from JSON: " + restoredTeamsFromJson.size());
        logger.info("Restored teams from YAML: " + restoredTeamsFromYaml.size());

        System.out.println("Original players: " + playerRepository.getAll());
        System.out.println("Restored players from JSON: " + restoredPlayersFromJson);
        System.out.println("Restored players from YAML: " + restoredPlayersFromYaml);

        System.out.println("Original teams: " + teamRepository.getAll());
        System.out.println("Restored teams from JSON: " + restoredTeamsFromJson);
        System.out.println("Restored teams from YAML: " + restoredTeamsFromYaml);
    }
}
