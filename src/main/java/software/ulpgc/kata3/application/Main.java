package software.ulpgc.kata3.application;

import software.ulpgc.kata3.model.Movie;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieLoader(MovieDeserializer::fromTsv).loadAll();
        for (Movie movie : movies) {
            System.out.println(movie.title());
        }
    }
}