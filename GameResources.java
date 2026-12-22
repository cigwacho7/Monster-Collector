package monsterCollectorGame;
/**
 * GameResources - This class contains a static String array of the available
 * monsters and the static list of items.
 * 
 * @author
 * @copyright 2023 Howard Community College
 * @version 2.0
 */


public class GameResources {

	public static final String[] ALL_MONSTERS = new String[] { "Plant Dinosaur", "Fire Lizard", "Water Turtle",
			"Flying Magnet", "Muscles", "Moon Fairy" };

	

	public static final Item[] ITEMS = new Item[] {
		// Heal Item Objects
		new HealItem("Tonic", "Heal monster by 10 health points", 10.0, 10) ,  
		new HealItem("Super Tonic", "Heal monster by 20 health points", 20.0, 20),
		new HealItem("Full Heal", "Heal monster to full health", 40.0, -1),
		
		//IncreaseItem Objects
		new IncreaseItem("Protein" , "Increase a monsters attack by 20", 20.0, Stat.ATTACK, 20),
		new IncreaseItem("Fat" , "Increase a monsters defense by 20", 20.0, Stat.DEFENSE, 20), 
		new IncreaseItem("Carbs" , "Increase a monsters speed by 20", 20.0, Stat.SPEED, 20), 
		new IncreaseItem("Health Up" , "Increase a monsters max health by 20", 20.0, Stat.MAX_HEALTH, 20) 
	};

	/**
	 * Get a new monster based on the index in the ALL_MONSTERS array
	 * 
	 * @param index index of monster in ALL_MONSTERS array
	 * @return an instance of Monster type
	 */
	public static Monster get(int index) {
		Monster monster = null;

		switch (index) {
		case 0:
			//Create Plant Dinosaur monster
			monster = new PlantDinosaur();
			break;
		case 1:
			// Create Fire Lizard monster
			monster = new FireLizard();
			break;
		case 2:
			// Create Water Turtle monster
			monster = new WaterTurtle();
			break;
		case 3:
			// Create Flying Magnet monster
			monster = new FlyingMagnet(75, 95, 70, 45);
			break;
		case 4:
			// Create Muscles monster
			monster = new Muscles(210, 80, 50, 35);
			break;
		case 5:
			// Create Moon Fairy monster
			monster = new MoonFairy(210, 45, 48, 35);
			break;
		}

		return monster;
		
	} //end method Monster
	
	/**
	 * The trainers monster attacks the wild monster. Calculate the base damage.
	 * Multiply the base damage by the returned value of trainers checkAbility and
	 * returned value of wild checkResistance. Decrement the wild monsters health.
	 * Print the outcome of the battle.
	 * 
	 * @param trainers - the trainer's attacking monster
	 * @param wild - the wild defending monster
	 */
	public static void attack(Monster trainers, Monster wild) {
		
	int baseDamage = (trainers.getAttack() * 50) / wild.getDefense();
	
	// Apply attacker's ability modifier
    int abilityDamage = (int) (baseDamage * trainers.checkAbility(wild));

    // Apply defender's resistance modifier
    int modifiedDamage = (int) (abilityDamage * wild.checkResistance(trainers));
	
    if (wild.getCurrentHealth() - modifiedDamage < 0) {
    	
    	wild.setCurrentHealth(0);
    	
    } else {
    	
    	wild.setCurrentHealth(wild.getCurrentHealth() - modifiedDamage);

    }
    
	
	System.out.println("Trainer's " + trainers.getName() + " attacks the wild " + wild.getName() + " for " + baseDamage + " base damage!");
	System.out.println("Trainer's " + trainers.getName() + " attacked the wild "  + wild.getName() + " for " + modifiedDamage + " after modifiers!");
	System.out.println("Trainer's " + trainers.getName() + " (" + trainers.getCurrentHealth() + "/" + trainers.getMaxHealth() + "), wild " 
	+ wild.getName() + " (" + wild.getCurrentHealth() + "/" + wild.getMaxHealth() + ")");

	} // end method attack
	
	/**
	 * Inverse of 'attack' method
	 * 
	 * The wild monster attacks the trainer monster. Calculate the base damage.
	 * Multiply the base damage by the returned value of trainers checkAbility and
	 * returned value of wild checkResistance. Decrement the trainer monsters health.
	 * Print the outcome of the battle.
	 * 
	 * @param trainers - the trainer's defending monster
	 * @param wild - the wild attacking monster
	 */
	public static void getAttacked (Monster trainers, Monster wild) {
		
		int baseDamage = (wild.getAttack() * 50) / trainers.getDefense();
		
		// Apply attacker's ability modifier
	    int abilityDamage = (int) (baseDamage * wild.checkAbility(trainers));

	    // Apply defender's resistance modifier
	    int modifiedDamage = (int) (abilityDamage * trainers.checkResistance(wild));
		
	    if (trainers.getCurrentHealth() - modifiedDamage < 0) {
	    	
	    	trainers.setCurrentHealth(0);
	    	
	    } else {
	    	
	    	trainers.setCurrentHealth(trainers.getCurrentHealth() - modifiedDamage);

	    }
		
		System.out.println("Trainer's " + trainers.getName() + " is attacked by the wild " + wild.getName() + " for " + baseDamage + " base damage!");
		System.out.println("Trainer's " + trainers.getName() + " is attacked by the wild "  + wild.getName() + " for " + modifiedDamage + " after modifiers!");
		System.out.println("Trainer's " + trainers.getName() + " (" + trainers.getCurrentHealth() + "/" + trainers.getMaxHealth() + "), wild " 
		+ wild.getName() + " (" + wild.getCurrentHealth() + "/" + wild.getMaxHealth() + ")");
	}

} // end class Monsters
