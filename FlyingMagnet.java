package monsterCollectorGame;

/**
 * FlyingMagnet -  Class for Flying Magnet Extends Monster Class
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */

public class FlyingMagnet extends Monster {

	// defualt constructor
	public FlyingMagnet() {
		
		this(75, 95, 70, 45);
	}
	
	// 4 argument constructor
	public FlyingMagnet(int health, int attack, int defense, int speed) {
		
		super("Flying Magnet", MonsterType.STEEL, health, attack, defense, speed);
	}
	

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  increases damage when attack stat is higher than defense stat of defender
	 */
	@Override
	public double checkAbility(Monster defender) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (this.getAttack() > defender.getDefense()) {
			
			System.out.println("Flying Magnet has attack higher than the opponent's defense activating electromagnet ability. Damage increased by 10%!");

			modifier = BOOST_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
		
	}

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when Flying Magnet is attacked by Fairy type attacker
	 */
	@Override
	public double checkResistance(Monster attacker) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (attacker.getType() == MonsterType.FAIRY) {
			
			System.out.println("Flying Magnet takes reduced damage from Fairy types. Damage reduced by 10%!");

			modifier = TYPE_RESISTANCE_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}
}
