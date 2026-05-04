package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.character.CharacterDecorator;
import com.utad.inso.diso.proyectoFinal.characters.player.PlayerDecorator;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class Potion extends PlayerDecorator {

	public Potion(String name, int maxHp, float dmg, float def, float agility, int dodgeChance, Weapon weapon,
			Action action) {
		super(name, maxHp, dmg, def, agility, dodgeChance, weapon, action);
		// TODO Auto-generated constructor stub
	}


	private String description;
	

	@Override
    public String toString() {
        return this.description;
    }
	
}
