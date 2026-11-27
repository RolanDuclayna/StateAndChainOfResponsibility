import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VendingMachineTesting {
    private VendingMachine vendingMachine;
    private Snack coke;
    private Snack snickers;

    @BeforeEach
    void setUp() {
        vendingMachine = new VendingMachine();

        coke = new Snack("Coke", 1.50, 2);
        snickers = new Snack("Snickers", 1.25, 1);

        vendingMachine.addSnack(coke);
        vendingMachine.addSnack(snickers);
    }

    @Test
    void machineStartsWithNoMoney() {
        assertEquals(0, vendingMachine.getInsertedMoney());
    }

    @Test
    void findSnackReturnsCorrectSnack() {
        Snack result = vendingMachine.findSnack("Coke");

        assertSame(coke, result);
    }

    @Test
    void findSnackReturnsNullForUnknownSnack() {
        Snack result = vendingMachine.findSnack("Unknown");

        assertNull(result);
    }

    @Test
    void exactPaymentDispensesSnack() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(1.50);

        assertEquals(1, coke.getQuantity());
        assertEquals(0, vendingMachine.getInsertedMoney());
    }

    @Test
    void insufficientMoneyDoesNotDispenseSnack() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(1.00);

        assertEquals(2, coke.getQuantity());
        assertEquals(1.00, vendingMachine.getInsertedMoney());
    }

    @Test
    void additionalPaymentCompletesPurchase() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(1.00);
        vendingMachine.insertMoney(0.50);

        assertEquals(1, coke.getQuantity());
        assertEquals(0, vendingMachine.getInsertedMoney());
    }

    @Test
    void extraMoneyIsReturnedAsChange() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(2.00);

        assertEquals(1, coke.getQuantity());
        assertEquals(0, vendingMachine.getInsertedMoney());
    }

    @Test
    void cancellingTransactionReturnsMoneyAndResetsMachine() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(1.00);

        vendingMachine.cancel();

        assertEquals(0, vendingMachine.getInsertedMoney());
        assertEquals(2, coke.getQuantity());
    }

    @Test
    void outOfStockSnackCannotBeDispensed() {
        snickers.decreaseQuantity();

        vendingMachine.selectSnack("Snickers");
        vendingMachine.insertMoney(1.25);

        assertEquals(0, snickers.getQuantity());
        assertEquals(0, vendingMachine.getInsertedMoney());
    }

    @Test
    void unknownSnackCannotBeSelected() {
        vendingMachine.selectSnack("Doritos");
        vendingMachine.insertMoney(2.00);

        assertEquals(2, coke.getQuantity());
        assertEquals(1, snickers.getQuantity());
        assertEquals(0, vendingMachine.getInsertedMoney());
    }

    @Test
    void zeroMoneyIsRejected() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(0);

        assertEquals(0, vendingMachine.getInsertedMoney());
        assertEquals(2, coke.getQuantity());
    }

    @Test
    void negativeMoneyIsRejected() {
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(-1.00);

        assertEquals(0, vendingMachine.getInsertedMoney());
        assertEquals(2, coke.getQuantity());
    }

    @Test
    void snickersQuantityCanReachZero() {
        vendingMachine.selectSnack("Snickers");
        vendingMachine.insertMoney(1.25);

        assertEquals(0, snickers.getQuantity());
        assertFalse(snickers.isAvailable());
    }
}