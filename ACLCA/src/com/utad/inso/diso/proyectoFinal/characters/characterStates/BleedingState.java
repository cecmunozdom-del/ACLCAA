package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class BleedingState implements DamageOverTimeState {

	@Override
	public void handle(CharacterState state, Character affected) {
			affected.setState(state);	
	}
	
	public void applyState(Character affected) {
		//TODO esto le va a quitar un 20% de la vida queremos eso?
		affected.takeDmg(affected.getMaxHp()*0.2f);		
	}

}
