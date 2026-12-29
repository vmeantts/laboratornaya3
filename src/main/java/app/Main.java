package app;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry3d.Cylinder;
import storage.BinaryFigureStorage;
import storage.FigureStorage;
import storage.TextFigureStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Figure> figures = List.of(
                new Circle(3.0),
                new Rectangle(4.0, 5.0),
                new Circle(2.5)
        );

        Cylinder cylinder = new Cylinder(figures.getFirst(), 10.0);
        System.out.println("Создан цилиндр: " + cylinder + ", объём = " + cylinder.volume());

        Path textPath = Path.of("data", "figures.txt");
        Path binPath = Path.of("data", "figures.bin");

        FigureStorage textStorage = new TextFigureStorage();
        FigureStorage binStorage = new BinaryFigureStorage();

        try {
            textStorage.save(textPath, figures);
            List<Figure> loadedFromText = textStorage.load(textPath);
            System.out.println("\nПрочитано из текстового файла:");
            loadedFromText.forEach(f -> System.out.println("  " + f + " | S = " + f.area() + ", P = " + f.perimeter()));

            binStorage.save(binPath, figures);
            List<Figure> loadedFromBin = binStorage.load(binPath);
            System.out.println("\nПрочитано из бинарного файла:");
            loadedFromBin.forEach(f -> System.out.println("  " + f + " | S = " + f.area() + ", P = " + f.perimeter()));
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
