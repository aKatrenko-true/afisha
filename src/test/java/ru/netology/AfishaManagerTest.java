package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class AfishaManagerTest {

    @Test
    public void shouldFindNoMoviesInNewManager() {
        AfishaManager manager = new AfishaManager();

        String[] actual = manager.findAll();

        String[] expected = {};
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindAllMoviesInAdditionOrder() {
        AfishaManager manager = new AfishaManager();
        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель Белград");

        String[] actual = manager.findAll();

        String[] expected = {"Бладшот", "Вперёд", "Отель Белград"};
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastDefaultLimitWhenMoviesMoreThanLimit() {
        AfishaManager manager = new AfishaManager();
        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель Белград");
        manager.add("Джентльмены");
        manager.add("Человек-невидимка");
        manager.add("Тролли. Мировой тур");

        String[] actual = manager.findLast();

        String[] expected = {"Тролли. Мировой тур", "Человек-невидимка", "Джентльмены", "Отель Белград", "Вперёд"};
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenMoviesLessThanDefaultLimit() {
        AfishaManager manager = new AfishaManager();
        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель Белград");

        String[] actual = manager.findLast();

        String[] expected = {"Отель Белград", "Вперёд", "Бладшот"};
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWithCustomLimit() {
        AfishaManager manager = new AfishaManager(3);
        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель Белград");
        manager.add("Джентльмены");

        String[] actual = manager.findLast();

        String[] expected = {"Джентльмены", "Отель Белград", "Вперёд"};
        assertArrayEquals(expected, actual);
    }
}
