package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.inventory.Inventory;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class Player extends Character {
	
	public Player(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon);
		// TODO Auto-generated constructor stub
	}
	
	public abstract Player tick(); //método para quitar los decorators de player cada x turnos

}
