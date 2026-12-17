package serenity.global.web.task;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;

import java.util.stream.Stream;

public class ReadPdfContent implements Question<String>{
    public static ReadPdfContent value() {
        return new ReadPdfContent();
    }

    @Override
    public String answeredBy(Actor actor) {

        Path folder = Path.of(
                System.getProperty("user.dir"),
                "downloads"
        );

        try (Stream<Path> files = Files.list(folder)) {

            Path pdf = files
                    .filter(file ->
                            file.toString().toLowerCase().endsWith(".pdf"))
                    .max(Comparator.comparingLong(
                            file -> file.toFile().lastModified()
                    ))
                    .orElseThrow(() ->
                            new RuntimeException("No PDF file was found")
                    );

            File pdfFile = pdf.toFile();

            try (PDDocument document =
                         PDDocument.load(pdfFile)) {

                PDFTextStripper stripper = new PDFTextStripper();

                String content = stripper.getText(document);

                System.out.println("PDF read: " + pdf.getFileName());

                return content;
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Error reading PDF content", e
            );
        }
    }
}
