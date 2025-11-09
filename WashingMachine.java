public abstract class WashingMachine {
    protected int power;
    protected String brand;
    public WashingMachine(int power, String brand) {
        this.power = power;
        this.brand = brand;
    }
    public abstract void wash();
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Power: " + power + "W");
    }
    public static class FrontLoadWashingMachine extends WashingMachine {
        private int drumSize;
        public FrontLoadWashingMachine(int power, String brand, int drumSize) {
            super(power, brand);
            this.drumSize = drumSize;
        }
        @Override
        public void wash() {
            System.out.println("Washing clothes in front-load machine with drum size: " + drumSize + " liters.");
        }
    }
    public static void main(String[] args) {
        WashingMachine machine = new FrontLoadWashingMachine(2000, "LG", 50);
        machine.displayInfo();
        machine.wash();
    }
}
