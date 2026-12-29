package storage;

import exceptions.InvalidFigureParameterException;
import exceptions.InvalidFigureRecordException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TextFigureStorage implements FigureStorage {

    @Override
    public void save(Path path, List<Figure> figures) throws IOException {
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        List<String> lines = new ArrayList<>();
        for (Figure figure : figures) {
            if (figure instanceof Circle c) {
                lines.add("CIRCLE;" + c.getRadius());
            } else if (figure instanceof Rectangle r) {
                lines.add("RECTANGLE;" + r.getWidth() + ";" + r.getHeight());
            }
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    @Override
    public List<Figure> load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Figure> figures = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                figures.add(parseLine(line));
            } catch (InvalidFigureRecordException | InvalidFigureParameterException e) {
                System.err.println("Ошибка в строке " + (i + 1) + ": " + e.getMessage());
            }
        }
        return figures;
    }

    private Figure parseLine(String line) throws InvalidFigureRecordException {
        String[] parts = line.split(";");
        String type = parts[0].trim().toUpperCase();
        try {
            return switch (type) {
                case "CIRCLE" -> {
                    if (parts.length != 2) {
                        throw new InvalidFigureRecordException("Неверное количество полей для CIRCLE: " + line);
                    }
                    yield new Circle(Double.parseDouble(parts[1].trim()));
                }
                case "RECTANGLE" -> {
                    if (parts.length != 3) {
                        throw new InvalidFigureRecordException("Неверное количество полей для RECTANGLE: " + line);
                    }
                    yield new Rectangle(Double.parseDouble(parts[1].trim()), Double.parseDouble(parts[2].trim()));
                }
                default -> throw new InvalidFigureRecordException("Неизвестный тип фигуры: " + type);
            };
        } catch (NumberFormatException e) {
            throw new InvalidFigureRecordException("Некорректный числовой формат в строке: " + line, e);
        }
    }
}
