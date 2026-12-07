package se.iths.eitvydas.laboration3;

import se.iths.eitvydas.laboration3.model.Person;
import se.sprinto.hakan.dbconnection.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        savePerson("Eitvydas", "Paplauskas", 2.0, LocalDate.of(2002, 11, 9));
        List<Person> persons = getAllPersons();
        for (Person p : persons) {
            System.out.println(p);
        }
    }

    private static void savePerson(String firstName, String lastName,
                                   Double income, LocalDate dob) {
        String sql = "INSERT INTO person (first_name, last_name, dob, income) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setDate(3, java.sql.Date.valueOf(dob));
            stmt.setDouble(4, income);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person";

        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Integer id = rs.getInt("person_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                LocalDate dob = rs.getObject("dob", LocalDate.class);
                Double income = rs.getObject("income", Double.class);

                Person person = new Person(id, firstName, lastName, dob, income);
                persons.add(person);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return persons;
    }
}
