package monsterCollectorGame;
/**
* Driver -  Monster Collector game
*
* Copyright Howard CC 2026
*
* @author Carlvet Igwacho
* @version 4.0
*
*/


import java.util.Scanner;
//import java.util.ArrayList;

public class Driver {

		//All static class variables
		public final static int MENU_BATTLE = 1;
		public final static int MENU_TRAINER = 2;
		public final static int MENU_HEAL = 3;
		public final static int MENU_SHOP = 4;
		public final static int MENU_QUIT = 5;
		public final static double HEALING_COST = 80.0;
		public final static double BATTLE_WINNINGS = 12.5;
		public final static double STARTING_MONEY = 100.0;
		private final static int MAX_TEAM_SIZE = 6;
		public static Monster activeMonster;
		public static Monster winner;
		
		//calls and renames GameResources assets 
		public final static String[] monstersList = GameResources.ALL_MONSTERS;
		public final static Item[] itemsList = GameResources.ITEMS;	
		
		public final static Item MaxTonic = itemsList[2];

		
	/**
	 * simulates selected monsters battle
	 * if trainer spped is higher trainer attacks first
	 * whichever monster runs out of hp first loses
	 * 
	 * @param trainers - trainers active monster
	 * @param wild - selected wild monster (opponent)
	 * @return winner - whichever monster won the battle
	 */
	private static Monster nextBattle(Monster trainers, Monster wild) {

		int nextRound = 1;
		
		do {
			
			if (trainers.getSpeed() >= wild.getSpeed()) {
				
				GameResources.attack(trainers, wild);
				
				if (wild.getCurrentHealth() <= 0) {
					
					winner = trainers;
					nextRound = -1;
					
				} else {
					
					GameResources.getAttacked(trainers, wild);
					
					if (trainers.getCurrentHealth() <= 0) {
						
						winner = wild;
						nextRound = -1;
					}
				}
				
			} else {
				
				GameResources.getAttacked(trainers, wild);
				
				if (trainers.getCurrentHealth() <= 0) {
					
					winner = wild;
					nextRound = -1;
					
				} else {
					
					GameResources.attack(trainers, wild);
					
					if (wild.getCurrentHealth() <= 0) {
						
						winner = trainers;
						nextRound = -1;
					}
				}
			}
			
	    } while (nextRound > 0);

    return winner;
	}
	/**
	 * Checks if user input is a validated true/false
	 * if "y" returns true
	 * if "n" returns false
	 * 
	 * @param input - user input (Scanner object)
	 * @param prompt - new selection prompt
	 * @param errorMessage - error message
	 * @return result - returns true or false boolean value
	 */
	private static boolean getValidatedYN (Scanner input, String prompt, String errorMessage) {
		
		boolean result = false;
		
		input.nextLine();

		int check = 1;
		 
		while (check <= 1) {
			
			System.out.print(prompt);
			
			String user = input.nextLine(); 
			
			if (user.equalsIgnoreCase("Y")) {
				
				 result = true;
				check++;
				
			} else if (user.equalsIgnoreCase("N")) {
				
				 result = false;
				 check++;
				
			} else {
				
				
				System.out.println(errorMessage);
				
				check = 1;
				
			}
		}	
				
		return result;
	}
		
	/**
	 * Confirms valid user selections within range
	 * 
	 * @param input - user object
	 * @param min - min range
	 * @param max - max range
	 * @return value - validated integer
	 */
	private static int getValidatedSelection(Scanner input, int min, int max) {
		
		int selection = -1;
		int value = 0;
		
		
		while (selection < 0) {
			
			System.out.printf("%n%s", "Enter your selection: ");
			selection = input.nextInt();
			
			if (selection >= min && selection <= max) {
				
				value = selection;
				
			} else {
				
				System.out.printf("%n%s", "Error: Select must be between " + min + " and " + max + ", inclusively");
				selection = -1;
			}
		}
		
		
		return value;
	}
	
	/**
	 *  Prints menu options
	 */
	private static void printMenu() {
		
		System.out.printf("%n%s %n%s %n%s %n%s %n%s", "1. Battle","2. Trainer", "3. Heal", "4. Shop", "5. Quit");
	}
	

