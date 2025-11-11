package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ShifrTest {
    private Shifr shifr;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        shifr = new Shifr();
    }
    @Test
    void testMoving_SimpleText() throws IOException {
        Path inputFile = tempDir.resolve("test_input.txt");
        Files.writeString(inputFile, "абв");

        shifr.moving(inputFile.toString(), 1);

        Path outputFile = Path.of("Шифр.txt");
        assertTrue(Files.exists(outputFile));

        String encryptedContent = Files.readString(outputFile);
        assertEquals("бвг", encryptedContent);

        Files.deleteIfExists(outputFile);
    }

    @Test
    void testReMoving_SimpleText() throws IOException {
        Path inputFile = tempDir.resolve("test_input.txt");
        Files.writeString(inputFile, "бвг");

        shifr.re_moving(inputFile.toString(), 1);

        Path outputFile = Path.of("Дешифр.txt");
        assertTrue(Files.exists(outputFile));

        String decryptedContent = Files.readString(outputFile);
        assertEquals("абв", decryptedContent);

        Files.deleteIfExists(outputFile);
    }

    @Test
    void testMoving_WithUpperCase() throws IOException {
        Path inputFile = tempDir.resolve("test_input.txt");
        Files.writeString(inputFile, "Привет");

        shifr.moving(inputFile.toString(), 3);

        Path outputFile = Path.of("Шифр.txt");
        assertTrue(Files.exists(outputFile));

        String encryptedContent = Files.readString(outputFile);
        assertEquals("Тулзих", encryptedContent);

        Files.deleteIfExists(outputFile);
    }

    @Test
    void testMoving_WithNonRussianLetters() throws IOException {
        Path inputFile = tempDir.resolve("test_input.txt");
        Files.writeString(inputFile, "Hello 123!");

        shifr.moving(inputFile.toString(), 5);

        Path outputFile = Path.of("Шифр.txt");
        assertTrue(Files.exists(outputFile));

        String encryptedContent = Files.readString(outputFile);
        assertEquals("Hello 123!", encryptedContent);

        Files.deleteIfExists(outputFile);
    }

    @Test
    void testFileNotFound() {
        assertThrows(IOException.class, () -> {
            shifr.moving("nonexistent_file.txt", 1);
        });
    }
}