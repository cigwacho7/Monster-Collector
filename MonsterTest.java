package monsterCollectorGame;

public class MonsterTest {

	/**
	 * Test the Monster class sub-classes by manually manipulating the instances of the sub-classes.
	 * 
	 * @author 
	 * @version 1.0
	 * @copyright 2023 Howard Community College
	 *
	 */
	
		public static void main(String[] args) {

			// Copyright statement
			System.out.println("Copyright 2023 Howard Community College\n");
			
			FireLizard fireLizard = new FireLizard();
			PlantDinosaur plantDinosaur = new PlantDinosaur();
			WaterTurtle waterTurtle = new WaterTurtle();
			
			System.out.println("==== Fire Lizard Tests ====\n");
			
			System.out.println("==== Fire Lizard with no ability activation ====");
			System.out.println(fireLizard);
			System.out.println(plantDinosaur);
			System.out.println();
			
			attack(fireLizard, plantDinosaur);
			System.out.println();
			
			System.out.println("==== Fire Lizard with ability activation ====");
			System.out.println("==== Ability blaze activates when health < 20% of max ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			fireLizard = new FireLizard();
			plantDinosaur = new PlantDinosaur();
			
			fireLizard.setCurrentHealth(1);
			
			// Display the monster stats before the attack
			System.out.println(fireLizard);
			System.out.println(plantDinosaur);
			System.out.println();
			
			attack(fireLizard, plantDinosaur);
			System.out.println();
			
			System.out.println("==== Fire Lizard takes reduced damage from Grass type ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			plantDinosaur = new PlantDinosaur();
			fireLizard = new FireLizard();
			
			System.out.println(plantDinosaur);
			System.out.println(fireLizard);
			System.out.println();
			
			attack(plantDinosaur, fireLizard);
			System.out.println();
			
			System.out.println("==== Plant Dinosaur Tests ====\n");
			
			System.out.println("==== Plant Dinosaur with no ability activation ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			plantDinosaur = new PlantDinosaur();
			waterTurtle = new WaterTurtle();
			
			System.out.println(plantDinosaur);
			System.out.println(waterTurtle);
			System.out.println();
			
			attack(plantDinosaur, waterTurtle);
			System.out.println();
			
			System.out.println("==== Plant Dinosaur with ability activation ====");
			System.out.println("==== Ability overgrowth activates when attack < defender's attack ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			plantDinosaur = new PlantDinosaur();
			waterTurtle = new WaterTurtle();
			
			waterTurtle.setAttack(50);
			
			System.out.println(plantDinosaur);
			System.out.println(waterTurtle);
			System.out.println();
			
			// TODO use attack to make plantDinosaur attack waterTurtle
			attack(plantDinosaur, waterTurtle);
			System.out.println();
			
			System.out.println("==== Plant Dinosaur takes reduced damage from Water type ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			waterTurtle = new WaterTurtle();
			plantDinosaur = new PlantDinosaur();
			
			System.out.println(waterTurtle);
			System.out.println(plantDinosaur);
			System.out.println();
			
			attack(waterTurtle , plantDinosaur);
			System.out.println();
			
			System.out.println("==== Water Turtle Tests ====\n");
			
			System.out.println("==== Water Turtle with no ability activation ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			waterTurtle = new WaterTurtle();
			fireLizard = new FireLizard();
			
			fireLizard.setCurrentHealth(116);
			System.out.println(waterTurtle);
			System.out.println(fireLizard);
			System.out.println();
			
			attack(waterTurtle , fireLizard);
			System.out.println();
			
			System.out.println("==== Water Turtle with ability activation ====");
			System.out.println("==== Ability drench activates when defenders health is full ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			waterTurtle = new WaterTurtle();
			fireLizard = new FireLizard();
			
			System.out.println(waterTurtle);
			System.out.println(fireLizard);
			System.out.println();
			
			attack(waterTurtle , fireLizard);
			System.out.println();
			
			System.out.println("==== Water Turtle takes reduced damage from Fire type ====");
			// re-instantiate monsters after each scenario to ensure they have known values
			fireLizard = new FireLizard();
			waterTurtle = new WaterTurtle();
			
			System.out.println(fireLizard);
			System.out.println(waterTurtle);
			System.out.println();
			
			attack(fireLizard , waterTurtle);
			System.out.println();


		} // end method main
		
		/**
		 * The trainers monster attacks the wild monster. Calculate the base damage.
		 * Multiply the base damage by the returned value of trainers checkAbility and
		 * returned value of wild checkResistance. Decrement the wild monsters health.
		 * Print the outcome of the battle.
		 * 
		 * @param trainers the trainer's attacking monster
		 * @param wild the wild defending monster
		 */
		public static void attack(Monster trainers, Monster wild) {
			
		int baseDamage = (trainers.getAttack() * 50) / wild.getDefense();
		
		// Apply attacker's ability modifier
	    int abilityDamage = (int) (baseDamage * trainers.checkAbility(wild));

	    // Apply defender's resistance modifier
	    int modifiedDamage = (int) (abilityDamage * wild.checkResistance(trainers));
		
		wild.setCurrentHealth(wild.getCurrentHealth() - modifiedDamage);
		
		System.out.println("Trainer's " + trainers.getName() + " attacks the wild " + wild.getName() + " for " + baseDamage + " base damage!");
		System.out.println("Trainer's " + trainers.getName() + " attacked the wild "  + wild.getName() + " for " + modifiedDamage + " after modifiers!");
		System.out.println("Trainer's " + trainers.getName() + " (" + trainers.getCurrentHealth() + "/" + trainers.getMaxHealth() + "), wild " 
		+ wild.getName() + " (" + wild.getCurrentHealth() + "/" + wild.getMaxHealth() + ")");

		} // end method attack

	} // end class MonsterTest
