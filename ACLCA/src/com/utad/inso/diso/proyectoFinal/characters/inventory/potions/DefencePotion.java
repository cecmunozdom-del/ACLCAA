package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class DefencePotion extends Potion {

	public DefencePotion(Character character, String description) {
		super(character, "Poción de defensa: defensa +5");
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDef() {
        return character.getDef() + 5;
    }
}
