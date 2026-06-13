package catalog;

import java.util.HashMap;
import java.util.Map;

public class DatabaseCatalog {

    private final Map<String, TableSchema> tables = new HashMap<>();
    private final StorageManager storageManager;

    public DatabaseCatalog(StorageManager storageManager) {
        this.storageManager = storageManager;
    }

    public void createTable(TableSchema schema) {
        if (tables.containsKey(schema.getTableName())) {
            throw new RuntimeException("Table already exists: " + schema.getTableName());
        }

        tables.put(schema.getTableName(), schema);
        storageManager.saveTableSchema(schema);
    }
}