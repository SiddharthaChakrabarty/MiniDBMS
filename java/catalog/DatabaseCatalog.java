package catalog;

import java.util.HashMap;
import java.util.Map;

public class DatabaseCatalog {

    private final Map<String, TableSchema> tables = new HashMap<>();

    public void createTable(TableSchema schema) {

        if (tables.containsKey(schema.getTableName())) {
            throw new RuntimeException(
                    "Table already exists: " + schema.getTableName());
        }

        tables.put(schema.getTableName(), schema);
    }

    public TableSchema getTable(String tableName) {
        return tables.get(tableName);
    }

    public void showTables() {
        tables.values().forEach(System.out::println);
    }
}