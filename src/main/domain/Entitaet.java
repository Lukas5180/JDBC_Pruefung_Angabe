package main.domain;

/**
 * Abstrakte Basisklasse für Domänenobjekte mit einer numerischen ID.
 *
 * <p>Die Klasse verwaltet eine einfache Long-ID und validiert diese in
 * {@link #setId(Long)}. Falls ein ungültiger Wert gesetzt wird, wird eine
 * {@link FalscherWertException} geworfen.</p>
 */
public abstract class Entitaet {
    private Long id;

    /**
     * Erzeugt eine Entität mit der gegebenen ID.
     *
     * @param id ID der Entität (kann null sein für neue Entitäten)
     * @throws FalscherWertException wenn die ID negativ ist
     */
    public Entitaet(Long id) throws FalscherWertException {
        setId(id);
    }

    /**
     * Liefert die ID der Entität.
     * @return ID (kann null sein)
     */
    public Long getId() {
        return id;
    }

    /**
     * Setzt die ID. Null ist erlaubt (für noch nicht persistierte Entitäten),
     * ansonsten muss die ID größer gleich 0 sein.
     *
     * @param id neue ID
     * @throws FalscherWertException wenn id < 0
     */
    public void setId(Long id) throws FalscherWertException {
        if (id == null || id >= 0) { //null ist allowed für new entities ...
            this.id = id;
        } else {
            throw new FalscherWertException("Kurs-ID muss größer gleich 0 sein!");
        }
    }

    @Override
    public String toString() {
        return "BaseEntity{" +
                "id=" + id +
                '}';
    }
}
