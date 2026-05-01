package com.utad.inso.diso.proyectoFinal.characters;

import java.util.*;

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
	
	public Character(String name, int maxHp, float dmg, float def, float agility, Weapon weapon, Action action, CharacterState currentState, int dodgeChance) {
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
	
	public Character(String name, int maxHp, float dmg, float def, float agility, Weapon weapon, Action action, int dodgeChance) {
		this(name, maxHp, dmg, def, agility, weapon, action, new NormalState(), dodgeChance);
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
	
	public float getDef() {
		return this.def;
	}
	

}
