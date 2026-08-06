package ru.netology;

public class AfishaManager {

    private String[] movies = new String[0];
    private int limit;

    public AfishaManager() {
        this.limit = 5;
    }

    public AfishaManager(int limit) {
        this.limit = limit;
    }

    public void add(String movie) {
        String[] temporary = new String[movies.length + 1];
        for (int index = 0; index < movies.length; index++) {
            temporary[index] = movies[index];
        }
        temporary[temporary.length - 1] = movie;
        movies = temporary;
    }

    public String[] findAll() {
        return movies;
    }

    public String[] findLast() {
        int resultLength;
        if (movies.length < limit) {
            resultLength = movies.length;
        } else {
            resultLength = limit;
        }

        String[] result = new String[resultLength];
        for (int index = 0; index < result.length; index++) {
            result[index] = movies[movies.length - 1 - index];
        }
        return result;
    }
}
