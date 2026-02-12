package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(MockitoExtension.class)
public class CatTest {

    @Mock
    Feline feline;

    @Test
    void shouldReturnSound() {
        Cat cat = new Cat(new Feline());
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void shouldReturnFoodFromPredator() throws Exception {
        Mockito.when(feline.eatMeat())
                .thenReturn(List.of("Мясо"));

        Cat cat = new Cat(feline);

        List<String> result = cat.getFood();

        assertEquals(List.of("Мясо"), result);

        Mockito.verify(feline).eatMeat();
    }
}
