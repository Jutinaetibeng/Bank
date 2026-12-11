
package bankApp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void testCreateAccount() {
        Account account = new Account("Justina", "1234", "12345678912");

        assertNotNull(account.getAccountnumber());
        assertEquals(11, account.getAccountnumber().length());
        assertEquals("Justina", account.getName());
    }

    @Test
    public void testGeneratePin() {
        Account account = new Account();

        account.GeneratePin("8975");

        assertEquals("8975", account.getPin());
    }

    @Test
    public void testAccount() {
        Account account = new Account();

        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testDeposit() {
        Account account = new Account();

        account.deposit(5000);

        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testDepositNegativeAmount() {
        Account account = new Account();

        account.deposit(-5000);

        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdraw() {
        Account account = new Account();

        account.deposit(5000);
        account.withdraw(3000);

        assertEquals(2000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawMoreThanBalance() {
        Account account = new Account();

        account.deposit(5000);
        account.withdraw(6000);

        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testCannotWithdrawNegativeAmount() {
        Account account = new Account();

        account.deposit(5000);
        account.withdraw(-1000);

        assertEquals(5000.0, account.getBalance(), 0.001);
    }
}

