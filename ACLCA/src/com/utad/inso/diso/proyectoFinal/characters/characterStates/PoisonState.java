package com.utad.inso.diso.proyectoFinal.characters.characterStates;

import com.utad.inso.diso.proyectoFinal.characters.character.Character;

public class PoisonState implements DamageOverTimeState{

	@Override
	public void handle(CharacterState state, Character affected) {
		affected.setState(state);			
	}

	@Override
	public void applyState(Character affected) {
		//TODO esto le va a quitar el 70% de la vida máxima es demasiado
		affected.takeDmg(affected.getMaxHp()*0.7f);		
	}
}
