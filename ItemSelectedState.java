public class ItemSelectedState implements VendingMachineState {
    @Override
    public void selectItem(VendingMachine machine, String item, int price) {
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoin(VendingMachine machine, int amount) {
        machine.addBalance(amount);
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        String item = machine.getSelectedItem();
        if (item == null) {
            System.out.println("No item selected.");
            machine.setState(new IdleState());
            return;
        }
        if (!machine.isItemAvailable(item)) {
            System.out.println("Item not available.");
            machine.setState(new IdleState());
            machine.clearSelection();
            return;
        }
        if (machine.getBalance() < machine.getSelectedItemPrice()) {
            System.out.println("Insufficient balance.");
            return;
        }
        machine.setState(new DispensingState());
        machine.completeDispense();
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        machine.setState(new OutOfOrderState());
    }
}
