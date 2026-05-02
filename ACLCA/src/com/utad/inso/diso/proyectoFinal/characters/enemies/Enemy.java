package com.utad.inso.diso.proyectoFinal.characters.enemies;

import java.util.*;

import com.utad.inso.diso.proyectoFinal.characters.Character;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.enemies.bodyparts.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public abstract class Enemy extends Character{

	public Enemy(String name, int maxHp, float dmg, float def, float agility,  int dodgeChance,
			     Weapon weapon, Action action, CharacterState currentState) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState);
		// TODO Auto-generated constructor stub
	}
	
	// protected ArrayList<BodyPart> bodyparts;
	

	/*
	public void turn() {
		for (BodyPart bodypart : bodyparts) {
			bodypart.executeAction(this);
		}
	}
	*/
	
	
}
