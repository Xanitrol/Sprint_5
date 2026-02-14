package example;

import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(MockitoExtension.class)
public class LionTest {
    @Test
    void shouldReturnTrueWhenSexIsMale() throws Exception{
        Lion lion = new Lion("Самец", new Feline());
        assertTrue(lion.doesHaveMane());
    }
    @Test
    void shouldReturnFalseWhenSexIsFemale() throws Exception{
        Lion lion = new Lion("Самка", new Feline());
        assertFalse(lion.doesHaveMane());
    }
    @Test
    void shouldThrowExceptionWhenSexIsInvalid() {
        assertThrows(Exception.class, () -> {
            new Lion("Ошибка", new Feline());
        });
    }
    @Mock
    Feline feline;
    @Test
    void shouldReturnKittensFromFeline() throws Exception{
        Mockito.when(feline.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", feline);
        int result = lion.getKittens();
        assertEquals(3, result);
        Mockito.verify(feline).getKittens();

    }
    @Test
    void shouldReturnFoodFromFeline() throws Exception{
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Мясо"));
        Lion lion = new Lion("Самец", feline);
        List<String> result = lion.getFood();
        assertEquals(List.of("Мясо"), result);
        Mockito.verify(feline).getFood("Хищник");

    }
}

