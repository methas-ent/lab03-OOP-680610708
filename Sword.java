public class Sword {
    private double d;     // sword base damage
    private int level;

    public Sword(double d) {
        this.d = d;
        this.level = 1;
    }

    public double getDamage() {
        return d * (1 + 0.1 * level);
    }

    public double getRunSpeedDecrease(double r) {
        return r * (0.1 + 0.04 * level);
    }

    public void levelUp() {
        level++;
    }

    public int getLevel() {
        return level;
    }
}