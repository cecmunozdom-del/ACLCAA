package com.utad.inso.diso.proyectoFinal.characters.enemies;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class Enemy extends Character{

	
	protected EnemyAction action; //esto es una combat accion para que el enemigo no pueda tener acciones del player como "Items"
	public Enemy(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			AttackAction attackAction,  CharacterState currentState,EnemyAction enemyAction) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction);
		// TODO Auto-generated constructor stub
		this.action = enemyAction;
	}
	
	public void armourUp() {
		float defense = getDef() + 10;
		
		if(defense < 60)
			setDef(getDef() + 10);
	}
	
	/*
	public Enemy(String name, int maxHp, float dmg, float def, float agility,  int dodgeChance,
			     Weapon weapon, EnemyAction action, CharacterState currentState) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, currentState);
		this.action = action;
	}	
	*/
	public EnemyAction getCombatAction() {
		return this.action;
	}
	
	public void setCombatAction(EnemyAction action){
		
		this.action = action;
	}

}
