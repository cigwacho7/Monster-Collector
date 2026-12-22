package monsterCollectorGame;
/**
 * Item - Class for new Items
 * 
 * @author Carlvet Igwacho
 * @copyright 2026 Howard Community College
 * @version 1.0
 *
 */
public class Item {

	//Instance Variables
	private String name;
	private String description;
	private double cost;
	
	//default constructor
	public Item() {
		
		name = "";
		description = "";
		cost = 0.0;
	}
	
	
	/**
	 * Item 3 argument constructor
	 * @param name - Item name
	 * @param description - item description
	 * @param cost - item cost
	 */
	public Item(String name, String description, double cost) {
		
		this.name = name;
		this.description = description;
		this.cost = cost;
	}
	
	//readable toString
	public String toString() {
		
		return "Item name: " + name + "Item description: " + description + "Item cost: " + cost;
	}
	
	//empty method intended for subclass use
	public void use(Monster monster) {}
	
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the cost
	 */
	public double getCost() {
		return cost;
	}

	/**
	 * @param cost the cost to set
	 */
	public void setCost(double cost) {
		this.cost = cost;
	}

	
}
