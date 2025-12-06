package main.repository;

import java.sql.*;

/**
 * Utility-Klasse zur Verwaltung der H2-Datenbankverbindung und Initialisierung
 * von Schema und Testdaten.
 *
 * <p>Die Klasse stellt eine Singleton-Connection bereit und legt beim ersten
 * Zugriff die Tabelle sowie Beispiel-Insert-Daten an.</p>
 */
public class H2DBVerbindung {

    private static final String CONNECTION_URL = "jdbc:h2:~/test";
    private static final String USER = "sa";
    private static final String PWD = "";

    private static Connection con = null;

    private H2DBVerbindung() {
    }

    /**
     * Liefert die Singleton-Datenbankverbindung. Beim ersten Aufruf wird der
     * JDBC-Treiber geladen und die Initialisierung (Schema + Dummy-Daten)
     * durchgeführt.
     *
     * @return die JDBC-Connection zur H2-Datenbank
     * @throws ClassNotFoundException wenn der H2-Treiber nicht im Klassenpfad ist
     * @throws SQLException wenn beim Aufbau der Connection oder der Initialisierung ein Fehler auftritt
     */
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        if (con == null) {
            Class.forName("org.h2.Driver");
            con = DriverManager.getConnection(CONNECTION_URL, USER, PWD);
            initSQL();
        }
        return con;
    }

    /**
     * Initialisiert die Datenbank: Erzeugt die Tabelle `ueberweisung` und
     * fügt mehrere Dummy-Datensätze ein. Die Methode verwendet einfache SQL-
     * Statements und wirft SQLExceptions an den Aufrufer weiter.
     *
     * @throws SQLException bei SQL-Fehlern
     */
    private static void initSQL() throws SQLException {
        Statement stmt = con.createStatement();

        stmt.execute("DROP TABLE IF EXISTS ueberweisung;");

        stmt.execute("CREATE TABLE IF NOT EXISTS ueberweisung (\n" +
                "  id BIGINT AUTO_INCREMENT PRIMARY KEY,\n" +
                "  betrag DECIMAL(15,2) NOT NULL,\n" +
                "  absender VARCHAR(255) NOT NULL,\n" +
                "  empfaenger VARCHAR(255) NOT NULL,\n" +
                "  datum DATE NOT NULL\n" +
                ")");

        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (75.50, 'Eva', 'Max', '2023-07-02')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (1234.99, 'John', 'Maria', '2024-02-11')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (9.95, 'Lukas', 'Sophie', '2024-05-30')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (2500.00, 'Daniel', 'Clara', '2025-01-10')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (0.01, 'Tom', 'Hanna', '2022-12-31')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (99999.99, 'Business GmbH', 'Alice', '2025-06-15')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (42.42, 'Bob', 'Eva', '2023-03-21')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (300.00, 'Clara', 'John', '2024-08-09')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (1500.75, 'Maria', 'Lukas', '2025-11-05')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (600.00, 'Bob', 'Daniel', '2026-04-01')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (47.30, 'Anna', 'Tom', '2023-10-19')");
        stmt.execute("INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (820.00, 'Hanna', 'Business GmbH', '2024-09-27')");


    }
}