	/**
	 *  Prompts user to chose a monster to battle
	 *  allows user to add beaten monsters to team, increments battles won, and increases money by BATTLE_WINNINGS
	 *  
	 * @param input - user object
	 * @param monster - monster id
	 * @param trainer - trainer object
	 */
	private static void menuBattle(Scanner input, Trainer trainer) {
		
		int monsterID;
		activeMonster = trainer.getTeam().get(trainer.getActiveMonsterIndex());
		
		System.out.printf("%n%s", "Pick a monster to battle from the list: ");
		for (int i = 0; i < monstersList.length; i++) {
			
			System.out.printf("%n%d. %s", (i + 1) , monstersList[i]);
		}
		
		monsterID = getValidatedSelection(input, 1, 6);
		Monster opponent = GameResources.get(monsterID - 1);
		
		System.out.printf("%n%s%n", "A wild " + opponent.getName() + " appeared!");
		
		winner = nextBattle(activeMonster , opponent);
		
		//allows user to add opponent to team
		if (winner == activeMonster) {
			
			System.out.printf("%n%s%n", "Trainer's " + activeMonster.getName() + " has defeated the wild " + opponent.getName());
			trainer.setMoney(trainer.getMoney() + BATTLE_WINNINGS);
			trainer.setBattlesWon(trainer.getBattlesWon() + 1);

			boolean addMonster = getValidatedYN(input, "Would you like to add the " + opponent.getName() + " to your team? (Y/N) ", "Invalid selection: try again");
			
			// if user team is full user must select a monster to remove or keep current monsters
			if (addMonster) {

				if (trainer.getTeam().size() == MAX_TEAM_SIZE) {
				
					System.out.printf("%n%s%n", "You may only have " + MAX_TEAM_SIZE + " on your team.");
					System.out.printf("%n%s%n", "Please pick a monster to remove or 0 to keep current monsters.");
					
					/** Prints list of all trainer monsters
					 *  Prints special character for trainer's active monster
					 */
					for (int i = 0; i < trainer.getTeam().size(); i++) {
						
						if (i == trainer.getActiveMonsterIndex()) {
							
							System.out.printf("%n%d*. %s", (i + 1) , trainer.getTeam().get(i));

						} else {
							
							System.out.printf("%n%d. %s", (i + 1) , trainer.getTeam().get(i));

						}
						
					}
					
					int selection = getValidatedSelection(input, 0, MAX_TEAM_SIZE);
					
					// if selection is 0, keeps current monsters
					// else if selection is not 0, removes selected monster from trainer's team
					if (selection != 0) {
						
						System.out.printf("%n%s%n", trainer.getTeam().get(selection - 1).getName() + " has been removed from trainer's team!");
						trainer.getTeam().remove(selection - 1);
						
						System.out.printf("%n%s%n", opponent.getName() + " has been added to trainer's team!");
						trainer.getTeam().add(opponent);

					}
					
				} else {
					
					trainer.getTeam().add(opponent);
					System.out.printf("%n%s%n", opponent.getName() + " has been added to trainer's team!");
					
				}
				
			}

		} else if (winner == opponent) {
			
			System.out.printf("%n%s%n", "Trainer's " + activeMonster.getName() + " was defeated by " + opponent.getName());

		}

	}
	
	/**
	 * Displays trainer information
	 * @param input - user object
	 * @param trainer - trainer object
	 */
	private static void menuTrainer(Scanner input, Trainer trainer) {
		
		boolean changeActive = false;
		
		System.out.printf("%n%s %n%s", "Trainer Information: ","--------------------");
		System.out.printf("%n%s", "Trainer: " + trainer.getName());
		System.out.printf("%n%s", "Battles Won: " + trainer.getBattlesWon());
		System.out.printf("%n%s $%.2f%n", "Money:", trainer.getMoney());


		System.out.printf("%n%s%n%s", "Team","----");
		
		/** Prints list of all trainer monsters
		 *  Prints special character for trainer's active monster
		 */
		for (int i = 0; i < trainer.getTeam().size(); i++) {
			
			if (i == trainer.getActiveMonsterIndex()) {
				
				System.out.printf("%n%d*. %s", (i + 1) , trainer.getTeam().get(i));

			} else {
				
				System.out.printf("%n%d. %s", (i + 1) , trainer.getTeam().get(i));

			}
			
		}
		
		System.out.println();
		System.out.println();

		/**
		 *  Asks if trainer would like to change active battle monster
		 *  Only prompts if trainers team size is greater than one
		 */
		
		if (trainer.getTeam().size() > 1) {
			
			changeActive = getValidatedYN(input, "Would you like to change active monster? (Y/N): ", "Please select Y/N");

			if (changeActive) {
				
				int monster = getValidatedSelection(input, 1, trainer.getTeam().size());

				trainer.setActiveMonsterIndex(monster - 1);

				
			}
		}
		
		

	}
	
	/**
	 *  Heals team's monsters if trainer's money satisfies HEALING_COST
	 */
	private static void menuHeal(Trainer trainer) {
		
		if (trainer.getMoney() >= HEALING_COST) {
			
			for (Monster monster : trainer.getTeam()) {
				
				MaxTonic.use(monster);
				System.out.printf("%n%s", monster.getName() + " has been healed.");
				
			}
			
			System.out.println();
			trainer.setMoney(trainer.getMoney() - HEALING_COST);
			
		} else {
			
				System.out.printf("%n%s%n", "Error: insufficient funds");

		}
	}
	
