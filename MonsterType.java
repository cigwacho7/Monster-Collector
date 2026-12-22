package monsterCollectorGame;
/**
 * MonsterType -  Contains enum for MonsterType
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */

//All types of monsters
public enum MonsterType { 
	
	GRASS("Grass"), FIRE("Fire"), FIGHTING("Fighting"), STEEL("Steel"), FAIRY("Fairy"), WATER("Water"); 
	

	private String readable;
	
	//default Constructor
	MonsterType(String name) {
		
		this.readable = name;
	}
	
	// gets readable monsterType
	public String getReadable() {
		
		return readable;
	}
	


//			/**
//			 *  Reformats MonsterType constants
//			 *  
//			 * @param type - reads monsterType
//			 * @return - readable toString for monsterType
//			 */
//			public String getReadable(MonsterType type) {
//				
//				readable = type.toString();
//				
//				readable = readable.substring(0,1) + readable.substring(1).toLowerCase();
//				
//				return readable;
//			}
//			
		
} // end MonsterType enum
