package com.example;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class FelineTest {

    @Test
    void shouldReturnFamily() {
        Feline feline = new Feline();
        String result = feline.getFamily();
        assertEquals("Кошачьи", result);
    }

    @Test
    void shouldReturnDefaultKittensCount() {
        Feline feline = new Feline();
        int result = feline.getKittens();
        assertEquals(1, result);
    }

    @Test
    void shouldReturnSpecifiedKittensCount() {
        Feline feline = new Feline();
        int result = feline.getKittens(5);
        assertEquals(5, result);
    }

    @Test
    void shouldReturnPredatorFood() throws Exception {
        Feline feline = new Feline();
        List<String> result = feline.eatMeat();
        assertEquals(
                List.of("Животные", "Птицы", "Рыба"),
                result
        );
    }
}
