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
	
	public EnemyAction getEnemyAction() {
		return this.action;
	}
	
	public void setEnemyAction(EnemyAction action){
		this.action = action;
	}
	
	public void printStats() {
		System.out.println();
		System.out.println("Nombre: " + this.name);
		System.out.println("Vida actual: " + this.currentHp);
		System.out.println("Estado actual: " + this.currentState.stateDescription());
		System.out.println();
	}

}
