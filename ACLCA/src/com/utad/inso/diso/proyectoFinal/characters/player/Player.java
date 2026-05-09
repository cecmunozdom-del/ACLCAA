package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.*;
import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.*;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.inventory.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class Player extends Character {

	
	public Player(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, 
			Weapon weapon, AttackAction attackAction) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, attackAction);
		// TODO Auto-generated constructor stub
	}
	public abstract Player tickDecorator(); //método para quitar los decorators de player cada x turno
	public abstract PlayerAction playerLogic(); //turno de player
	
	public abstract Inventory getInventory();
	public abstract void changeWeapon();

}
