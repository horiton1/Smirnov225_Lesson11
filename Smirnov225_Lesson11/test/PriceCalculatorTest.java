import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PriceCalculatorTest {

    private final PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs0Km() {
        final int EXPECTED = -1;
        int actual = priceCalculator.calculatePrice(TransportType.BIKE, 0);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldReturn100ForBikeAndDistanceIs10Km() {
        final int EXPECTED = 100;
        int actual = priceCalculator.calculatePrice(TransportType.BIKE, 10);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldBeNegativeWhenBikeAndDistanceIs21Km() {
        final int EXPECTED = -2;
        int actual = priceCalculator.calculatePrice(TransportType.BIKE, 21);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs0Km() {
        final int EXPECTED = -1;
        int actual = priceCalculator.calculatePrice(TransportType.CAR, 0);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldBeNegativeWhenCarAndDistanceIs1001Km() {
        final int EXPECTED = -2;
        int actual = priceCalculator.calculatePrice(TransportType.CAR, 1001);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldReturn100ForCarAndDistanceIs1000Km() {
        final int EXPECTED = 7000;
        int actual = priceCalculator.calculatePrice(TransportType.CAR, 1000);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldBeNegativeWhenTruckAndDistanceIs0Km() {
        final int EXPECTED = -1;
        int actual = priceCalculator.calculatePrice(TransportType.TRUCK, 0);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldReturn5000ForTruckAndDistanceIs1000Km() {
        final int EXPECTED = 5000;
        int actual = priceCalculator.calculatePrice(TransportType.TRUCK, 1000);

        assertEquals(EXPECTED, actual);
    }

    @Test
    public void shouldBeNullWhenDroneAndDistanceIs0Km() {
        assertNull(priceCalculator.calculatePrice(TransportType.DRONE, 0));
    }
}