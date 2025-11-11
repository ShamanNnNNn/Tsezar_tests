package org.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.Arrays;

import static java.awt.SystemColor.text;

public class Shifr {
    int move;
    String word;
    ArrayList<String> abc = new ArrayList<>(Arrays.asList(
            "а", "б", "в", "г", "д", "е", "ё", "ж", "з", "и", "й",
            "к", "л", "м", "н", "о", "п", "р", "с", "т", "у", "ф",
            "х", "ц", "ч", "ш", "щ", "ъ", "ы", "ь", "э", "ю", "я"
    ));

    void moving(String word, int move) throws IOException {
        this.word = word;
        this.move = move;

        String content = new String(Files.readAllBytes(Paths.get(word)));

        String outputFilename = "Шифр.txt";

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char letter = content.charAt(i);
            String charStr = String.valueOf(letter).toLowerCase();

            int index = abc.indexOf(charStr);

            if (index != -1) {
                int new_index = (index + move) % abc.size();
                if (new_index < 0) {
                    new_index -= abc.size();
                }

                String newLetter = abc.get(new_index);

                if (Character.isUpperCase(letter)) {
                    newLetter = newLetter.toUpperCase();
                }

                result.append(newLetter);

            } else {
                result.append(letter);
            }
        }

        Files.writeString(Paths.get(outputFilename), result.toString());
        System.out.println("Результат:" + outputFilename);
    }



    void re_moving(String word, int move) throws IOException {
        this.word = word;
        this.move = move;

        String content = new String(Files.readAllBytes(Paths.get(word)));

        String outputFilename = "Дешифр.txt";

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char letter = content.charAt(i);
            String charStr = String.valueOf(letter).toLowerCase();

            int index = abc.indexOf(charStr);

            if (index != -1) {
                int new_index = (index - move) % abc.size();
                if (new_index < 0) {
                    new_index += abc.size();
                }

                String newLetter = abc.get(new_index);

                if (Character.isUpperCase(letter)) {
                    newLetter = newLetter.toUpperCase();
                }

                result.append(newLetter);

            } else {
                result.append(letter);
            }
        }

        Files.writeString(Paths.get(outputFilename), result.toString());
        System.out.println("Результат:" + outputFilename);
    }
}