package serenity.global.web.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClearDownloads implements Task {

    public static Performable downloadsFolder() {
        return instrumented(ClearDownloads.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        Path folder = Path.of(
                System.getProperty("user.dir"),
                "downloads"
        );

        try {
            Files.createDirectories(folder);

            try (Stream<Path> files = Files.list(folder)) {

                files.forEach(file -> {

                    try (Stream<Path> paths = Files.walk(file)) {

                        paths.sorted(Comparator.reverseOrder())
                                .forEach(path -> {
                                    try {
                                        Files.deleteIfExists(path);
                                    } catch (IOException e) {
                                        throw new UncheckedIOException(e);
                                    }
                                });
                    } catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }
                });
            }

            System.out.println(
                    "Downloads folder cleared: "
                            + folder.toAbsolutePath()
            );

        } catch (IOException | UncheckedIOException e) {
            throw new RuntimeException(
                    "Error clearing the downloads folder", e
            );
        }
    }
}
