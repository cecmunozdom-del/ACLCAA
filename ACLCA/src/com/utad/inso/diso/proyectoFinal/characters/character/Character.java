package com.utad.inso.diso.proyectoFinal.characters.character;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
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
	protected CharacterState currentState;
	protected AttackAction attackAction;
	
	public Character(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, 
			Weapon weapon, CharacterState currentState, AttackAction attackAction) {
		this.name = name;
		this.maxHp = maxHp;
		this.currentHp = maxHp;
		this.dmg = dmg;
		this.def = def;
		this.agility = agility;
		this.weapon = weapon;
		this.currentState = currentState;
		this.dodgeChance = dodgeChance;
		this.attackAction = attackAction;
	}
	
	public Character(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, 
			Weapon weapon, AttackAction attackAction) {
		this(name, maxHp, dmg, def, agility, dodgeChance, weapon, new NormalState(), attackAction);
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
		//Redondeamos daño a 2 decimales
		dmg = Math.round(dmg * 100) / 100;
		this.currentHp -= dmg;
		if(currentHp < 0.1f)
			currentHp = 0;
		checkAlive();
	}
	
	public void checkAlive() {
		if(this.getCurrentHP() <= 0) {
			currentState = new DeadState();
		}
		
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

	public void setWeapon(Weapon weapon) {
		this.weapon = weapon;
	}
	
	public CharacterState getState() {
		return this.currentState;
	}
	
	
	public void setState(CharacterState state) {
		this.currentState = state;
	}
	
	public void setDef(float def) {
		this.def = def;
	}
	
	public void setAgility(float agility) {
		this.agility = agility;
	}
	
	public void setDodge(int dodge) {
		this.dodgeChance = dodge;
	}

	public AttackAction getAttackAction() {
		return attackAction;
	}

	public void setAttackAction(AttackAction attackAction) {
		this.attackAction = attackAction;
	}
	
	public void setCurrentHP(float hp) {
		this.currentHp = hp;
	}
	
	
}
