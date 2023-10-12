package cs211.project.services;

import java.net.URI;
import java.net.URL;
import java.net.URISyntaxException;

import java.nio.file.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import java.io.IOException;

public class FXResourceLoader implements Loader<Path> {
    public FXResourceLoader() { }

    @Override
    public List<Path> load(String path) {
        try {
            final URI uri = (new Object() {}).getClass().getResource(path).toURI();
            Path p;

            if (uri.getScheme().equals("jar")) {
                FileSystem fileSystem;
                try {
                    fileSystem = FileSystems.newFileSystem(uri, Collections.emptyMap());
                } catch (FileSystemAlreadyExistsException e) {
                    fileSystem = FileSystems.getFileSystem(uri);
                }

                p = fileSystem.getPath(path);
            } else {
                p = Paths.get(uri);
            }

            Stream<Path> walk = Files.walk(p, 1);

            return walk.filter(Files::isRegularFile).toList();
        } catch (URISyntaxException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
