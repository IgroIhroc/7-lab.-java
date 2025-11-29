package ua.serialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import ua.exceptions.DataSerializationException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Serializer {

    private static final Logger logger = Logger.getLogger(Serializer.class.getName());

    private final ObjectMapper jsonMapper;
    private final ObjectMapper yamlMapper;

    public Serializer() {
        this.jsonMapper = new ObjectMapper();
        this.yamlMapper = new ObjectMapper(new YAMLFactory());
    }

    public <T> void writeJson(List<T> data, Path path, Class<T> type) {
        try {
            logger.info("Saving JSON to " + path);
            jsonMapper.writerFor(jsonMapper.getTypeFactory()
                    .constructCollectionType(List.class, type))
                    .writeValue(path.toFile(), data);
            logger.info("JSON saved: " + path);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error writing JSON", e);
            throw new DataSerializationException("Error writing JSON to " + path, e);
        }
    }

    public <T> List<T> readJson(Path path, Class<T> type) {
        try {
            logger.info("Loading JSON from " + path);
            List<T> result = jsonMapper.readValue(path.toFile(),
                    jsonMapper.getTypeFactory().constructCollectionType(List.class, type));
            logger.info("JSON loaded: " + path);
            return result;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error reading JSON", e);
            throw new DataSerializationException("Error reading JSON from " + path, e);
        }
    }

    public <T> void writeYaml(List<T> data, Path path, Class<T> type) {
        try {
            logger.info("Saving YAML to " + path);
            yamlMapper.writerFor(yamlMapper.getTypeFactory()
                    .constructCollectionType(List.class, type))
                    .writeValue(path.toFile(), data);
            logger.info("YAML saved: " + path);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error writing YAML", e);
            throw new DataSerializationException("Error writing YAML to " + path, e);
        }
    }

    public <T> List<T> readYaml(Path path, Class<T> type) {
        try {
            logger.info("Loading YAML from " + path);
            List<T> result = yamlMapper.readValue(path.toFile(),
                    yamlMapper.getTypeFactory().constructCollectionType(List.class, type));
            logger.info("YAML loaded: " + path);
            return result;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error reading YAML", e);
            throw new DataSerializationException("Error reading YAML from " + path, e);
        }
    }
}
