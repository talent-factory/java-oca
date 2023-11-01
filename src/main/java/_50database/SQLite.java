/*
 * Released under MIT License
 *
 * Copyright (©) 2023 Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package _50database;

import lombok.extern.log4j.Log4j2;

import java.sql.*;

@Log4j2
public class SQLite {

    /**
     * Statische Verbindung zu unserer Datenbank.
     */
    private static Connection connection;

    static {
        try {
            String url = "jdbc:sqlite:/Users/daniel/GitRepository/java-oca/sqlite.db";
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            log.fatal(e.getMessage());
            System.exit(1);
        }
    }

    public SQLite() {
        createTable();
        insert("Daniel Senften");
        selectAll();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        new SQLite();
    }

    public void selectAll() {
        String sql = "SELECT * FROM employee";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // loop through the result set
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" + rs.getString("name"));
            }
        } catch (SQLException e) {
            log.fatal(e.getMessage());
        }
    }

    @SuppressWarnings({"java:S6126", "StringBufferReplaceableByString"})
    public void createTable() {
        String sql = new StringBuilder()
                .append("CREATE TABLE IF NOT EXISTS employee ( \n")
                .append("  id integer PRIMARY KEY,\n")
                .append("  name text NOT NULL\n")
                .append(");").toString();

        try {
            Statement stmt = connection.createStatement();
            stmt.execute(sql);
        } catch (SQLException e) {
            log.fatal(e.getMessage());
        }
    }

    public void insert(String name) {
        String sql = "INSERT INTO employee(name) VALUES(?)";

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, name);
            statement.executeUpdate();
        } catch (SQLException e) {
            log.fatal(e.getMessage());
        }
    }
}
