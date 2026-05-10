package com.utad.inso.diso.proyectoFinal.characters.skills.Bleeding;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class LokiCalvary extends Skills{

	public LokiCalvary(AttackAction base) {
		super(base, 90, 75, 30);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new BleedingState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 3
//dmg: 90
//hitRate 75
//effectRate 30