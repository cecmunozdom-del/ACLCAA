package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public class AgilityPotion extends Potion {

	
	public AgilityPotion(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			Action action) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action);
		// TODO Auto-generated constructor stub
	}

	public float getAgility() {
		return player.getAgility() +5;
	}

}
