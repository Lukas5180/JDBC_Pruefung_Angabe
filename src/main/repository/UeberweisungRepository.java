package main.repository;

import main.domain.Ueberweisung;

import java.util.List;

/**
 * Spezifische Repository-Schnittstelle für die Entität {@link main.domain.Ueberweisung}.
 */
public interface UeberweisungRepository extends Repository <xy> {
    /**
     * Liefert alle Überweisungen mit dem angegebenen Absender.
     *
     * @param absender Name des Absenders
     * @return Liste der passenden Überweisungen (leer, falls keine vorhanden)
     */
    public List<Ueberweisung> getAllByAbsender(String absender);
}
