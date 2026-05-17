package management.entities;

import management.core.GameCharacter; // Importing from our other package

// 📌 REQUIREMENT: Inheritance using 'extends'
public class Warrior extends GameCharacter {
    private int shieldBlock;

    // Subclass Constructor invoking Parent Constructor using 'super'
    public Warrior(String name, int health, int basePower, int shieldBlock) {
        super(name, health, basePower); 
        this.shieldBlock = shieldBlock;
    }

    // 📌 REQUIREMENT: Method Overriding
    @Override
    public void executeAction(GameCharacter target) {
        int damageDealt = this.basePower + 5; 
        target.setHealth(target.getHealth() - damageDealt);
        System.out.println("⚔️ [Warrior] " + getName() + " swings a heavy sword at " 
                            + target.getName() + " for " + damageDealt + " damage!");
    }
}