package catalog;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StorageManager {

    private final Path catalogDir = Paths.get("data", "catalog");

    public StorageManager() {
        try {
            Files.createDirectories(catalogDir);
        } catch (IOException e) {
            throw new RuntimeException("Could not create catalog directory", e);
        }
    }

    public void saveTableSchema(TableSchema schema) {
        Path file = catalogDir.resolve(schema.getTableName() + ".schema");

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write(schema.getTableName());
            writer.newLine();

            for (Column column : schema.getColumns()) {
                writer.write(column.getName() + "," + column.getType().name());
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to persist table schema", e);
        }
    }
}