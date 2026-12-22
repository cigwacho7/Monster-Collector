package monsterCollectorGame;
/**
 * FireLizard - Class for FireLizard Extends Monster class
 * 
 * @author Carlvet Igwacho
 * @copyright 2026 Howard Community College
 * @version 1.0
 *
 */

public class FireLizard extends Monster {

	//Fire lizard instance variable
	private static final double ABILITY_THRESHOLD = .2;

	//defualt constructor
	public FireLizard() {
		
		this(117, 52, 43, 65);
	}
	
	// 4 argument constructor
	public FireLizard(int health, int attack, int defense, int speed) {
		
		super("Fire Lizard", MonsterType.FIRE, health, attack, defense, speed);
	}
	

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when fire lizard health less than 20%
	 */
	@Override
	public double checkAbility(Monster defender) {
		// TODO Auto-generated method stub
		double modifier;
		
		if (this.getCurrentHealth() < defender.getMaxHealth() * ABILITY_THRESHOLD) {
			
			System.out.println("Fire Lizard has low health activating blaze ability. Damage increased by 10%!");
			modifier = BOOST_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when fire lizard is attacked by Grass type
	 */
	@Override
	public double checkResistance(Monster attacker) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (attacker.getType() == MonsterType.GRASS) {
			
			System.out.println("Fire Lizard has reduced damage from Grass types. Damage reduced by 10%!");

			modifier = TYPE_RESISTANCE_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}
	
}
