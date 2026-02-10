public class DispensingState implements VendingMachineState {
    @Override
    public void selectItem(VendingMachine machine, String item, int price) {
        System.out.println("Dispensing in progress.");
    }

    @Override
    public void insertCoin(VendingMachine machine, int amount) {
        System.out.println("Dispensing in progress.");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("Dispensing in progress.");
    }

    @Override
    public void setOutOfOrder(VendingMachine machine) {
        machine.setState(new OutOfOrderState());
    }
}
