package storage;

import geometry2d.Figure;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface FigureStorage {
    void save(Path path, List<Figure> figures) throws IOException;
    List<Figure> load(Path path) throws IOException;
}
