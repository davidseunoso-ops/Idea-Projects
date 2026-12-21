
import NewBank.Account;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountTest {

    @Test
    public void testThatTheAccountWasCreated() {
        Account account = new Account();

        Assertions.assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatMoneyCanBeDepositedToTheAccount() {
        Account account = new Account();

        account.deposit(10000);

        Assertions.assertEquals(10000, account.getBalance());
    }

    @Test
    public void testThatMoneyCanBeDepositedMultipleTimes() {
        Account account = new Account();

        account.deposit(5000);
        account.deposit(10000);
        account.deposit(15000);

        Assertions.assertEquals(30000, account.getBalance());
    }

    @Test
    public void testThatMoneyCanBeWithdrawnFromTheAccount() {
        Account account = new Account();

        account.deposit(10000);
        account.withdraw(5000);

        Assertions.assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatMoneyCanBeWithdrawnMultipleTimes() {
        Account account = new Account();

        account.deposit(20000);
        account.withdraw(5000);
        account.withdraw(5000);

        Assertions.assertEquals(10000, account.getBalance());
    }

    @Test
    public void testThatTheEntireBalanceCanBeWithdrawn() {
        Account account = new Account();

        account.deposit(10000);
        account.withdraw(10000);

        Assertions.assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatBalanceRemainsZeroWhenZeroIsDeposited() {
        Account account = new Account();

        account.deposit(0);

        Assertions.assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatBalanceRemainsTheSameWhenZeroIsWithdrawn() {
        Account account = new Account();

        account.deposit(10000);
        account.withdraw(0);

        Assertions.assertEquals(10000, account.getBalance());
    }

    @Test
    public void testThatBalanceIsCorrectAfterMultipleTransactions() {
        Account account = new Account();

        account.deposit(50000);
        account.withdraw(10000);
        account.deposit(20000);
        account.withdraw(5000);

        Assertions.assertEquals(55000, account.getBalance());
    }

    @Test
    public void testThatAccountBalanceDoesNotBecomeNegative() {
        Account account = new Account();

        account.deposit(10000);
        account.withdraw(15000);

        Assertions.assertEquals(10000, account.getBalance());
    }

    @Test
    public void testThatPinCanBeSet() {
        Account account = new Account();

        account.setPin("1234");

        Assertions.assertEquals("1234", account.getPin());
    }

    @Test
    public void testThatCorrectPinCanBeValidated() {
        Account account = new Account();

        account.setPin("1234");

        Assertions.assertTrue(account.validatePin("1234"));
    }

    @Test
    public void testThatIncorrectPinCannotBeValidated() {
        Account account = new Account();

        account.setPin("1234");

        Assertions.assertFalse(account.validatePin("5678"));
    }

    @Test
    public void testThatPinCanBeChanged() {
        Account account = new Account();

        account.setPin("1234");
        account.changePin("1234", "5678");

        Assertions.assertEquals("5678", account.getPin());
    }

    @Test
    public void testThatOldPinCannotBeUsedAfterPinHasBeenChanged() {
        Account account = new Account();

        account.setPin("1234");
        account.changePin("1234", "5678");

        Assertions.assertFalse(account.validatePin("1234"));
    }

    @Test
    public void testThatPinCannotBeChangedWithIncorrectOldPin() {
        Account account = new Account();

        account.setPin("1234");
        account.changePin("9999", "5678");

        Assertions.assertEquals("1234", account.getPin());
    }

    @Test
    public void testThatNegativeAmountCannotBeDeposited() {
        Account account = new Account();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-5000);
        });
    }

    @Test
    public void testThatNegativeAmountCannotBeWithdrawn() {
        Account account = new Account();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-5000);
        });
    }

    @Test
    public void testThatInvalidPinCannotBeSet() {
        Account account = new Account();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            account.setPin("12");
        });
    }
}
