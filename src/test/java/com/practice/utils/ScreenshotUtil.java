package com.practice.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


// Saves screenshots to the "screenshots" folder in the project root
public final class ScreenshotUtil {

    private static final Path SCREENSHOTS_DIR = Paths.get("screenshots");

    private ScreenshotUtil() {
    }

    public static void take(WebDriver driver, String name) {
        save(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES), name);
    }

    private static void save(byte[] png, String name) {
        try {
            Files.createDirectories(SCREENSHOTS_DIR);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path target = SCREENSHOTS_DIR.resolve(name + "_" + timestamp + ".png");
            Files.write(target, png);
            System.out.println("Screenshot saved: " + target.toAbsolutePath());
        } catch (IOException e) {
            throw new RuntimeException("Could not save screenshot: " + name, e);
        }
    }
}
