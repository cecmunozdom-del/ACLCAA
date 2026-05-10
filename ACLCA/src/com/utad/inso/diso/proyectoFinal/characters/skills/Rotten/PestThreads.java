package com.utad.inso.diso.proyectoFinal.characters.skills.Rotten;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class PestThreads extends Skills{

	public PestThreads(AttackAction base) {
		super(base, 30, 85, 40);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new RottenState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}


//Tier 1
//dmg: 30
//hitRate 85
//effectRate 40