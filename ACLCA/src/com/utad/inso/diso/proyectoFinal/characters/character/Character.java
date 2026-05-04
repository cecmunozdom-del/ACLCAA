package com.utad.inso.diso.proyectoFinal.characters.character;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class Character {
	
	protected String name;
	//STATS
	protected int maxHp;
	protected float currentHp;
	protected float dmg;
	protected float def;
	protected float agility;
	protected int dodgeChance;
	
	protected Weapon weapon; 
	protected Action action; //state
	protected CharacterState currentState;
	
	public Character(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon, Action action, CharacterState currentState) {
		this.name = name;
		this.maxHp = maxHp;
		this.currentHp = maxHp;
		this.dmg = dmg;
		this.def = def;
		this.agility = agility;
		this.weapon = weapon;
		this.action = action;
		this.currentState = currentState;
		this.dodgeChance = dodgeChance;
	}
	
	public Character(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon, Action action) {
		this(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, new NormalState());
	}
	
	/*
	public void receiveAttack(float dmg) {
		Random random = new Random();
		float actualDmg = dmg / this.getDef();
		// float dodgeChance = this.agility /enemy.getAgility()
		
		int evasionRate = random.nextInt(100);
		if(random.nextInt(100) < dodgeChance) {
			takeDmg(actualDmg);
		}
	}*/
	
	public void takeDmg(float dmg) {
		//TODO redondear daño a dos decimales
		this.currentHp -= dmg;
		
		checkAlive();
	}
	
	public void checkAlive() {
		if(this.currentHp <= 0) currentState = new DeadState();
	}
	
	
	//GETTERS
	public String getName() {
		return this.name;
	}
	
	public int getMaxHp() {
		return this.maxHp;
	}
	
	public float getCurrentHP() {
		return this.currentHp;
	}
	
	public float getDmg() {
		return this.dmg;
	}
	
	public float getDef() {
		return this.def;
	}
	
	public float getAgility() {
		return this.agility;
	}
	
	public int getDodgeChance() {
		return this.dodgeChance;
	}

	public Weapon getWeapon() {
		return this.weapon;
	}
	
	public Action getAction() {
		return this.action;
	}
	
	public CharacterState getState() {
		return this.currentState;
	}
	public void setState(CharacterState state) {
		this.currentState = state;
	}
	
}
