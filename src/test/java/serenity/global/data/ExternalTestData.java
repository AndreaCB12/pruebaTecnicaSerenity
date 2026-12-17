package serenity.global.data;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;



import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ExternalTestData {

    public static TestUserData findUserData(String id) {

        InputStream file = ExternalTestData.class
                .getClassLoader()
                .getResourceAsStream("data/data.csv");

        if (file == null) {
            throw new RuntimeException(
                    "The data.csv file was not found"
            );
        }

        try (
                InputStreamReader reader = new InputStreamReader(
                        file,
                        StandardCharsets.UTF_8
                );

                CSVParser parser = CSVFormat.DEFAULT.builder()
                        .setHeader()
                        .setSkipHeaderRecord(true)
                        .setTrim(true)
                        .build()
                        .parse(reader)
        ) {

            for (CSVRecord record : parser) {

                if (record.get("id").equalsIgnoreCase(id)) {

                    return new TestUserData(
                            record.get("id"),
                            record.get("username"),
                            record.get("password"),
                            record.get("firstName"),
                            record.get("lastName"),
                            record.get("postalCode"),
                            record.get("product1"),
                            record.get("product2")
                    );
                }
            }

            throw new RuntimeException(
                    "No record found for ID: " + id
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Error reading data.csv", e
            );
        }
    }
}
