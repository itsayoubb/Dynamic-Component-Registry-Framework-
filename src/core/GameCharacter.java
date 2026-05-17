package management.core; // 📌 REQUIREMENT: Packages

// 📌 REQUIREMENT: Abstraction (Abstract class)
public abstract class GameCharacter {
    
    // 📌 REQUIREMENT: Access Modifiers (private) & Encapsulation
    private String name;
    private int health;
    
    // 📌 REQUIREMENT: Access Modifiers (protected for subclasses)
    protected int basePower;

    // 📌 REQUIREMENT: Constructor
    public GameCharacter(String name, int health, int basePower) {
        this.name = name;
        this.health = health;
        this.basePower = basePower;
    }

    // 📌 REQUIREMENT: Abstraction (Abstract Method to be overridden)
    public abstract void executeAction(GameCharacter target);

    // 📌 REQUIREMENT: Encapsulation (Public Getters and Setters)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        // Prevent negative health values
        if (health < 0) {
            this.health = 0;
        } else {
            this.health = health;
        }
    }
}