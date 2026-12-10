package com.pluralsight;

import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserInterface {

    public void start()  {

        FilmDAO filmDAO = new FilmDAO();

        try {
            List<Film> myFilms = filmDAO.getFilms();
            myFilms.forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("there was an error: " + e.getMessage());
        }


    }
}
