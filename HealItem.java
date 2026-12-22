package monsterCollectorGame;
/**
 * HealItem - Extends class for new Items
 * 
 * @author Carlvet Igwacho
 * @copyright 2026 Howard Community College
 * @version 1.0
 *
 */

public class HealItem extends Item {

	//Instance variable
	private int healAmount;
	
	//default constructor extends Item
	public HealItem() {
		
		super();
		
		setHealAmount(0);
	}

	
	/**
	 * 4 argument constructor extends Item constructor
	 * @param name - name of item
	 * @param description - item desciption
	 * @param cost - item cost
	 * @param healAmount - value of amount for healing
	 */
	public HealItem(String name, String description, double cost, int healAmount) {
		
		super(name, description, cost);
		
		this.setHealAmount(healAmount);
	}

	//readable toString
	public String toString() {
		
		return super.toString() + "Item Heal Amount: " + healAmount;
	}
	
	/**
	 * Overrides Item use method
	 * Increases monster health by selected heal amount
	 */
	@Override public void use(Monster monster) {
		
		if (healAmount == -1) {
			
			monster.setCurrentHealth(monster.getMaxHealth());
			
		} else {
			
			// if healing goes over max health sets currentHealth to match maxHealth
			if (monster.getCurrentHealth() + healAmount > monster.getMaxHealth()) {
				
				monster.setCurrentHealth(monster.getMaxHealth());
				
			} else {
				
				monster.setCurrentHealth(healAmount + monster.getCurrentHealth());
			}
			
			
		}
	}
	
	// get Heal amount
	public int getHealAmount() {
		return healAmount;
	}

	// set healAmount
	public void setHealAmount(int healAmount) {
		this.healAmount = healAmount;
	}
	
}
