package com.utad.inso.diso.proyectoFinal.characters.skills.Poison;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class JormungandrDecay extends Skills{

	public JormungandrDecay(AttackAction base) {
		super(base, 85, 95, 100);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new PoisonState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}

}

//Tier 3
//dmg: 85
//hitRate 95
//effectRate 100