package cs211.project.services;

import javafx.application.Application;

import java.net.URL;
import java.net.URISyntaxException;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import java.io.IOException;

public class FXResourceLoader implements Loader<Path> {
    private final Application application;

    public FXResourceLoader(Application application) {
        this.application = application;
    }

    @Override
    public List<Path> load(String path) {
        final URL url = application.getClass().getResource(path);

        try (Stream<Path> walk = Files.walk(Paths.get(Objects.requireNonNull(url).toURI()), 1)) {
            return walk.filter(Files::isRegularFile).toList();
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
