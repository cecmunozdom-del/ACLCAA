package com.utad.inso.diso.proyectoFinal.characters.skills.Rotten;

import com.utad.inso.diso.proyectoFinal.characters.actions.attackActions.AttackAction;
import com.utad.inso.diso.proyectoFinal.characters.character.Character;
import com.utad.inso.diso.proyectoFinal.characters.characterStates.*;
import com.utad.inso.diso.proyectoFinal.characters.skills.Skills;

public class ScarletAeonia extends Skills{

	public ScarletAeonia(AttackAction base) {
		super(base, 120, 50, 90);
	}
	
	@Override
	public void applyState(Character you, Character other) {
		other.getState().handle(new RottenState(), other);
	}
	
	public AttackAction getBase() {
		return this.base;
	}
	

}

//Tier 3
//dmg: 120
//hitRate 50
//effectRate 90