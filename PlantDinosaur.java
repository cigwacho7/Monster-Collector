package monsterCollectorGame;

/**
 * PlantDinosaur -  Contains class for fearsome PlantDinosaur extends Monster class
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */

public class PlantDinosaur extends Monster {	
	
	//default constructor
	public PlantDinosaur() {
		
		this(135, 49, 49, 45);
	}
	
	//4 argument constructor
	public PlantDinosaur(int health, int attack, int defense, int speed) {
		
		super("Plant Dinosaur", MonsterType.GRASS, health, attack, defense, speed);
	}
	

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when plant dinosaur has lower attack than the opponent
	 */
	@Override
	public double checkAbility(Monster defender) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (this.getAttack() < defender.getAttack()) {
			
			System.out.println("Plant Dinosaur has lower attack activating overgrowth ability. Damage increased by 10%!");

			modifier = BOOST_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}

	/**
	 *  Utilizes abstract method from Monster superclass
	 *  activates when plant dinosaur is attacked by water type monster
	 */
	@Override
	public double checkResistance(Monster attacker) {
		// TODO Auto-generated method stub
		
		double modifier;
		
		if (attacker.getType() == MonsterType.WATER) {
			
			System.out.println("Plant Dinosaur takes reduced damage from Water types. Damage reduced by 10%!");

			modifier = TYPE_RESISTANCE_MODIFIER;
			
		} else {
			
			modifier = STANDARD_MODIFIER;
		}
		
		return modifier;
	}

	
	
}// end PlanetDinosaur class
