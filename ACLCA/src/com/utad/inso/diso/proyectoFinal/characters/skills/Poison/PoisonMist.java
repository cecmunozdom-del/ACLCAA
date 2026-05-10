package com.utad.inso.diso.proyectoFinal.characters.skills.Poison;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class PoisonMist extends Skills{

	public PoisonMist(AttackAction base) {
		super(base, 10, 98, 90);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new PoisonState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}

}

//Tier 1
//dmg: 10
//hitRate 98
//effectRate 90