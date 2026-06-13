package parser;

import ast.Statement;

public class SqlParser {

    private final CreateTableParser createTableParser =
            new CreateTableParser();

    public Statement parse(String sql) {

        sql = sql.trim().toUpperCase();

        if (sql.startsWith("CREATE TABLE")) {
            return createTableParser.parse(sql);
        }

        throw new RuntimeException(
                "Unsupported SQL statement");
    }
}