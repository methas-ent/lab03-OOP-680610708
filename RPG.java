public class RPG {
    public static void main(String[] args) {
        Character a = new Character(10);
        Character b = new Character(10);

        System.out.println("A run speed (no equip): " + a.getRunSpeed());

        a.equipSword(new Sword(20));
        b.equipShield(new Shield(5));

        System.out.println("A run speed (sword): " + a.getRunSpeed());
        System.out.println("B run speed (shield): " + b.getRunSpeed());

        a.attack(b);
        System.out.println("B HP after attack: " + b.getHP());

        b.levelUp();
        System.out.println("B max HP: " + b.getMaxHP() + ", HP: " + b.getHP());
    }
}