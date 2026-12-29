// Лабораторная работа №3

package app;

import geometry2d.Figure;
import geometry3d.Cylinder;
import storage.FigureStorage;
import storage.TextFigureStorage;
import storage.BinaryFigureStorage;

import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Path inputPath = args.length >= 1
                ? Path.of(args[0])
                : Path.of("data/figures.txt");

        Path outputPath = args.length >= 2
                ? Path.of(args[1])
                : Path.of("data/figures.bin");

        FigureStorage textStorage = new TextFigureStorage();
        FigureStorage binaryStorage = new BinaryFigureStorage();

        try {

            // 1. Чтение фигур из текстового файла
            System.out.println("=== ЧТЕНИЕ ФИГУР ===");

            List<Figure> figures = textStorage.read(inputPath);

            if (figures.isEmpty()) {
                System.out.println("Список фигур пуст.");
            }

            // 2. Вывод информации о фигурах
            System.out.println("\n=== СПИСОК ФИГУР ===");

            for (Figure figure : figures) {

                System.out.println("Тип и параметры: " + figure);
                System.out.println("Площадь: " + figure.area());
                System.out.println("Периметр: " + figure.perimeter());

                System.out.println("-------------------------");
            }

            // 3. Создание цилиндра со случайным основанием
            if (!figures.isEmpty()) {

                Random random = new Random();

                Figure randomBase = figures.get(
                        random.nextInt(figures.size())
                );

                double height = 10.0;

                Cylinder cylinder = new Cylinder(
                        randomBase, height
                );

                System.out.println("\n=== ЦИЛИНДР ===");
                System.out.println("Основание: " + cylinder.getBase());
                System.out.println("Высота: " + cylinder.getHeight());
                System.out.println("Объём: " + cylinder.volume());

            } else {
                System.out.println(
                        "Создание цилиндра пропущено: нет фигур."
                );
            }

            // 4. Сохранение списка в бинарный файл
            System.out.println("\n=== БИНАРНОЕ СОХРАНЕНИЕ ===");

            binaryStorage.write(outputPath, figures);

            System.out.println(
                    "Список успешно сохранён в файл: " + outputPath
            );

            // 5. Проверка чтения бинарного файла
            System.out.println("\n=== ПРОВЕРКА СЕРИАЛИЗАЦИИ ===");

            List<Figure> restoredFigures =
                    binaryStorage.read(outputPath);

            System.out.println(
                    "Восстановлено фигур: " + restoredFigures.size()
            );

            for (Figure figure : restoredFigures) {
                System.out.println(figure);
            }

        } catch (Exception e) {

            System.out.println(
                    "Ошибка выполнения программы: " + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            System.out.println("\nРабота программы завершена.");
        }
    }
}
