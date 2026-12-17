
package serenity.global.web.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class WaitForDownload implements Task {

    private static final int WAIT_TIMEOUT_SECONDS = 60;

    public static Performable downloadedFile() {
        return instrumented(WaitForDownload.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        Path folder = Path.of(
                System.getProperty("user.dir"),
                "downloads"
        );

        long startTime = System.currentTimeMillis();

        try {

            Files.createDirectories(folder);

            while (System.currentTimeMillis() - startTime
                    < WAIT_TIMEOUT_SECONDS * 1000L) {

                try (Stream<Path> files = Files.list(folder)) {

                    boolean fileExists = files.anyMatch(file ->
                            Files.isRegularFile(file)
                                    && !file.getFileName().toString()
                                    .endsWith(".crdownload")
                    );

                    boolean downloadPending;

                    try (Stream<Path> pendingFiles = Files.list(folder)) {

                        downloadPending = pendingFiles.anyMatch(file ->
                                file.getFileName().toString()
                                        .endsWith(".crdownload")
                        );
                    }

                    if (fileExists && !downloadPending) {

                        System.out.println(
                                "Download completed successfully: "
                                        + folder.toAbsolutePath()
                        );

                        return;
                    }
                }

                Thread.sleep(1000);
            }

            throw new RuntimeException(
                    "Timed out waiting for the downloaded file."
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Error checking the file download", e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "The download wait was interrupted", e
            );
        }
    }
}
