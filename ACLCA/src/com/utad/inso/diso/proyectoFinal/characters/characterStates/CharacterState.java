package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public interface CharacterState {
	//Para manejar el cambio de estado
	public void handle(CharacterState state, Character you);
	//Para que te de el efecto
	public void applyState(Character affected);
	public String StateDescription();
}
