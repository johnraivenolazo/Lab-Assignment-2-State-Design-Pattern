public interface VendingMachineState {
    void selectItem(VendingMachine machine, String item, int price);

    void insertCoin(VendingMachine machine, int amount);

    void dispenseItem(VendingMachine machine);

    void setOutOfOrder(VendingMachine machine);
}
