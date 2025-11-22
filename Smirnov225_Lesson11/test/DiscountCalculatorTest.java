import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DiscountCalculatorTest {

    DiscountCalculator discountCalculator = new DiscountCalculator();

    @Test
    public void shouldGiveNoDiscountForValue999() {
        // Подготовка
        int buySum = 999;
        int expectedSum = 999;

        // Исполнение
        int resultSum = discountCalculator.sumAfterDiscount(buySum);

        // Проверка
        assertEquals(expectedSum, resultSum);
    }

    @Test
    public void shouldGiveNoDiscountForValue1() {
        int buySum = 1;
        int expected = 1;

        int actual = discountCalculator.sumAfterDiscount(buySum);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldGiveNoDiscountForValue333() {
        int buySum = 333;
        int expected = 333;

        int actual = discountCalculator.sumAfterDiscount(buySum);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldGive2PercentDiscountForValue1000() {
        int buySum = 1000;
        int expected = 980;

        int actual = discountCalculator.sumAfterDiscount(buySum);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldGive2PercentDiscountForValue2000() {
        int buySum = 2000;
        int expected = 1960;

        int actual = discountCalculator.sumAfterDiscount(buySum);

        assertEquals(expected, actual);
    }
}
