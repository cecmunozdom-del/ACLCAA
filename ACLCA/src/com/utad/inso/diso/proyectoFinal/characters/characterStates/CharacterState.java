package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public interface CharacterState {
	
	//Para manejar el cambio de estado
	public void handle(CharacterState  state, Character affected);
}
