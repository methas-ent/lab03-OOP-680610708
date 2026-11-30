public class Character {
    private double hp;
    private double baseRunSpeed; //base run speed = r
    private int level;

    private Sword sword;
    private  Shield shield;

    public Character(double baseRunSpeed){
        this.baseRunSpeed = baseRunSpeed;
        this.level = 1;
        this.hp = getMaxHP();
        this.sword = null;
        this.shield = null;
    }

    public int getMaxHP(){
        return 100+ (10*level);
    }

    public int getMaxMana(){
        return 50+ (2*level);
    }

    public double getRunSpeed() {
        double speed = baseRunSpeed * (0.1 + 0.03 * level);
        if (sword != null) {
            speed -= sword.getRunSpeedDecrease(baseRunSpeed);
        }
        if (shield != null) {
            speed -= shield.getRunSpeedDecrease(baseRunSpeed);
        }
        return Math.max(0, speed);
    }

    public void levelUp() {
        level++;
        hp = getMaxHP();
    }

    public void equipSword(Sword sword) {
        this.sword = sword;
    }

    public void equipShield(Shield shield) {
        this.shield = shield;
    }

    public void unequipSword() {
        this.sword = null;
    }

    public void unequipShield() {
        this.shield = null;
    }

    public void takeDamage(double amount) {
        double reduced = amount;
        if (shield != null) {
            reduced -= shield.getDefense();
        }
        reduced = Math.max(0, reduced);
        hp = Math.max(0, hp - reduced);
    }

    public void attack(Character target) {
        double damage = (sword != null) ? sword.getDamage() : 1;
        target.takeDamage(damage);
    }

    public double getHP() {
        return hp;
    }

    public int getLevel() {
        return level;
    }

    public boolean isAlive() {
        return hp > 0;
    }

}