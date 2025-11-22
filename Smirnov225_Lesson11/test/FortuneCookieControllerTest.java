import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class FortuneCookieControllerTest {

    private static FortuneCookieController goodFactoryController;
    private static FortuneCookieController badFactoryController;

    public static FortuneCookieFactory create(boolean isPositive) {
        FortuneConfig config = new FortuneConfig(isPositive);
        ArrayList<String> positive = new ArrayList<>();
        positive.add("positive");
        ArrayList<String> negative = new ArrayList<>();
        negative.add("negative");
        return new FortuneCookieFactory(config,
                positive,
                negative
        );
    }

    @BeforeAll
    public static void BeforeAll() {
        goodFactoryController = new FortuneCookieController(
            FortuneCookieControllerTest.create(true)
        );

        badFactoryController = new FortuneCookieController(
                FortuneCookieControllerTest.create(false)
        );
    }

    @Test
    public void shouldReturnPositiveFortune() {
        assertNotNull(goodFactoryController.tellFortune());
    }

    @Test
    public void shouldReturnNegativeFortune() {
        assertNotNull(badFactoryController.tellFortune());
    }
}