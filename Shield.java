public class Shield {
    private double s; // shield base defense = s
    private int level;

    public Shield(double s){
        this.level = 1;
        this.s = s;
    }

    public double getDefense() {
        return s * (1 + 0.05 * level);
    }

    public double getRunSpeedDecrease(double r){
        return r * (0.1 + (0.08*level));
    }

    public void levelUp(){
        level++;
    }

    public int getLevel(){
        return level;
    }



}