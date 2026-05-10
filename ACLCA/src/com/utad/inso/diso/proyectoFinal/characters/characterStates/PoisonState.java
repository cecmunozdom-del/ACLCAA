package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class PoisonState implements CharacterState{

	@Override
	public void handle(CharacterState state, Character affected) {
		affected.setState(state);			
	}

	@Override
	public void applyState(Character affected) {
		affected.takeDmg(affected.getMaxHp()*0.07f);		
	}
	@Override
	public String StateDescription() {
		return "está envenenado";
	}
}
