package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class StrengthPotion extends Potion {

	
	public StrengthPotion(Character character, String description) {
		super(character, "Poción de fuerza: ataque +10");
		// TODO Auto-generated constructor stub
	}

	@Override
    public float getDmg() {
        return character.getDmg() + 10;
    }

}
