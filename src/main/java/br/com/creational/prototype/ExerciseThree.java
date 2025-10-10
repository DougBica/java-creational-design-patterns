package br.com.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class ExerciseThree {

    public static void main (String[] args) {

        String sql = "select * from movies where title = ?";

        List<String> parameters = new ArrayList<>();

        parameters.add("Star Wars");

        Record record = new Record("test");

        Statement firstStatement = new Statement(sql, parameters, record);

        System.out.println(firstStatement);
        System.out.println(firstStatement.getSql());
        System.out.println(firstStatement.getParameters());
        System.out.println(firstStatement.getRecord());
        System.out.println(firstStatement.getRecord().getName());


        Statement secondStatement = firstStatement.clone();
        System.out.println(secondStatement);
        System.out.println(secondStatement.getSql());
        System.out.println(secondStatement.getParameters());
        System.out.println(secondStatement.getRecord());
        System.out.println(secondStatement.getRecord().getName());




        // using registry

        Registry registry = new Registry();

        //We create an instance without using a "new" keyword
        // With that we can void some cost to create objects
        Movie movie = (Movie) registry.createItem("Movie");
        movie.setTitle("Creational Patterns in Java");

        System.out.println(movie);
        System.out.println(movie.getTitle());
        System.out.println(movie.getRuntime());
        System.out.println(movie.getUrl());

        Movie movie2 = (Movie) registry.createItem("Movie");
        movie2.setTitle("Gang of Four");
        System.out.println(movie2);
        System.out.println(movie2.getTitle());
        System.out.println(movie2.getRuntime());
        System.out.println(movie2.getUrl());
    }
}
