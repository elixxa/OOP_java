package praktika6.pr62;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TaskFiles {

    static Scanner scanner = new Scanner(System.in);
    static String fileName = "data.txt";

    // Задание 1 — запись в файл
    public static void writeFile() {
        System.out.print("Введите текст: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(text);
            System.out.println("Информация записана в файл.");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Задание 2 — чтение файла
    public static void readFile() {

        try (FileReader reader = new FileReader(fileName)) {

            int symbol;

            while ((symbol = reader.read()) != -1) {
                System.out.print((char) symbol);
            }

            System.out.println();

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Задание 3 — замена информации
    public static void replaceFile() {
        System.out.print("Введите новый текст: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter(fileName, false)) {
            writer.write(text);
            System.out.println("Информация в файле заменена.");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Задание 4 — добавление текста в конец
    public static void appendFile() {
        System.out.print("Введите текст для добавления: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write("\n" + text);
            System.out.println("Текст добавлен в конец файла.");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1 - Записать текст в файл");
            System.out.println("2 - Прочитать файл");
            System.out.println("3 - Заменить текст в файле");
            System.out.println("4 - Добавить текст в конец");
            System.out.println("0 - Выход");

            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    writeFile();
                    break;

                case "2":
                    readFile();
                    break;

                case "3":
                    replaceFile();
                    break;

                case "4":
                    appendFile();
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Неверный пункт меню.");
            }
        }
    }
}