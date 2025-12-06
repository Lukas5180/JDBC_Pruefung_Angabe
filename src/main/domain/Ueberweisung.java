package main.domain;

import java.math.BigDecimal;
import java.sql.Date;

/**
 * Repräsentiert eine Überweisung mit Betrag, Absender, Empfänger und Datum.
 * Die Klasse erweitert {@link Entitaet} und verwendet die dort verwaltete ID.
 */
public class Ueberweisung extends Entitaet {
    private BigDecimal betrag;
    private String absender;
    private String empfaenger;
    private Date datum;

    /**
     * Erzeugt eine neue Überweisung.
     *
     * @param id        ID der Entität (kann null sein für neue Entitäten)
     * @param betrag    Betrag der Überweisung (muss >= 0)
     * @param absender  Name des Absenders (nicht null/leer)
     * @param empfaenger Name des Empfängers (nicht null/leer)
     * @param datum     Datum der Überweisung (java.sql.Date, nicht null)
     * @throws FalscherWertException bei invaliden Feldwerten
     */
    public Ueberweisung(Long id, BigDecimal betrag, String absender, String empfaenger, Date datum) {
        super(id);
        setBetrag(betrag);
        setAbsender(absender);
        setEmpfaenger(empfaenger);
        setDatum(datum);
    }
    
    /**
     * Liefert den Betrag.
     * @return Betrag als {@link BigDecimal}
     */
    public BigDecimal getBetrag() {
        return betrag;
    }

    /**
     * Setzt den Betrag.
     * @param betrag neuer Betrag (muss >= 0)
     * @throws FalscherWertException wenn betrag null oder negativ ist
     */
    public void setBetrag(BigDecimal betrag) {
        if (betrag == null) {
            throw new FalscherWertException("Betrag darf nicht null sein");
        }
        if (betrag.compareTo(BigDecimal.ZERO) < 0) {
            throw new FalscherWertException("Betrag darf nicht negativ sein");
        }
        this.betrag = betrag;
    }

    /**
     * Liefert den Absender.
     * @return Absender-Name
     */
    public String getAbsender() {
        return absender;
    }

    /**
     * Setzt den Absender.
     * @param absender neuer Absender-Name (nicht null/leer)
     * @throws FalscherWertException wenn absender null oder leer ist
     */
    public void setAbsender(String absender) {
        if (absender == null || absender.trim().isEmpty()) {
            throw new FalscherWertException("Absender darf nicht null oder leer sein");
        }
        this.absender = absender.trim();
    }

    /**
     * Liefert den Empfänger.
     * @return Empfänger-Name
     */
    public String getEmpfaenger() {
        return empfaenger;
    }

    /**
     * Setzt den Empfänger.
     * @param empfaenger neuer Empfänger-Name (nicht null/leer)
     * @throws FalscherWertException wenn empfaenger null oder leer ist
     */
    public void setEmpfaenger(String empfaenger) {
        if (empfaenger == null || empfaenger.trim().isEmpty()) {
            throw new FalscherWertException("Empfänger darf nicht null oder leer sein");
        }
        this.empfaenger = empfaenger.trim();
    }

    /**
     * Liefert das Datum der Überweisung.
     * @return Datum als {@link java.sql.Date}
     */
    public Date getDatum() {
        return datum;
    }

    /**
     * Setzt das Datum der Überweisung.
     * @param datum neues Datum (nicht null)
     * @throws FalscherWertException wenn datum null ist
     */
    public void setDatum(Date datum) {
        if (datum == null) {
            throw new FalscherWertException("Datum darf nicht null sein");
        }
        this.datum = datum;
    }

    @Override
    public String toString() {
        return "Ueberweisung{" +
                "id=" + getId() +
                ", betrag=" + betrag +
                ", absender='" + absender + '\'' +
                ", empfaenger='" + empfaenger + '\'' +
                ", datum=" + datum +
                '}';
    }
}
