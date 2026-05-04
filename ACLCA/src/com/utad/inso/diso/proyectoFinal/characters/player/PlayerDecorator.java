package com.utad.inso.diso.proyectoFinal.characters.player;

import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class PlayerDecorator extends Player {
	
	protected Player player;

	public PlayerDecorator(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			Action action) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action);
		// TODO Auto-generated constructor stub
	}

}
