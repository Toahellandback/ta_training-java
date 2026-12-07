package com.epam.training.andrei_timofeev.framework.driver;

import org.openqa.selenium.support.ui.FluentWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.stream.Stream;

public final class DownloadWaiter {

    private DownloadWaiter() {
    }

    public static Path waitForFile(Path directory, String fileName, Duration timeout) {
        Path target = directory.resolve(fileName);
        return new FluentWait<>(directory)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(500))
                .withMessage("File " + fileName + " was not fully downloaded to " + directory)
                .until(dir -> isFullyDownloaded(dir, target) ? target : null);
    }

    private static boolean isFullyDownloaded(Path directory, Path target) {
        try (Stream<Path> files = Files.list(directory)) {
            boolean hasTemporary = files.anyMatch(p -> {
                String name = p.getFileName().toString();
                return name.endsWith(".crdownload") || name.endsWith(".part") || name.endsWith(".tmp");
            });
            return !hasTemporary && Files.exists(target) && Files.size(target) > 0;
        } catch (IOException e) {
            return false;
        }
    }
}