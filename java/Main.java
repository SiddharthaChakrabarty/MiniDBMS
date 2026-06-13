import ast.Statement;
import catalog.DatabaseCatalog;
import executor.QueryExecutor;
import parser.SqlParser;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SqlParser parser = new SqlParser();

        DatabaseCatalog catalog =
                new DatabaseCatalog();

        QueryExecutor executor =
                new QueryExecutor(catalog);

        while (true) {

            System.out.print("db> ");

            String sql = scanner.nextLine();

            if (sql.equalsIgnoreCase("exit")) {
                break;
            }

            try {

                Statement statement =
                        parser.parse(sql);

                executor.execute(statement);

            } catch (Exception e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }
}