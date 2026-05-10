package com.utad.inso.diso.proyectoFinal.characters.skills.Light;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class MimirWell extends Skills{

	public MimirWell(AttackAction base) {
		super(base, 35, 97, 100);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BlindState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 2
//dmg: 35
//hitRate 97
//effectRate 100