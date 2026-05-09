package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class FrozenState implements CharacterState{
	
	//Dismunuye agilidad
	//Disminuye esquividad
	boolean appliedState = false;
	float prevDef;
	int newDef;

	public FrozenState() {
		prevDef = 0;
		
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
		// TODO Auto-generated method stub

		
		if(!appliedState) {
			prevDef = affected.getDef();
			affected.setDef(newDef);
			appliedState = true;
		}
	}
	
}
