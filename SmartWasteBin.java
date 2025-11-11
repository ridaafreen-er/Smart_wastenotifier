import java.util.Random;

public class SmartWasteBin {
    int binId;
    int wasteLevel;
    private static final Random RAND = new Random();

    public SmartWasteBin(int binId) {
        this(binId, RAND.nextInt(71)); // 0..70 random default
    }

    public SmartWasteBin(int binId, int initialLevel) {
        this.binId = binId;
        this.wasteLevel = Math.max(0, Math.min(100, initialLevel));
    }

    public void increaseWaste() {
        wasteLevel += RAND.nextInt(15); // add 0..14
        if (wasteLevel > 100) wasteLevel = 100;
    }

    public boolean isFull() {
        return wasteLevel >= 80;
    }

    public void emptyBin() {
        wasteLevel = 0;
    }

    public void displayStatus() {
        System.out.println("Bin ID: " + binId + " | Waste Level: " + wasteLevel + "%");
    }
}