	/**
	 * Allows trainer to shop for items
	 * 
	 * @param input - user input
	 * @param trainer - trainer object
	 */
	private static void menuShop(Scanner input, Trainer trainer) {
		
		int itemID = 1;
		int userSelect = -1;
		
		Item[] availableItems = new Item[itemsList.length + 1];
		
		activeMonster = trainer.getTeam().get(trainer.getActiveMonsterIndex());

		//Displays shop menu for healing and boost items
		System.out.printf("%n%-4s %-12s %-40s %s", "#","Name", "Desc.","Cost" );
		
		/**
		 *  for each block prints and adds all items within imported itemsList to the availableItems list
		 */
		for (Item item: itemsList) {
			
			//updates each reference within empty Item type list to match an item of itemID index
			availableItems[itemID] = item;
			
			System.out.printf("%n%d.   %-12s %-40s $%.2f", itemID, item.getName(), item.getDescription(), item.getCost());
			itemID++;
		}
		
		System.out.printf("%n%n%s $%.2f", "Trainers current money is:", trainer.getMoney());
		System.out.printf("%n%n%s", "Select item to buy and use, enter 0 to exit (0-7): ");	
		
		userSelect = getValidatedSelection(input, 0, 7);
		
		/**
		 *  Item Selection Logic
		 *  
		 *  user can select any value (0-7) to select an item
		 *  
		 *  Aslong as the cost isn't greater than the trainer's current money amount,
		 *  the item will be purchased and used
		 *  
		 *  If cost is too great, outputs insufficient funds
		 *  
		 *  If user selects 0, outputs exit shop statement
		 */	
		
		if (trainer.getMoney() > 0) {
	
			
			if (userSelect == 0) {
				
				System.out.printf("%n%s", "Trainer did not purchase any item.");
				
			} else {
				
				//Selected Item object from available items list
				Item selectItem = availableItems[userSelect];
				
				if (trainer.getMoney() - selectItem.getCost() < 0) {
					
					System.out.printf("%n%s", "Insufficient funds!");

					
				} else {
					
					selectItem.use(activeMonster);
					System.out.printf("%n%s!", "Trainer used " + selectItem.getName() + " on " + activeMonster.getName());
					trainer.setMoney(trainer.getMoney() - selectItem.getCost());
				}	
			}
		}
		
		System.out.println();
	}
	
	/**
	 * Reads user inputs and generates mosnter collection game
	 *
	 * @param args unused
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Copyright Howard Community College 2026");

		int menuSelect = 0;
		//input object initialization
		Scanner user = new Scanner(System.in);
		
		//Trainer initialization arguments
		System.out.printf("%n%s", "Enter trainers name: ");
		String name = user.nextLine();
		
		System.out.printf("%n%s", "Pick a Starter Monster from the list below: ");

		for (int i = 0; i < monstersList.length; i++) {
			
			System.out.printf("%n%d. %s", (i + 1) , monstersList[i]);
		}
		
		int monsterIndex = getValidatedSelection(user, 1, 6);
		Monster monster = GameResources.get(monsterIndex - 1);
		
		//Trainer object initialization
		Trainer uno = new Trainer(name, STARTING_MONEY, monster);
		
		
		
		System.out.println("\nWelcome to the CMSY-166 monster collector game, " + uno.getName());
		
		
		/**
		 *  Menu selection logic
		 *  Allows user selections from (1-5)
		 *  Each selection calls different method
		 */
		while (menuSelect != MENU_QUIT) {
			
			printMenu();
			menuSelect = getValidatedSelection(user,1,5);
			
			switch(menuSelect) {
			
			case MENU_BATTLE:
				
				menuBattle(user, uno);
			break;
			
			case MENU_TRAINER:
				
				menuTrainer(user, uno);
			break;
			
			case MENU_HEAL:
				
				menuHeal(uno);
			break;
			
			case MENU_SHOP:
				
				menuShop(user, uno);
			break;
			
			case MENU_QUIT:
				
				System.out.printf("%n%s%n" , "Thanks for playing, " + name);
			break;
			}
			
//			if (menuSelect == MENU_BATTLE) {
//				
//				menuBattle(user);
//				
//			
//			} else if (menuSelect == MENU_TRAINER) {
//				
//				menuTrainer(user);
//				
//				
//			} else if (menuSelect == MENU_HEAL) {
//				
//				menuHeal();
//			
//			} else if (menuSelect == MENU_SHOP) {
//				
//				menuShop(user);
//				
//			} else if (menuSelect == MENU_QUIT) {
//				
//			System.out.printf("%n%s%n" , "Thanks for playing, " + name);
//				
//			// Invalid selection statement if user input isn't within range (1-5)
//			} else {
//				
//				System.out.printf("%n%s%n", "Invalid menu selection. Please try again.");
//			}
//			
//	
		}
	
		//input close
		user.close();
	
	}// end main

} // end Driver class
