package monsterCollectorGame;

/**
 * WaterTurtle -  Class for WaterTurtle Extends Monster Class
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */
public class WaterTurtle extends Monster {
	

	// defualt constructor
	public WaterTurtle() {
		
		this(132, 48, 65, 43);
	}
	
	// 4 argument constructor
	public WaterTurtle(int health, int attack, int defense, int speed) {
		
		super("Water Turtle", MonsterType.WATER, health, attack, defense, speed);
	}
	

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when water turtle is at max health
	 */
	@Override
	public double checkAbility(Monster defender) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (defender.getCurrentHealth() == defender.getMaxHealth()) {
			
			System.out.println("Water Turtle attacks opponenet at full health activating drench ability. Damage increased by 10%!");

			modifier = BOOST_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
		
	}

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when water turtle is attacked by fire type monster
	 */
	@Override
	public double checkResistance(Monster attacker) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (attacker.getType() == MonsterType.FIRE) {
			
			System.out.println("Water Turtle takes reduced damage from Fire types. Damage reduced by 10%!");

			modifier = TYPE_RESISTANCE_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}
}
