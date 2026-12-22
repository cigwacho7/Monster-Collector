package monsterCollectorGame;
/**
 * Muscles -  Class for Muscles Extends Monster Class
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */

public class Muscles extends Monster {

	// defualt constructor
	public Muscles() {
		
		this(210, 80, 50, 35);
	}
	
	// 4 argument constructor
	public Muscles(int health, int attack, int defense, int speed) {
		
		super("Muscles", MonsterType.FIGHTING, health, attack, defense, speed);
	}
	

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  increases damage when at full health
	 */
	@Override
	public double checkAbility(Monster defender) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (this.getCurrentHealth() == this.getMaxHealth()) {
			
			System.out.println("Muscles is at full health activating battle stance ability. Damage increased by 10%!");

			modifier = BOOST_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
		
	}

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when Muscles is attacked by Steel type attacker
	 */
	@Override
	public double checkResistance(Monster attacker) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (attacker.getType() == MonsterType.STEEL) {
			
			System.out.println("Flying Magnet takes reduced damage from Steel types. Damage reduced by 10%!");

			modifier = TYPE_RESISTANCE_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}
}