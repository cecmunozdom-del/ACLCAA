package com.utad.inso.diso.proyectoFinal.characters.skills.Light;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class LightBeam extends Skills{

	public LightBeam(AttackAction base) {
		super(base, 15, 85, 100);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BlindState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 1
//dmg: 15
//hitRate 85
//effectRate 100