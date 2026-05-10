package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class BlindState implements CharacterState{
	//Dismunuye agilidad
	//Disminuye esquividad
	boolean appliedState = false;
	float prevAgility;
	int prevDodge;
	
	float newAgility;
	int newDodge;
	
	public BlindState() {
		prevAgility = 0;
		prevDodge = 0;
		
		//40% agility and dodge Reduction
		newAgility = 40;
		newDodge = 40;
	}
	
	@Override
	public void handle(CharacterState state, Character affected) {
		if(appliedState) {
			affected.setAgility(prevAgility);
			affected.setDodge(prevDodge);
		}
			affected.setState(state);	
	}
	
	public void applyState(Character affected) {
		//TODO esto le va a quitar un 20% de la vida queremos eso?
		
		if(!appliedState) {
			prevAgility = affected.getAgility();
			prevDodge = affected.getDodgeChance();
			newAgility = newAgility * prevAgility / 100;
			newDodge = newDodge * prevDodge / 100;
			
			affected.setAgility(newAgility);
			affected.setDodge(newDodge);
			appliedState = true;
		}
		
	}
	@Override
	public String stateDescription() {
		return "está cegado";
	}
	
}
