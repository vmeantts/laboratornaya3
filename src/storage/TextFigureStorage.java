package storage;

import geometry2d.Figure;
import geometry2d.Circle;
import geometry2d.Rectangle;
import exceptions.InvalidFigureRecordException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TextFigureStorage implements FigureStorage {

    @Override
    public List<Figure> read(Path path)
            throws IOException, InvalidFigureRecordException {

        List<Figure> figures = new ArrayList<>();

        try (var reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(";", -1);

                    Figure figure;

                    if (parts[0].equalsIgnoreCase("CIRCLE")) {

                        if (parts.length != 2) {
                            throw new IllegalArgumentException(
                                    "Для круга требуется один параметр"
                            );
                        }

                        double radius = Double.parseDouble(parts[1]);
                        figure = new Circle(radius);

                    } else if (parts[0].equalsIgnoreCase("RECTANGLE")) {

                        if (parts.length != 3) {
                            throw new IllegalArgumentException(
                                    "Для прямоугольника требуется два параметра"
                            );
                        }

                        double width = Double.parseDouble(parts[1]);
                        double height = Double.parseDouble(parts[2]);

                        figure = new Rectangle(width, height);

                    } else {
                        throw new IllegalArgumentException(
                                "Неизвестный тип фигуры: " + parts[0]
                        );
                    }

                    figures.add(figure);

                } catch (RuntimeException e) {

                    InvalidFigureRecordException exception =
                            new InvalidFigureRecordException(
                                    "Ошибка в строке " + lineNumber +
                                            ": " + e.getMessage(),
                                    e
                            );

                    System.out.println(exception.getMessage());
                }
            }

        } finally {
            System.out.println("Чтение текстового файла завершено.");
        }

        return figures;
    }

    @Override
    public void write(Path path, List<Figure> figures)
            throws IOException {

        List<String> lines = new ArrayList<>();

        for (Figure figure : figures) {

            if (figure instanceof Circle circle) {
                lines.add("CIRCLE;" + circle.getRadius());

            } else if (figure instanceof Rectangle rectangle) {
                lines.add("RECTANGLE;" +
                        rectangle.getWidth() + ";" +
                        rectangle.getHeight());
            }
        }

        Files.write(path, lines, StandardCharsets.UTF_8);
    }
}
