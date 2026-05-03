package com.utad.inso.diso.proyectoFinal.characters.inventory.potions;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.character.CharacterDecorator;

public abstract class Potion extends CharacterDecorator {

	private String description;
	
	public Potion(Character character, String description) {
		super(character);
		this.description = description;
		// TODO Auto-generated constructor stub
	}
	
	@Override
    public String toString() {
        return this.description;
    }
	
}
