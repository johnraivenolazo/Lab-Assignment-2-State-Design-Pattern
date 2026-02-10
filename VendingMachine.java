import java.util.HashMap;
import java.util.Map;

public class VendingMachine {
    private final Map<String, Integer> inventory = new HashMap<>();
    private VendingMachineState currentState = new IdleState();
    private int balance;
    private String selectedItem;
    private int selectedItemPrice;

    public void addInventory(String item, int quantity) {
        if (quantity <= 0) {
            return;
        }
        inventory.put(item, inventory.getOrDefault(item, 0) + quantity);
    }

    public void selectItem(String item, int price) {
        currentState.selectItem(this, item, price);
    }

    public void insertCoin(int amount) {
        currentState.insertCoin(this, amount);
    }

    public void dispenseItem() {
        currentState.dispenseItem(this);
    }

    public void setOutOfOrder() {
        currentState.setOutOfOrder(this);
    }

    public void setState(VendingMachineState newState) {
        currentState = newState;
    }

    public int getBalance() {
        return balance;
    }

    public void addBalance(int amount) {
        if (amount <= 0) {
            return;
        }
        balance += amount;
    }

    public String getSelectedItem() {
        return selectedItem;
    }

    public int getSelectedItemPrice() {
        return selectedItemPrice;
    }

    public void setSelection(String item, int price) {
        selectedItem = item;
        selectedItemPrice = price;
    }

    public void clearSelection() {
        selectedItem = null;
        selectedItemPrice = 0;
    }

    public boolean isItemAvailable(String item) {
        return inventory.getOrDefault(item, 0) > 0;
    }

    public void removeOneItem(String item) {
        int current = inventory.getOrDefault(item, 0);
        if (current > 0) {
            inventory.put(item, current - 1);
        }
    }

    public void deductBalance(int amount) {
        if (amount <= 0) {
            return;
        }
        balance = Math.max(0, balance - amount);
    }

    public void completeDispense() {
        String item = selectedItem;
        if (item == null) {
            return;
        }
        removeOneItem(item);
        deductBalance(selectedItemPrice);
        clearSelection();
        setState(new IdleState());
    }
}
