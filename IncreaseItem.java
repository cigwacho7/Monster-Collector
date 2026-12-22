package monsterCollectorGame;
/**
 * IncreaseItem - Extends Item class to adjust monster stats
 * 
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */
public class IncreaseItem extends Item {

	//Instance variables
	private Stat stat;
	private int increase;
	
	// default constructor extends Item constructor
	public IncreaseItem() {
		super();
		
		stat = Stat.CURRENT_HEALTH;
		increase = 0;
	}
	
	
	/**
	 *  5 argument constructor extends Item constructor
	 * @param name - name of item
	 * @param description - description of item
	 * @param cost - cost of item
	 * @param stat - stat to be adjusted
	 * @param increase - value of increase
	 */
	public IncreaseItem(String name, String description, double cost, Stat stat, int increase) {
		super(name, description, cost);
		this.setStat(stat);
		this.setIncrease(increase);
	}

	// readable toString
	public String toString() {
	
		return super.toString() + "Increased Stat: " + stat + "Amount increased: " + increase ;
	}
	
	
	/**
	 * Overrides Item use method
	 * Reads selected stat for adjustment and increases select stat value
	 */
	@Override public void use(Monster monster) {
		
		
		switch(stat) {
		
		case Stat.ATTACK:
			
			monster.setAttack(monster.getAttack() + increase);
		break;
			
		case Stat.CURRENT_HEALTH:
			
			monster.setCurrentHealth(monster.getCurrentHealth() + increase);
			break;
		case Stat.DEFENSE:
			
			monster.setDefense(monster.getDefense() + increase);
			break;
		case Stat.MAX_HEALTH:
			
			monster.setMaxHealth(monster.getMaxHealth() + increase);
			break;
			
		case Stat.SPEED:
			monster.setSpeed(monster.getSpeed() + increase);
			break;	 
		}
	}
	
	/**
	 * @return the stat
	 */
	public Stat getStat() {
		return stat;
	}

	/**
	 * @param stat the stat to set
	 */
	public void setStat(Stat stat) {
		this.stat = stat;
	}

	/**
	 * @return the increase
	 */
	public int getIncrease() {
		return increase;
	}

	/**
	 * @param increase the increase to set
	 */
	public void setIncrease(int increase) {
		this.increase = increase;
	}

}
