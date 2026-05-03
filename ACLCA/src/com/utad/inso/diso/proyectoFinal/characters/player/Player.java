package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.Character;
import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.*;

public class Player extends Character{

	public Player(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			Action action, CharacterState currentState) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action, currentState);
		// TODO Auto-generated constructor stub
	}
	
	public void turn(Character other) {
		
		menu();
		
		this.action = new AttackBase();
		
		action.execute(this, other);
		
	}

}
