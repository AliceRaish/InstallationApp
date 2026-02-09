package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class App 
{
    public static void main( String[] args )
    {


        StringBuilder log = new StringBuilder();
        log.append("Начинаем создание структуры папки Games\n");


        // определяем объект для каталога
        File dir = new File("/Users/alice/Documents/Java/Games/src");
        File dir1 = new File("/Users/alice/Documents/Java/Games/res");
        File dir2 = new File("/Users/alice/Documents/Java/Games/savegames");
        File dir3 = new File("/Users/alice/Documents/Java/Games/temp");
        // пробуем создать каталог
        if (dir.mkdir()) {
            System.out.println("Каталог src создан");
            log.append("✓ Создана папка: src\n");
        }
        if (dir1.mkdir()) {
            System.out.println("Каталог res создан");
            log.append("✓ Создана папка: res\n");
        }
        if (dir2.mkdir()) {
            System.out.println("Каталог savegames создан");
            log.append("✓ Создана папка: savegames\n");
        }
        if (dir3.mkdir()) {
            System.out.println("Каталог temp создан");
            log.append("✓ Создана папка: temp\n");
        }

        File dir4 = new File("/Users/alice/Documents/Java/Games/src/main");
        File dir5 = new File("/Users/alice/Documents/Java/Games/src/test");

        if (dir4.mkdir()) {
            System.out.println("Каталог main создан");
            log.append("✓ Создана папка: src/main\n");
        }
        if (dir5.mkdir()) {
            System.out.println("Каталог test создан");
            log.append("✓ Создана папка: src/test\n");
        }

        File myFile = new File("/Users/alice/Documents/Java/Games/src/main/Main.java");

        try {
            if (myFile.createNewFile())
                System.out.println("Файл Main.java был создан");
            log.append("✓ Создан файл: src/main/Main.java\n");
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            log.append("Ошибка создания файла Main.java: " + ex.getMessage() + "\n");
        }

        File myFile1 = new File("/Users/alice/Documents/Java/Games/src/main/Utils.java");

        try {
            if (myFile1.createNewFile())
                System.out.println("Файл Utils.java был создан");
            log.append("✓ Создан файл: src/main/Utils.java\n");
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            log.append("Ошибка создания файла Utils.java: " + ex.getMessage() + "\n");
        }
        File dir6 = new File("/Users/alice/Documents/Java/Games/res/drawables");
        File dir7 = new File("/Users/alice/Documents/Java/Games/res/vectors");
        File dir8 = new File("/Users/alice/Documents/Java/Games/res/icons");

        if (dir6.mkdir()) {
            System.out.println("Каталог drawables создан");
            log.append("✓ Создана папка: res/drawables\n");
        }
        if (dir7.mkdir()) {
            System.out.println("Каталог vectors создан");
            log.append("✓ Создана папка: res/vectors\n");
        }
        if (dir8.mkdir()) {
            System.out.println("Каталог icons создан");
            log.append("✓ Создана папка: res/icons\n");
        }

        File myFile2 = new File("/Users/alice/Documents/Java/Games/temp/temp.txt");

        try {
            if (myFile2.createNewFile())
                System.out.println("Файл temp.txt был создан");
            log.append("✓ Создан файл: temp/temp.txt\n");
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            log.append("Ошибка создания файла temp.txt: " + ex.getMessage() + "\n");
        }

        log.append("Все файлы и папки созданы успешно!\n");

        try {
            FileWriter writer = new FileWriter(myFile2);

            writer.write(log.toString());

            writer.close();

            System.out.println("\nЛог записан в файл temp.txt");
        } catch (IOException ex) {
            System.out.println("Ошибка записи лога: " + ex.getMessage());
        }

        System.out.println("\nГотово!");
    }
}
