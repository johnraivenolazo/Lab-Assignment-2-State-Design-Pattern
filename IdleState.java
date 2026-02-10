public class IdleState implements VendingMachineState {
    @Override
    public void selectItem(VendingMachine machine, String item, int price) {
        if (item == null || item.isEmpty() || price <= 0) {
            System.out.println("Invalid selection.");
            return;
        }
        if (!machine.isItemAvailable(item)) {
            System.out.println("Item not available.");
            return;
        }
        machine.setSelection(item, price);
        machine.setState(new ItemSelectedState());
    }

    @Override
    public void insertCoin(VendingMachine machine, int amount) {
        System.out.println("Insert coins after selecting an item.");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("Select an item before dispensing.");
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        machine.setState(new OutOfOrderState());
    }
}
