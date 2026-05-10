package com.utad.inso.diso.proyectoFinal.characters.skills.Rotten;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class GarmrBreath extends Skills{

	public GarmrBreath(AttackAction base) {
		super(base, 37, 98, 90);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new RottenState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
}

//Tier 2
//dmg: 37
//hitRate 98
//effectRate 90