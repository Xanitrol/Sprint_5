package example;

import com.example.Feline;
import com.example.LionAlex;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class LionAlexTest {

    @Test
    void shouldHaveNoKittens() throws Exception {
        LionAlex alex = new LionAlex(new Feline());
        assertEquals(0, alex.getKittens());
    }

    @Test
    void shouldReturnFriends() throws Exception {
        LionAlex alex = new LionAlex(new Feline());

        List<String> expected =
                List.of("Марти", "Глория", "Мелман");

        assertEquals(expected, alex.getFriends());
    }

    @Test
    void shouldReturnPlaceOfLiving() throws Exception {
        LionAlex alex = new LionAlex(new Feline());

        assertEquals(
                "Нью-Йоркский зоопарк",
                alex.getPlaceOfLiving()
        );
    }

    @Test
    void shouldBeMale() throws Exception {
        LionAlex alex = new LionAlex(new Feline());

        assertTrue(alex.doesHaveMane());
    }
}
