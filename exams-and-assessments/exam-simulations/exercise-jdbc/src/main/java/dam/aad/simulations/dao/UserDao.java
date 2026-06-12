package dam.aad.simulations.dao;

import dam.aad.simulations.config.DatabaseConnection;
import dam.aad.simulations.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDao {

    public void create(User user) throws SQLException {
        String sql = "INSERT INTO `user` (name, password) VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getName());
            statement.setString(2, user.getPassword());

            statement.executeUpdate();
        }
    }

    public void listAll() throws SQLException {
        String sql = "SELECT id, name, password FROM `user`";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                printUser(resultSet);
            }
        }
    }

    public void findById(long id) throws SQLException {
        String sql = "SELECT id, name, password FROM `user` WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    printUser(resultSet);
                } else {
                    System.out.println("Usuario no encontrado");
                }
            }
        }
    }

    public boolean update(User user) throws SQLException {
        String sql = "UPDATE `user` SET name = ?, password = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getName());
            statement.setString(2, user.getPassword());
            statement.setLong(3, user.getId());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(long id) throws SQLException {
        String sql = "DELETE FROM `user` WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    private void printUser(ResultSet resultSet) throws SQLException {
        System.out.println("Id: " + resultSet.getLong("id"));
        System.out.println("Nombre: " + resultSet.getString("name"));
        System.out.println("Password: " + resultSet.getString("password"));
        System.out.println("------------------------------");
    }
}
