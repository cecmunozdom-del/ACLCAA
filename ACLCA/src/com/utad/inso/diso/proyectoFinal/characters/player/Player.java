package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.inventory.Inventory;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class Player extends Character {

	//protected Level level; TODO: parafernalia de los niveles (state)
	protected Action action;
	protected Inventory inventory;
	
	
	public Player(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			Action action) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action);
		// TODO Auto-generated constructor stub
	}
	
	/*
	public void turn(Character other) {
		
		menu();
		
		this.action = new AttackBase();
		
		action.execute(this, other);
		
	}
	*/

}
