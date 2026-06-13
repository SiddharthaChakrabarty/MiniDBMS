package parser;

import ast.CreateTableStatement;
import catalog.*;

import java.util.ArrayList;
import java.util.List;

public class CreateTableParser {

    public CreateTableStatement parse(String sql) {

        int start = sql.indexOf("(");
        int end = sql.lastIndexOf(")");

        String header = sql.substring(0, start).trim();

        String tableName =
                header.replace("CREATE TABLE", "")
                        .trim();

        String columnsPart =
                sql.substring(start + 1, end);

        String[] defs = columnsPart.split(",");

        List<Column> columns = new ArrayList<>();

        for (String def : defs) {

            String[] parts =
                    def.trim().split("\\s+");

            columns.add(
                    new Column(
                            parts[0],
                            DataType.valueOf(parts[1])
                    )
            );
        }

        return new CreateTableStatement(
                tableName,
                columns
        );
    }
}