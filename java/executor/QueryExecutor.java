package executor;

import ast.CreateTableStatement;
import ast.Statement;
import catalog.*;

public class QueryExecutor {

    private final DatabaseCatalog catalog;

    public QueryExecutor(DatabaseCatalog catalog) {
        this.catalog = catalog;
    }

    public void execute(Statement stmt) {

        if (stmt instanceof CreateTableStatement createStmt) {

            TableSchema schema =
                    new TableSchema(
                            createStmt.getTableName(),
                            createStmt.getColumns()
                    );

            catalog.createTable(schema);

            System.out.println(
                    "Table created successfully"
            );
        }
    }
}