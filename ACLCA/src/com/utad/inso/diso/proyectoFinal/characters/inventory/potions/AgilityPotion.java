package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class AgilityPotion extends Potion {

	public AgilityPotion(Character character, String description) {
		super(character, "Poción de agilidad: agilidad +5");
		// TODO Auto-generated constructor stub
	}
	
	public float getAgility() {
		return character.getAgility() +5;
	}

}
