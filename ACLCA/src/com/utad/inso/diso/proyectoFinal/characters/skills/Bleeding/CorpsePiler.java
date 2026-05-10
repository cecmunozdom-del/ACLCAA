package com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class CorpsePiler extends Skills{

	public CorpsePiler(AttackAction base) {
		super(base, 30, 95, 60);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BleedingState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}
//Tier 2
//dmg: 30
//hitRate 95
//effectRate 60