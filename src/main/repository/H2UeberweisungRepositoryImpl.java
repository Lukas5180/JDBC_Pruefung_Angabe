package main.repository;

import main.domain.FalscherWertException;
import main.domain.Ueberweisung;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * H2-basierte Implementierung des {@link UeberweisungRepository}.
 */
public class H2UeberweisungRepositoryImpl implements UeberweisungRepository {

    private final Connection con;

    /**
     * Erzeugt eine neue Repository-Instanz und holt sich eine Connection aus der
     * H2-Utility-Klasse.
     *
     * @throws SQLException wenn die Datenbank-Connection fehlschlägt
     * @throws ClassNotFoundException wenn der JDBC-Treiber nicht gefunden wird
     */
    public H2UeberweisungRepositoryImpl() throws SQLException, ClassNotFoundException {
        this.con = H2DBVerbindung.getConnection();
    }

    /**
     * Aktualisiert eine bestehende Überweisung in der Datenbank.
     *
     * @param entity die zu aktualisierende Überweisung
     * @return Optional mit der aktualisierten Überweisung (sofern erfolgreich)
     */
    @Override
    public Optional<Ueberweisung> update(Ueberweisung entity) {
        String sql = "UPDATE ueberweisung SET betrag = ?, absender = ?, empfaenger = ?, datum = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            preparedStatement.setBigDecimal(1, entity.getBetrag());
            preparedStatement.setString(2, entity.getAbsender());
            preparedStatement.setString(3, entity.getEmpfaenger());
            preparedStatement.setDate(4, entity.getDatum());
            preparedStatement.setLong(5, entity.getId());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                return this.getById(entity.getId());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    /**
     * Löscht die Überweisung mit der gegebenen ID aus der Datenbank.
     *
     * @param id ID der zu löschenden Überweisung
     * @return true, wenn die Überweisung gelöscht wurde, sonst false
     */
    @Override
    public boolean delete(Long id) {
        String sql = "DELETE FROM `ueberweisung` WHERE `id`=?";
        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setLong(1, id);
            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows>0) {
                return true;
            }
        } catch(SQLException sqlException) {
            throw new FalscherWertException(sqlException.getMessage());
        }
        return false;
    }

    public Optional<Ueberweisung> getByAbsender (String absender) {

        String sql = "SELECT * FROM `ueberweisung` WHERE `absender` = ?";

        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            preparedStatement.setString(1, absender);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next())
            {
                return Optional.of(new Ueberweisung(
                        resultSet.getLong("id"),
                        resultSet.getBigDecimal("betrag"),
                        resultSet.getString("absender"),
                        resultSet.getString("empfaenger"),
                        resultSet.getDate(("datum"))));
            }
        } catch (Exception exception) {
            throw new FalscherWertException(exception);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Ueberweisung> insert(Ueberweisung entity) {
        try {
            String sql = "INSERT INTO `ueberweisung` (`betrag`, `absender`, `empfaenger`, `datum`) VALUES (?,?,?,?)";
            PreparedStatement preparedStatement = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setBigDecimal(1, entity.getBetrag());
            preparedStatement.setString(2, entity.getAbsender());
            preparedStatement.setString(3, entity.getEmpfaenger());
            preparedStatement.setDate(4, entity.getDatum());

            int affectedRows = preparedStatement.executeUpdate();

            if(affectedRows == 0) {
                return Optional.empty();
            }

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if(generatedKeys.next()) {
                return this.getById(generatedKeys.getLong(1));
            } else {
                return Optional.empty();
            }
        } catch (SQLException sqlException) {
            throw new FalscherWertException(sqlException);
        }
    }

    @Override
    public List<Ueberweisung> getAll() {
        String sql = "SELECT * FROM `ueberweisung`";
        try {
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            ArrayList<Ueberweisung> ueberweisungArrayList = new ArrayList<>();

            while(resultSet.next()) {
                ueberweisungArrayList.add(new Ueberweisung(

                        resultSet.getLong("id"),
                        resultSet.getBigDecimal("betrag"),
                        resultSet.getString("absender"),
                        resultSet.getString("empfaenger"),
                        resultSet.getDate("Datum")
                        )
                );
            }
            return ueberweisungArrayList;
        } catch (SQLException e) {
            throw new FalscherWertException("Database error occurred!");
        }
    }

    /**
     * Liefert die Überweisung mit der gegebenen ID.
     *
     * @param id ID der Überweisung
     * @return Optional mit der Überweisung oder Optional.empty()
     */
    @Override
    public Optional<Ueberweisung> getById(Long id) {

        // TODO: verwende PreparedStatement zur Vermeidung von SQL-Injection und Verbesserung der Performance

        String sql = "SELECT * FROM ueberweisung WHERE id = ?" ;

        try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(new Ueberweisung(
                            resultSet.getLong("id"),
                            resultSet.getBigDecimal("betrag"),
                            resultSet.getString("absender"),
                            resultSet.getString("empfaenger"),
                            resultSet.getDate(("datum"))));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Ueberweisung> getAllByAbsender(String absender) {
        return List.of();
    }

    // TODO: Implementierung der Methode

}
