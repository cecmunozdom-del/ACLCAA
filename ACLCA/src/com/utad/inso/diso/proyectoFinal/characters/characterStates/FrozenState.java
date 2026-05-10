package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class FrozenState implements CharacterState{
	
	//Dismunuye agilidad
	//Disminuye esquividad
	boolean appliedState;
	float prevDef;
	float newDef;

	public FrozenState() {
		prevDef = 0;
		appliedState = false;
		//40% defense Reduction
		newDef = 40;
	}
	
	@Override
	public void handle(CharacterState state, Character affected) {
		if(appliedState) {
			affected.setDef(prevDef);
		}
			affected.setState(state);	
	}

	@Override
	public void applyState(Character affected) {
		
		if(!appliedState) {
			prevDef = affected.getDef();
			newDef = newDef * prevDef/100;
			affected.setDef(newDef);
			appliedState = true;
		}
	}
	@Override
	public String stateDescription() {
		return "está congelado";
	}
	
}
