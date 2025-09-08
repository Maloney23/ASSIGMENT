
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BankAccountTest {

    @Test
    public void testDeposit() {
        BankAccount acc = new BankAccount("Test User", 100);
        acc.deposit(50);
        assertEquals(150.0, acc.getBalance(), 0.001);
    }

    @Test
    public void testWithdraw() {
        BankAccount acc = new BankAccount("Test User", 100);
        acc.withdraw(40);
        assertEquals(60.0, acc.getBalance(), 0.001);
    }

    @Test
    public void testApplyInterest() {
        SavingsAccount acc = new SavingsAccount("Test User", 1000, 10); // 10% interest
        acc.applyInterest();
        assertEquals(1100.0, acc.getBalance(), 0.001);
    }
}
