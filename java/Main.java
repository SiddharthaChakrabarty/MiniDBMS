import ast.Statement;
import catalog.DatabaseCatalog;
import catalog.StorageManager;
import executor.QueryExecutor;
import parser.SqlParser;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SqlParser parser = new SqlParser();

        StorageManager storageManager = new StorageManager();

        DatabaseCatalog catalog = new DatabaseCatalog(storageManager);

        QueryExecutor executor = new QueryExecutor(catalog);

        while (true) {
            System.out.print("db> ");
            String sql = scanner.nextLine();

            if (sql.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                Statement statement = parser.parse(sql);
                executor.execute(statement);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}