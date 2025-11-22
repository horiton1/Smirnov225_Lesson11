import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FortuneCookieFactoryTest {
    private static FortuneCookieFactory factory;

    @BeforeEach
    public void beforeEach() {
        var config = new FortuneConfig(true);
        var positive = new ArrayList<>(List.of("positive"));
        var negative = new ArrayList<>(List.of("negative"));

        factory = new FortuneCookieFactory(config, positive, negative);

        factory.bakeFortuneCookie();
    }

    @Test
    public void shouldIncrementCountByOneAfterOneCookieBaked() {
        assertEquals(1, factory.getCookiesBaked());
    }
    @Test
    public void shouldIncrementCountByTwoAfterTwoCookiesBaked() {
        factory.bakeFortuneCookie();

        assertEquals(2, factory.getCookiesBaked());
    }
    @Test
    public void shouldSetCounterToZeroAfterResetCookieCreatedCall() {
        factory.resetCookiesCreated();

        assertEquals(0, factory.getCookiesBaked());
    }
}