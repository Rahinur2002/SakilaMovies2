package com.pluralsight;

import com.pluralsight.db.DataManager;
import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Check for command line arguments for username and password
        if (args.length != 2) {
            System.out.println("Application needs two arguments to run: " +
                    "java com.pluralsight.Main <username> <password>");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        // Create a BasicDataSource
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first name of an actor: ");
            String firstName = scanner.nextLine();

        DataManager dataManager = new DataManager(dataSource);
        List<Actor> actors = dataManager.actorsByFirstName(firstName);
        actors.forEach(System.out::println);

        System.out.println("Enter actor id: ");
        int actorId = scanner.nextInt();
        scanner.nextLine();

        List<Film> films = dataManager.filmByActorID(actorId);
        films.forEach(System.out::println);

}
}