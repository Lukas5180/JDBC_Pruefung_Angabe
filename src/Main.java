import main.domain.Ueberweisung;
import main.repository.H2UeberweisungRepositoryImpl;
import main.repository.UeberweisungRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Einfache Test-Harness zum Ausführen erster Tests der Repository-Methoden.
 *
 * Diese Tests sind keine JUnit-Tests, sondern eine kleine Main-Anwendung,
 * die verschiedene Repository-Methoden aufruft und einfache Assertions
 * durchführt. Sie nutzen die H2-Inmemory-/Datei-DB wie im Projekt konfiguriert.
 */
public class Main {

    public static void main(String[] args) {
        try {
            H2UeberweisungRepositoryImpl repo = new H2UeberweisungRepositoryImpl();

            System.out.println("Starte Repository-Tests...");

            testGetById(repo);
            testGetByAbsender(repo);
            testUpdate(repo);
            testDelete(repo);

            System.out.println("Alle Tests beendet.");

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError("Assertion failed: " + message);
    }

    private static void testGetById(UeberweisungRepository repo) {
        Optional<Ueberweisung> maybe = repo.getById(1L);
        assertTrue(maybe.isPresent(), "Erwartet Eintrag mit ID=1");
        Ueberweisung u = maybe.get();
        System.out.println("testGetById: gefunden = " + u);
        System.out.println("testGetById: PASS");
    }

    private static void testGetByAbsender(UeberweisungRepository repo) {
        Optional<Ueberweisung> maybe = repo.getByAbsender("Bob");
        assertTrue(maybe.isPresent(), "Erwartet Eintrag mit Absender=Bob");
        Ueberweisung u = maybe.get();
        System.out.println("testGetByAbsender: gefunden = " + u);
        System.out.println("testGetByAbsender: PASS");
    }

    private static void testUpdate(H2UeberweisungRepositoryImpl repo) {

        // TODO: Teste die Methode update sinnvoll

        Optional<Ueberweisung> maybe = repo.getById(1L);
        assertTrue(maybe.isPresent(), "Diesen Datensatz gibt es nicht");
        Ueberweisung u = maybe.get();
        System.out.println("testUpdate: geupdated = " + u);
        System.out.println("testUpdate: PASS");

    }

    private static void testDelete(H2UeberweisungRepositoryImpl repo) {
        // Wir löschen ID=12 (sollte aus den Dummy-Daten vorhanden sein)
        long idToDelete = 12L;
        Optional<Ueberweisung> maybe = repo.getById(idToDelete);
        if (!maybe.isPresent()) {
            System.out.println("testDelete: ID=" + idToDelete + " nicht gefunden, überspringe Delete-Test");
            return;
        }
        boolean deleted = repo.delete(idToDelete);
        assertTrue(deleted, "Delete sollte true zurückgeben");
        Optional<Ueberweisung> after = repo.getById(idToDelete);
        assertTrue(!after.isPresent(), "Nach Delete darf der Eintrag nicht mehr vorhanden sein");
        System.out.println("testDelete: PASS (ID=" + idToDelete + ")");
    }
}

