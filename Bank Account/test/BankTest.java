
import NewBank.Account;
import NewBank.Bank;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BankTest {

    @Test
    public void testThatBankWasCreated() {
        Bank bank = new Bank();

        Assertions.assertEquals(0, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountCanBeCreated() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");

        Assertions.assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatMultipleAccountsCanBeCreated() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");
        bank.createAccount("John", 23456, "5678");
        bank.createAccount("Mary", 34567, "4321");

        Assertions.assertEquals(3, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountCanBeFound() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");

        Account account = bank.findAccount(12345);

        Assertions.assertEquals("David", account.getName());
    }

    @Test
    public void testThatAccountCannotBeCreatedWithExistingAccountNumber() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.createAccount("John", 12345, "5678");
        });
    }

    @Test
    public void testThatAccountCannotBeFoundWhenItDoesNotExist() {
        Bank bank = new Bank();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.findAccount(12345);
        });
    }

    @Test
    public void testThatMoneyCanBeDepositedThroughTheBank() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");
        bank.deposit(12345, 10000);

        Assertions.assertEquals(10000, bank.findAccount(12345).getBalance());
    }

    @Test
    public void testThatMoneyCanBeWithdrawnThroughTheBank() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");
        bank.deposit(12345, 10000);
        bank.withdraw(12345, 5000);

        Assertions.assertEquals(5000, bank.findAccount(12345).getBalance());
    }

    @Test
    public void testThatAccountCanBeDeleted() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");
        bank.deleteAccount(12345);

        Assertions.assertEquals(0, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountDoesNotExistAfterDeletion() {
        Bank bank = new Bank();

        bank.createAccount("David", 12345, "1234");
        bank.deleteAccount(12345);

        Assertions.assertFalse(bank.accountExists(12345));
    }

    @Test
    public void testThatNonExistingAccountCannotBeDeleted() {
        Bank bank = new Bank();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.deleteAccount(12345);
        });
    }

    @Test
    public void testThatMoneyCannotBeDepositedIntoNonExistingAccount() {
        Bank bank = new Bank();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.deposit(12345, 10000);
        });
    }

    @Test
    public void testThatMoneyCannotBeWithdrawnFromNonExistingAccount() {
        Bank bank = new Bank();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bank.withdraw(12345, 5000);
        });
    }
}
