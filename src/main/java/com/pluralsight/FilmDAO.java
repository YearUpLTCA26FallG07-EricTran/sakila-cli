
package com.pluralsight;

import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmDAO {

    public List<Film> getFilms() throws SQLException {

        String sqlAllFilms = """
                SELECT
                    film_id,
                    title,
                    description,
                    length,
                    rating
                FROM sakila.film;
                """;

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        List<Film> films = new ArrayList<>();

        try (
                Connection connection = basicDataSource.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlAllFilms);
                ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                int filmID = resultSet.getInt(1);
                String title = resultSet.getString(2);
                String description = resultSet.getString(3);
                int length = resultSet.getInt(4);
                String rating = resultSet.getString(5);

                Film film = new Film(
                        filmID,
                        title,
                        description,
                        length,
                        rating
                );

                films.add(film);

            }
        }

        basicDataSource.close();

        return films;
    }
}
