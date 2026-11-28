package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Cashier3 {
    private final String filename;
    private final String path;
    private BufferedWriter writer;

    public Cashier3(String filename, String path) {
        this.filename = filename;
        this.path = path;
    }

    @PostConstruct
    public void openFile() throws IOException {
        var checkoutPath = Path.of(path, filename + ".txt");
        if (Files.notExists(checkoutPath.getParent())) {
            Files.createDirectories(checkoutPath.getParent());
        }
        this.writer = Files.newBufferedWriter(checkoutPath, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }


    @PreDestroy
    public void closeFile() throws IOException {
        writer.close();
    }
}
