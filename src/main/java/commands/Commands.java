package commands;

import connection.ConnectManagerUtill;

import java.sql.*;

public class Commands {

    public  void select() {
        String sql = """
                select id,surname,name from players
                """;
        try (Connection connection = ConnectManagerUtill.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.getInt(1)+" |  "
                                   + resultSet.getString(2)+" |  "
                                   +resultSet.getString(3));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        ;

    }

    public int addMember(String surname, String name,String email) {
        String sql= """
                insert into players(name, surname,email) values (?,?,?);
                """;

        try(Connection connection = ConnectManagerUtill.getConnection();
            PreparedStatement preparedStatement =connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, surname);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, email);
            preparedStatement.executeUpdate();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();

            if (resultSet.next()) {
                return resultSet.getInt(1);

            }
            else {throw new SQLException();
            }



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public void findMemmber(int id) {
        String sql= """
                select name,surname from players where id=?;
                """;
        try(Connection connection = ConnectManagerUtill.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                System.out.println(resultSet.getString(1)+" |  "+resultSet.getString(2));
            }
            else
                System.out.println("Гравця за цим номером не існує.");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}

