// Step 1: Define your class.
public class Player {

    // Step 2: Define your data members and respective data types.
    public String name;
    public String role;
    public double health;
    public int armor;
    public boolean isAlive;

    // Step 3: Define constructor methods.
    public Player(String name, String role) {
        this.name = name;
        this.role = role;
        this.health = 100.00;
        this.armor = 5;
        this.isAlive = true;
    }

    // Step 4: Define your supporting / aux methods.
    public void takeDamage(double damage) {
        this.health -= damage;
        if(this.health <= 0) {
            this.isAlive = false;
            System.out.println(this.name + " the " + this.role + " took fatal damage!");
        } else {
            System.out.println(this.name + " the " + this.role + " took " + damage + "!");

        }
    }
}
