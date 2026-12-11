import bankApp.Bank;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BankTest {

    @Test
    public void testIfAccountIsAlreadyExisting() {
        Bank bank = new Bank();
        assertFalse(bank.accountExists());

    }

    @Test
    public void createAccount() {
        Bank bank = new Bank();
        bank.createAccount();
        
    }
}
