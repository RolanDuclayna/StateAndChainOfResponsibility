import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    private StateOfVendingMachine state;
    private Snack selectedSnack;
    private double insertedMoney;
    private final List<Snack> snacks;
    private final SnackDispenseHandler snackDispenser;

    public VendingMachine() {
        state = new IdleState();
        snacks = new ArrayList<>();
        snackDispenser = createSnackDispenserChain();
    }

    public void addSnack(Snack snack) {
        snacks.add(snack);
    }

    public void selectSnack(String snackName) {
        state.selectSnack(this, snackName);
    }

    public void insertMoney(double amount) {
        state.insertMoney(this, amount);
    }

    public void dispenseSnack() {
        state.dispenseSnack(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public Snack findSnack(String snackName) {
        for (Snack snack : snacks) if (snack.getName().equalsIgnoreCase(snackName)) return snack;
        return null;
    }

    public void setState(StateOfVendingMachine state) {
        this.state = state;
    }

    public void setSelectedSnack(Snack selectedSnack) {
        this.selectedSnack = selectedSnack;
    }

    public Snack getSelectedSnack() {
        return selectedSnack;
    }

    public double getInsertedMoney() {
        return insertedMoney;
    }

    public void addInsertedMoney(double amount) {
        insertedMoney += amount;
    }

    public SnackDispenseHandler getSnackDispenser() {
        return snackDispenser;
    }

    public void clearTransaction() {
        selectedSnack = null;
        insertedMoney = 0;
    }

    public void returnInsertedMoney() {
        System.out.println("Money returned: $" + String.format("%.2f", insertedMoney));
    }

    private SnackDispenseHandler createSnackDispenserChain() {
        SnackDispenseHandler coke = new CokeHandler();
        SnackDispenseHandler pepsi = new PepsiHandler();
        SnackDispenseHandler cheetos = new CheetosHandler();
        SnackDispenseHandler doritos = new DoritosHandler();
        SnackDispenseHandler kitKat = new KitKatHandler();
        SnackDispenseHandler snickers = new SnickersHandler();

        coke.setNextHandler(pepsi);
        pepsi.setNextHandler(cheetos);
        cheetos.setNextHandler(doritos);
        doritos.setNextHandler(kitKat);
        kitKat.setNextHandler(snickers);

        return coke;
    }
}