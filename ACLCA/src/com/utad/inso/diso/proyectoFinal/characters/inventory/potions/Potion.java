package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.actions.Action;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.character.CharacterDecorator;
import com.utad.inso.diso.proyectoFinal.characters.player.*;
import com.utad.inso.diso.proyectoFinal.characters.weapons.Weapon;

public abstract class Potion extends PlayerDecorator {
	
	private String description;
	
	public Potion(Player player, String description) {
		super(player); //TODO: corregir esta wea
		this.description = description;
		// TODO Auto-generated constructor stub
	}
	
	@Override
    public String toString() {
        return this.description;
    }
	
}
