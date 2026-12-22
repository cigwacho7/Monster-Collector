package monsterCollectorGame;
/**
 * Trainer -  Contains class for Trainer
 *
 * Copyright Howard CC 2026
 *
 * @author Carlvet Igwacho
 * @version 1.0
 *
 */

import java.util.ArrayList;

public class Trainer {

	//Trainer instance variables
	private String name;
	private int battlesWon;
	private double money;
	private ArrayList<Monster> team = new ArrayList<Monster>();
	private int activeMonsterIndex;
	
	
	
	/**
	 * 3 argument Constructor for Trainer
	 * 
	 * @param name - set name of Trainer
	 * @param money - set amount of Trainer money
	 * @param starter - set starter Trainer monster
	 */
	public Trainer(String name, double money, Monster starter) {
		
		this.name = name;
		this.money = money;
		battlesWon = 0;
		
		team.add(starter);
		activeMonsterIndex = 0;
				
	}
	
	//Default Constructor
	public Trainer() {
		
		this.name = "Red";
		this.money = 0;
		battlesWon = 0;
		
		team.add(GameResources.get(0));
		activeMonsterIndex = 0;
		
	}
	
	/**
	 * toString for Trainer
	 */
	public String toString() {
		
		return "Trainer: [name = " + name + ", battlesWon = " + battlesWon + ", money = " + money + " ,team: " + team 
				+ ", activeMonster = " + team.get(activeMonsterIndex);
	}
	/**
	 * @return gets name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return get battlesWon
	 */
	public int getBattlesWon() {
		return battlesWon;
	}

	/**
	 * @param battlesWon set
	 */
	public void setBattlesWon(int battlesWon) {
		this.battlesWon = battlesWon;
	}

	/**
	 * @return get money
	 */
	public double getMoney() {
		return money;
	}

	/**
	 * @param money set
	 */
	public void setMoney(double money) {
		this.money = money;
	}

	/**
	 * @return get Trainer team
	 */
	public ArrayList<Monster> getTeam() {
		return team;
	}

	/**
	 * @param Trainer team set
	 */
	public void setTeam(ArrayList<Monster> team) {
		this.team = team;
	}

	/**
	 * @return set activeMonsterIndex
	 */
	public int getActiveMonsterIndex() {
		return activeMonsterIndex;
	}

	/**
	 * @param activeMonsterIndex set
	 */
	public void setActiveMonsterIndex(int activeMonsterIndex) {
		this.activeMonsterIndex = activeMonsterIndex;
	}

	
	
}
