package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MovieManagerTest {

    @Test
    public void shouldFindAllWhenEmpty() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddOneMovie() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");

        String[] expected = {"Аватар"};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddSeveralMovies() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");

        String[] expected = {"Аватар", "Титаник", "Матрица"};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindAllWhenAboveLimit() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");
        manager.add("Интерстеллар");
        manager.add("Дюна");
        manager.add("Гладиатор");

        String[] expected = {
                "Аватар", "Титаник", "Матрица",
                "Интерстеллар", "Дюна", "Гладиатор"
        };
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenEmpty() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenOneMovie() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");

        String[] expected = {"Аватар"};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenBelowLimit() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");
        manager.add("Интерстеллар");

        String[] expected = {
                "Интерстеллар", "Матрица", "Титаник", "Аватар"
        };
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenEqualToLimit() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");
        manager.add("Интерстеллар");
        manager.add("Дюна");

        String[] expected = {
                "Дюна", "Интерстеллар", "Матрица",
                "Титаник", "Аватар"
        };
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenAboveLimit() {
        MovieManager manager = new MovieManager();
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");
        manager.add("Интерстеллар");
        manager.add("Дюна");
        manager.add("Гладиатор");

        String[] expected = {
                "Гладиатор", "Дюна", "Интерстеллар",
                "Матрица", "Титаник"
        };
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenBelowCustomLimit() {
        MovieManager manager = new MovieManager(3);
        manager.add("Аватар");
        manager.add("Титаник");

        String[] expected = {"Титаник", "Аватар"};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenEqualToCustomLimit() {
        MovieManager manager = new MovieManager(3);
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");

        String[] expected = {"Матрица", "Титаник", "Аватар"};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenAboveCustomLimit() {
        MovieManager manager = new MovieManager(3);
        manager.add("Аватар");
        manager.add("Титаник");
        manager.add("Матрица");
        manager.add("Интерстеллар");

        String[] expected = {"Интерстеллар", "Матрица", "Титаник"};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }
}