package ast;

import catalog.Column;
import java.util.List;

public class CreateTableStatement implements Statement {

    private final String tableName;
    private final List<Column> columns;

    public CreateTableStatement(String tableName,
                                List<Column> columns) {
        this.tableName = tableName;
        this.columns = columns;
    }

    public String getTableName() {
        return tableName;
    }

    public List<Column> getColumns() {
        return columns;
    }
}