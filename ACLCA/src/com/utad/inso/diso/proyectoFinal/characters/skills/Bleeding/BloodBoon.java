package com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class BloodBoon extends Skills{

	public BloodBoon(AttackAction base) {
		super(base, 15, 98, 80);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BleedingState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}


//Tier 1
//dmg: 15
//hitRate 98
//effectRate 80