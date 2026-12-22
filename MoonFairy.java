package monsterCollectorGame;

/**
 * MoonFairy -  Class for Moon Fairy Extends Monster Class
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */

public class MoonFairy extends Monster {

	// defualt constructor
	public MoonFairy() {
		
		this(210, 45, 48, 35);
	}
	
	// 4 argument constructor
	public MoonFairy(int health, int attack, int defense, int speed) {
		
		super("Moon Fairy", MonsterType.FAIRY, health, attack, defense, speed);
	}
	

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  increases damage when speed stat is lower than opponent's
	 */
	@Override
	public double checkAbility(Monster defender) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (this.getSpeed() > defender.getSpeed()) {
			
			System.out.println("Moon Fairy has lower speed activating patient ability. Damage increased by 10%!");

			modifier = BOOST_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
		
	}

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when Moon Fairy is attacked by Fighter type attacker
	 */
	@Override
	public double checkResistance(Monster attacker) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (attacker.getType() == MonsterType.FIGHTING) {
			
			System.out.println("Moon Fairy takes reduced damage from Fighting types. Damage reduced by 10%!");

			modifier = TYPE_RESISTANCE_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}
}
