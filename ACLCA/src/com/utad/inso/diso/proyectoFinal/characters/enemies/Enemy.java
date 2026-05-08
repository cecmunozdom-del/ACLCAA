package com.utad.inso.diso.proyectoFinal.characters.enemies;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.enemyDecorator.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class Enemy extends Character{

	protected CombatAction action; //esto es una combat accion para que el enemigo no pueda tener acciones del player como "Items"
	
	
	public Enemy(String name, int maxHp, float dmg, float def, float agility,  int dodgeChance,
			     Weapon weapon, CombatAction action, CharacterState currentState) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, currentState);
		this.action = action;
	}	
	
	
	//Esto va a ser algo eventualmente confíen
	public void enemyTturn() {
		for (BodyPart bodypart : bodyparts) {
			bodypart.executeAction(this);
		}
	}
	
	public abstract Action enemyLogic();
	
	public CombatAction getCombatAction() {
		return this.action;
	}

}
