import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
    private static BankAccount account;
    
    @BeforeEach
    void setUp() {
        account = new BankAccount("a", "b");
    }

    @Test
    public void shouldNotBeBlockedWhenCreated() {        
        assertFalse(account.isBlocked());
    }

    @Test
    public void shouldReturnZeroAmountAfterActivation() {        
        account.activate("RUB");
        assertEquals(Integer.valueOf(0), account.getAmount());
        assertEquals("RUB", account.getCurrency());
    }

    @Test
    public void shouldBeBlockedAfterBlockIsCalled () {
        account.block();
        
        assertTrue(account.isBlocked());
    }

    @Test
    public void shouldReturnFirstNameThenSecondName() {
        var rightFullName = List.of("a", "b").toArray();
        
        assertArrayEquals(rightFullName, account.getFullName());
    }

    @Test
    public void shouldReturnNullAmountWhenNotActive() {
        assertNull(account.getCurrency());
    }
}