package storage;

import geometry2d.Figure;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BinaryFigureStorage implements FigureStorage {

    @Override
    public List<Figure> read(Path path)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(path.toFile()))) {

            Object object = input.readObject();

            if (!(object instanceof List<?> list)) {
                throw new IOException(
                        "Файл не содержит список фигур."
                );
            }

            List<Figure> figures = new ArrayList<>();

            for (Object element : list) {

                if (!(element instanceof Figure figure)) {
                    throw new IOException(
                            "В списке обнаружен объект, не являющийся фигурой."
                    );
                }

                figures.add(figure);
            }

            return figures;
        }
    }

    @Override
    public void write(Path path, List<Figure> figures)
            throws IOException {

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(path.toFile()))) {

            output.writeObject(figures);
        }
    }
}
