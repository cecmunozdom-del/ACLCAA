package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class HealthPotion extends Potion {

	public HealthPotion(Character character, String description) {
		super(character, "Pocion curativa: +5 de HP");
		// TODO Auto-generated constructor stub
	}

	@Override
	public float getCurrentHP() {
		return character.getCurrentHP() + 15;
	}
}
