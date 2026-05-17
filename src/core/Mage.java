package management.entities;

import management.core.GameCharacter;

// 📌 REQUIREMENT: Inheritance using 'extends'
public class Mage extends GameCharacter {
    private int spellPower;

    public Mage(String name, int health, int basePower, int spellPower) {
        super(name, health, basePower);
        this.spellPower = spellPower;
    }

    // 📌 REQUIREMENT: Method Overriding
    @Override
    public void executeAction(GameCharacter target) {
        int damageDealt = this.basePower + this.spellPower;
        target.setHealth(target.getHealth() - damageDealt);
        System.out.println("🔮 [Mage] " + getName() + " casts an arcane blast on " 
                            + target.getName() + " for " + damageDealt + " damage!");
    }
}