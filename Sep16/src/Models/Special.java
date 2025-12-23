package Models;


public class Special extends Drinks{
    public String Snacks;

    public Special(String drinks, String snacks) {
        super(drinks);
        Snacks = snacks;
    }

    public String getSnacks() {
        return Snacks;
    }

    public void setSnacks(String snacks) {
        Snacks = snacks;
    }
}