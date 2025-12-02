package com.pluralsight.db;

import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private DataSource dataSource;

    public DataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Actor> actorsByFirstName(String firstName) {
        List<Actor> actors = new ArrayList<>();
        String query = "SELECT actor_id, first_name, last_name FROM actor WHERE first_name = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, firstName);
            try (ResultSet result = preparedStatement.executeQuery()) {
                if (result.next()) {
                    do {
                        int actorId = result.getInt("actor_id");
                        String resultFirstName = result.getString("first_name");
                        String resultLastName = result.getString("last_name");
                        actors.add(new Actor(actorId,resultFirstName, resultLastName));
                    } while (result.next());
                }
            }
            } catch (Exception ex) {
                System.err.println("An error has occurred!");
                ex.printStackTrace();
            }
        return actors;
        }

        public List<Film> filmByActorID(int actorID) {
        List<Film> films = new ArrayList<>();
        String query = "SELECT f.title\n" +
                "FROM film f\n" +
                "inner join film_actor fa on fa.film_id = f.film_id\n" +
                "inner join actor a on a.actor_id = fa.actor_id " +
                "WHERE a.actor_id = ?";
        try (Connection connection = dataSource.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, actorID);
            try (ResultSet result = preparedStatement.executeQuery()) {
                if(result.next()) {
                    do {
                        //int filmId = result.getInt("film_id");
                        String filmTitle = result.getString("title");
                        //String description = result.getString("description");
                        //int releaseYear = result.getInt("release_year");
                        //int length = result.getInt("length");

                        films.add(new Film(filmTitle));
                    } while (result.next());
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return films;
        }

}
