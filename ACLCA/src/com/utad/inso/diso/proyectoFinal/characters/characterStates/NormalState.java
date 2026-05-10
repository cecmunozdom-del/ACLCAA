package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class NormalState implements CharacterState{
	
	public void handle(CharacterState state, Character affected) {
			affected.setState(state);
	}

	@Override
	public void applyState(Character affected) {
		//No aplica nada		
	}
	@Override
	public String stateDescription() {
		return "Ninguno";
	}
}
