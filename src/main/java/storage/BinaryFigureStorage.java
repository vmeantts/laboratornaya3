package storage;

import geometry2d.Figure;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BinaryFigureStorage implements FigureStorage {

    @Override
    public void save(Path path, List<Figure> figures) throws IOException {
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(new ArrayList<>(figures));
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Figure> load(Path path) throws IOException {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            return (List<Figure>) ois.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Не удалось десериализовать список фигур", e);
        }
    }
}
